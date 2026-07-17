<template>
  <div class="banquet-page">
    <div class="page-hero">
      <h1>宴会预定</h1>
      <p>为您打造专属宴会体验，留下美好回忆</p>
    </div>

    <div class="container">
      <div class="banquet-card">
        <!-- 顶部：宴会预览轮播 -->
        <div class="card-header">
          <div class="card-title">
            <span class="title-bar"></span>
            <span class="title-text">宴会预览</span>
          </div>
          <div class="card-actions">
            <el-icon class="action-icon" title="打印"><Printer /></el-icon>
          </div>
        </div>

        <el-carousel
          v-if="previewImages.length"
          :interval="4500"
          height="320px"
          arrow="always"
          indicator-position="outside"
          class="preview-carousel"
        >
          <el-carousel-item v-for="(img, idx) in previewImages" :key="idx">
            <div class="preview-slide" :style="{ backgroundImage: `url(${img})` }">
              <div class="preview-mask"></div>
            </div>
          </el-carousel-item>
        </el-carousel>

        <div v-else class="preview-empty">
          <el-icon :size="32"><Picture /></el-icon>
          <span>暂无宴会预览图</span>
        </div>

        <!-- 底部：填写宴会信息 -->
        <div class="card-section">
          <div class="card-title">
            <span class="title-bar"></span>
            <span class="title-text">填写宴会信息</span>
          </div>

          <el-form
            ref="formRef"
            :model="form"
            :rules="rules"
            label-position="top"
            size="default"
            class="banquet-form"
          >
            <el-row :gutter="20">
              <el-col :xs="24" :sm="12">
                <el-form-item label="姓名" prop="guestName">
                  <el-input v-model="form.guestName" placeholder="请输入您的姓名" clearable />
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12">
                <el-form-item label="手机号" prop="phone">
                  <el-input v-model="form.phone" placeholder="请输入手机号" clearable maxlength="11" />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <el-col :xs="24" :sm="12">
                <el-form-item label="宴会类型" prop="banquetType">
                  <el-select v-model="form.banquetType" placeholder="请选择宴会类型" style="width: 100%">
                    <el-option label="婚宴" value="婚宴" />
                    <el-option label="商务宴" value="商务宴" />
                    <el-option label="生日宴" value="生日宴" />
                    <el-option label="其他" value="其他" />
                  </el-select>
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12">
                <el-form-item label="预计人数">
                  <el-input-number
                    v-model="form.peopleCount"
                    :min="1"
                    :max="9999"
                    placeholder="预计人数"
                    style="width: 100%"
                  />
                </el-form-item>
              </el-col>
            </el-row>

            <el-row :gutter="20">
              <el-col :xs="24" :sm="12">
                <el-form-item label="期望日期">
                  <el-date-picker
                    v-model="form.expectedDate"
                    type="date"
                    placeholder="请选择日期"
                    style="width: 100%"
                    value-format="YYYY-MM-DD"
                    :first-day-of-week="1"
                    format="YYYY 年 MM 月 DD 日"
                  >
                    <template #default="cell">
                      <div class="date-cell" :class="getCellClass(cell)">
                        <span class="date-num">{{ cell.text }}</span>
                        <span v-if="getSpecialName(cell)" class="special-tip">{{ getSpecialName(cell) }}</span>
                        <span v-if="getSpecialName(cell)" class="heart">❤</span>
                      </div>
                    </template>
                  </el-date-picker>
                </el-form-item>
              </el-col>
              <el-col :xs="24" :sm="12">
                <el-form-item label="意向品牌">
                  <el-select
                    v-model="form.preferredBrands"
                    multiple
                    collapse-tags
                    collapse-tags-tooltip
                    placeholder="请选择意向品牌"
                    style="width: 100%"
                  >
                    <el-option label="年年有鱼·全鱼宴" value="年年有鱼·全鱼宴" />
                    <el-option label="28层佛跳墙" value="28层佛跳墙" />
                    <el-option label="华新品悦酒店" value="华新品悦酒店" />
                    <el-option label="国恒品悦酒店" value="国恒品悦酒店" />
                  </el-select>
                </el-form-item>
              </el-col>
            </el-row>

            <el-form-item label="备注信息">
              <el-input
                v-model="form.notes"
                type="textarea"
                :rows="3"
                placeholder="如有特殊需求，请在此留言"
                maxlength="200"
                show-word-limit
              />
            </el-form-item>

            <div class="form-footer">
              <el-button type="danger" size="large" :loading="submitting" @click="handleSubmit">
                提交预约
              </el-button>
              <el-button size="large" @click="resetForm">重置</el-button>
            </div>
          </el-form>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import { Printer, Picture } from '@element-plus/icons-vue'
