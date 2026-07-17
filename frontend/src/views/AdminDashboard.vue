<template>
  <div class="dashboard-page">
    <div class="dashboard-header">
      <div>
        <h2>预定管理</h2>
        <p>宴会预定记录查看与管理</p>
      </div>
      <el-button type="default" @click="handleLogout">退出登录</el-button>
    </div>

    <div class="dashboard-body">
      <!-- 筛选栏 -->
      <div class="filter-bar">
        <el-select v-model="filterStatus" placeholder="按状态筛选" clearable @change="fetchList">
          <el-option label="全部" value="" />
          <el-option label="待处理" value="待处理" />
          <el-option label="已联系" value="已联系" />
          <el-option label="已确认" value="已确认" />
          <el-option label="已取消" value="已取消" />
        </el-select>
        <el-button type="primary" @click="fetchList">刷新</el-button>
      </div>

      <!-- 数据表格 -->
      <el-table :data="tableData" border stripe v-loading="loading" style="width: 100%">
        <el-table-column prop="id" label="ID" width="60" />
        <el-table-column prop="guestName" label="姓名" width="100" />
        <el-table-column prop="phone" label="手机号" width="130" />
        <el-table-column prop="banquetType" label="宴会类型" width="100" />
        <el-table-column prop="peopleCount" label="人数" width="70" />
        <el-table-column prop="expectedDate" label="期望日期" width="110" />
        <el-table-column prop="preferredBrands" label="意向品牌" min-width="160" />
        <el-table-column prop="notes" label="备注" min-width="140" show-overflow-tooltip />
        <el-table-column prop="status" label="状态" width="90">
          <template #default="{ row }">
            <el-tag :type="statusType(row.status)" size="small">{{ row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="createdAt" label="提交时间" width="160" />
        <el-table-column label="操作" width="180" fixed="right">
          <template #default="{ row }">
            <el-button size="small" @click="handleStatus(row)">更新状态</el-button>
            <el-button size="small" type="danger" @click="handleDelete(row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页 -->
      <div class="pagination">
        <el-pagination
          v-model:current-page="page"
          :page-size="size"
          :total="total"
          layout="total, prev, pager, next"
          @current-change="fetchList"
        />
      </div>
    </div>

    <!-- 状态更新弹窗 -->
    <el-dialog v-model="statusDialog" title="更新状态" width="360px">
      <el-select v-model="selectedStatus" placeholder="选择新状态" style="width: 100%">
        <el-option label="待处理" value="待处理" />
        <el-option label="已联系" value="已联系" />
        <el-option label="已确认" value="已确认" />
        <el-option label="已取消" value="已取消" />
      </el-select>
      <template #footer>
        <el-button @click="statusDialog = false">取消</el-button>
        <el-button type="primary" @click="confirmStatus">确认</el-button>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { ElMessage, ElMessageBox } from 'element-plus'
import { getBookingList, updateBookingStatus, deleteBooking } from '../api'

const router = useRouter()
const tableData = ref([])
const loading = ref(false)
const page = ref(1)
const size = ref(10)
const total = ref(0)
const filterStatus = ref('')

const statusDialog = ref(false)
const selectedStatus = ref('')
const currentRow = ref(null)

onMounted(() => { fetchList() })

async function fetchList() {
  loading.value = true
  try {
    const res = await getBookingList({ page: page.value, size: size.value, status: filterStatus.value })
    tableData.value = res.data.records
    total.value = res.data.total
  } catch (e) {
    ElMessage.error('获取数据失败')
  } finally {
    loading.value = false
  }
}

function statusType(status) {
  const map = { '待处理': 'warning', '已联系': 'info', '已确认': 'success', '已取消': 'danger' }
  return map[status] || 'info'
}

function handleStatus(row) {
  currentRow.value = row
  selectedStatus.value = row.status
  statusDialog.value = true
}

async function confirmStatus() {
  if (!selectedStatus.value) return
  try {
    await updateBookingStatus(currentRow.value.id, selectedStatus.value)
    ElMessage.success('状态更新成功')
    statusDialog.value = false
    fetchList()
  } catch (e) {
    ElMessage.error('更新失败')
  }
}

async function handleDelete(row) {
  try {
    await ElMessageBox.confirm(`确定删除 ${row.guestName} 的预定记录？`, '确认删除', {
      type: 'warning',
      confirmButtonText: '确定',
      cancelButtonText: '取消'
    })
    await deleteBooking(row.id)
    ElMessage.success('删除成功')
    fetchList()
  } catch (e) {
    if (e !== 'cancel') ElMessage.error('删除失败')
  }
}

function handleLogout() {
  localStorage.removeItem('adminToken')
  router.push('/admin/login')
}
</script>

<style scoped>
.dashboard-page {
  padding: 20px;
  max-width: 1400px;
  margin: 0 auto;
}

.dashboard-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 24px;
}

.dashboard-header h2 {
  font-size: 24px;
  margin-bottom: 4px;
}

.dashboard-header p {
  color: #999;
  font-size: 14px;
}

.dashboard-body {
  background: #fff;
  border-radius: 12px;
  padding: 24px;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
}

.filter-bar {
  display: flex;
  gap: 12px;
  margin-bottom: 20px;
}

.pagination {
  margin-top: 20px;
  display: flex;
  justify-content: flex-end;
}
</style>