import { submitBooking } from '../api'
import { specialDays } from '../config/specialDays'

const formRef = ref(null)
const submitting = ref(false)

// 顶部宴会预览图（来自 public/images/）
const previewImages = [
  '/images/yh.jpg',
  '/images/yh3.jpg',
  '/images/yh4.jpg',
  '/images/yh2.jpg'
]

const form = reactive({
  guestName: '',
  phone: '',
  banquetType: '',
  peopleCount: null,
  expectedDate: '',
  preferredBrands: [],
  notes: ''
})

const rules = {
  guestName: [{ required: true, message: '请输入姓名', trigger: 'blur' }],
  phone: [
    { required: true, message: '请输入手机号', trigger: 'blur' },
    { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
  ],
  banquetType: [{ required: true, message: '请选择宴会类型', trigger: 'change' }]
}

const dayLabels = ['一', '二', '三', '四', '五', '六', '日']

// Element Plus 的 cell.type: 'today' | 'normal' | 'weekday' (weekday 是表头)
// cell.day: Date 对象
function isSpecialDay(cell) {
  if (!cell || !cell.day) return false
  const d = cell.day
  const key = `${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
  return !!specialDays[key]
}

function getSpecialName(cell) {
  if (!cell || !cell.day) return ''
  const d = cell.day
  const key = `${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
  return specialDays[key] || ''
}

function getCellClass(cell) {
  if (!cell || !cell.day) return {}
  const d = cell.day
  const day = d.getDay() // 0=Sun, 6=Sat
  const isWeekend = day === 0 || day === 6
  return {
    'is-weekend': isWeekend,
    'is-special': isSpecialDay(cell)
  }
}

async function handleSubmit() {
  const valid = await formRef.value.validate().catch(() => false)
  if (!valid) return

  submitting.value = true
  try {
    const data = {
      guestName: form.guestName,
      phone: form.phone,
      banquetType: form.banquetType,
      peopleCount: form.peopleCount,
      expectedDate: form.expectedDate,
      preferredBrands: form.preferredBrands.join(','),
      notes: form.notes
    }
    await submitBooking(data)
    ElMessage.success('提交成功，我们将尽快与您联系')
    resetForm()
  } catch (e) {
    ElMessage.error(e.message || '提交失败，请稍后重试')
  } finally {
    submitting.value = false
  }
}

function resetForm() {
  formRef.value?.resetFields()
  form.peopleCount = null
  form.preferredBrands = []
  form.expectedDate = ''
}
</script>

<style scoped>
.banquet-page {
  min-height: 100vh;
  background: #f7f5f2;
}

.page-hero {
  background: url('/images/yh.jpg') center/cover no-repeat;
  color: #fff;
  text-align: center;
  padding: 80px 20px;
  position: relative;
}

.page-hero::after {
  content: '';
  position: absolute;
  inset: 0;
  background: rgba(0, 0, 0, 0.4);
}

.page-hero > * {
  position: relative;
  z-index: 1;
}

.page-hero h1 {
  font-size: 40px;
  margin-bottom: 12px;
  letter-spacing: 4px;
}

.page-hero p {
  font-size: 16px;
  opacity: 0.9;
}

.container {
  max-width: 880px;
  margin: 0 auto;
  padding: 40px 20px 60px;
}

/* 卡片容器：仿方案一 */
.banquet-card {
  background: #fff;
  border-radius: 16px;
  padding: 28px 32px 36px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.06);
}

/* 卡片头部：标题 + 操作图标 */
.card-header {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 14px;
}

.card-title {
  display: flex;
  align-items: center;
  gap: 10px;
}

.title-bar {
  width: 4px;
  height: 18px;
  background: #c0392b;
  border-radius: 2px;
}

.title-text {
  font-size: 16px;
  font-weight: 500;
  color: #1a1a1a;
  letter-spacing: 1px;
}

.card-actions {
  display: flex;
  gap: 12px;
  color: #999;
  cursor: pointer;
}

.action-icon {
  font-size: 18px;
  transition: color 0.2s;
}

.action-icon:hover {
  color: #c0392b;
}

/* 轮播图 */
.preview-carousel {
  border-radius: 12px;
  overflow: hidden;
  margin-bottom: 30px;
}

.preview-slide {
  width: 100%;
  height: 100%;
  background-size: cover;
  background-position: center;
  position: relative;
}

.preview-mask {
  position: absolute;
  inset: 0;
  background: linear-gradient(180deg, transparent 60%, rgba(0, 0, 0, 0.15));
}

.preview-empty {
  height: 320px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #999;
  background: #fafafa;
  border: 2px dashed #e0e0e0;
  border-radius: 12px;
  gap: 8px;
  margin-bottom: 30px;
}

/* 表单段 */
.card-section {
  margin-top: 6px;
}

.banquet-form {
  margin-top: 18px;
}

.form-footer {
  display: flex;
  justify-content: flex-end;
  gap: 12px;
  margin-top: 12px;
}

.el-button[type="danger"] {
  background: linear-gradient(135deg, #f15c5c, #ec8d68);
  border-color: transparent;
  min-width: 140px;
}

.el-button[type="danger"]:hover {
  background: linear-gradient(135deg, #d34747, #d4744f);
}

/* ===== 日期选择器：周一开始 + 中文表头 + 周末高亮 + 节日爱心 ===== */
:deep(.el-date-picker__header) {
  font-weight: 500;
}

:deep(.el-date-table th) {
  color: #555;
  font-weight: 500;
}

/* 周末单元格：背景浅红 + 文字红色 */
:deep(.el-date-table td.is-weekend) {
  background: #fff1f0;
}

:deep(.el-date-table td.is-weekend .el-date-table-cell) {
  color: #c0392b;
}

:deep(.el-date-table td.is-weekend .el-date-table-cell:hover) {
  background: #ffd6d2;
  color: #a5281b;
}

/* 节日单元格：渐变粉色背景 */
:deep(.el-date-table td.is-special) {
  background: linear-gradient(135deg, #fff5f7 0%, #fff0f3 100%);
}

:deep(.el-date-table td.is-special .el-date-table-cell) {
  color: #e0245e;
  font-weight: 500;
}

:deep(.el-date-table td.is-special .el-date-table-cell:hover) {
  background: linear-gradient(135deg, #ffe4ea 0%, #ffd1de 100%);
  color: #c01e54;
}

/* 单元格内容布局 */
.date-cell {
  position: relative;
  width: 100%;
  height: 30px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  box-sizing: border-box;
  line-height: 1;
  gap: 1px;
}

.date-num {
  line-height: 1;
}

.special-tip {
  font-size: 7px;
  line-height: 1;
  color: #e0245e;
  margin-top: 1px;
  max-width: 100%;
  white-space: nowrap;
  overflow: hidden;
  text-overflow: ellipsis;
}

.heart {
  position: absolute;
  top: 1px;
  right: 4px;
  color: #e0245e;
  font-size: 8px;
  line-height: 1;
  animation: heartbeat 1.5s ease-in-out infinite;
}

@keyframes heartbeat {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.2); }
}

@media (max-width: 640px) {
  .banquet-card {
    padding: 18px 16px 24px;
  }
  .page-hero h1 {
    font-size: 28px;
  }
}
</style>

<!-- 全局样式：date-picker 是 teleport 到 body 的，scoped 样式无法穿透 -->
<style>
.el-date-table td.is-weekend,
.el-date-table tr td.is-weekend {
  background: #fff1f0 !important;
}
.el-date-table td.is-weekend .el-date-table-cell {
  color: #c0392b !important;
}
.el-date-table td.is-weekend .el-date-table-cell:hover {
  background: #ffd6d2 !important;
  color: #a5281b !important;
}

.el-date-table td.is-special,
.el-date-table tr td.is-special {
  background: linear-gradient(135deg, #fff5f7 0%, #fff0f3 100%) !important;
}
.el-date-table td.is-special .el-date-table-cell {
  color: #e0245e !important;
  font-weight: 500 !important;
}
.el-date-table td.is-special .el-date-table-cell:hover {
  background: linear-gradient(135deg, #ffe4ea 0%, #ffd1de 100%) !important;
  color: #c01e54 !important;
}

@keyframes heartbeat {
  0%, 100% { transform: scale(1); }
  50% { transform: scale(1.2); }
}
</style>
