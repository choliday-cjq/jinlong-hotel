<template>
  <header class="nav-bar">
    <div class="nav-container">
      <div class="nav-top">
        <div class="logo" @click="$router.push('/')">
          <img class="logo-icon" src="/images/weblogo.png" alt="锦龙酒店管理公司" />
          <span class="logo-text">锦龙酒店管理公司</span>
        </div>
        <div class="admin-link" @click="handleSelect('/admin')">
          <span class="admin-icon">🔧</span>
          后台管理
        </div>
      </div>
      <el-menu
        :default-active="activeMenu"
        mode="horizontal"
        :ellipsis="false"
        class="nav-menu"
        @select="handleSelect"
      >
        <el-menu-item index="/">首页</el-menu-item>
        <el-menu-item index="/hotels">酒店介绍</el-menu-item>
        <el-menu-item index="/food">美食鉴赏</el-menu-item>
        <el-menu-item index="/banquet">宴会预定</el-menu-item>
        <el-menu-item index="/contact">联系方式</el-menu-item>
      </el-menu>
    </div>
  </header>
</template>

<script setup>
import { computed } from 'vue'
import { useRoute, useRouter } from 'vue-router'

const route = useRoute()
const router = useRouter()

const activeMenu = computed(() => {
  if (route.path.startsWith('/hotels')) return '/hotels'
  if (route.path.startsWith('/food')) return '/food'
  if (route.path.startsWith('/banquet')) return '/banquet'
  if (route.path.startsWith('/contact')) return '/contact'
  if (route.path.startsWith('/admin')) return '/admin'
  return '/'
})

function handleSelect(index) {
  router.push(index)
}
</script>

<style scoped>
.nav-bar {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  z-index: 1000;
  background: rgba(255, 255, 255, 0.95);
  backdrop-filter: blur(10px);
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.08);
  padding: 0;
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.nav-top {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 60px;
  gap: 24px;
  position: relative;
}

.logo {
  cursor: pointer;
  white-space: nowrap;
  display: inline-flex;
  align-items: center;
  gap: 12px;
}

.logo-icon {
  width: 42px;
  height: 42px;
  object-fit: contain;
}

.admin-link {
  position: absolute;
  right: 20px;
}

.logo-text {
  font-size: 24px;
  font-weight: 600;
  color: #1a1a1a;
  letter-spacing: 1.5px;
  font-family: 'STKaiti', 'KaiTi', 'Microsoft YaHei', sans-serif;
  text-shadow: 1px 1px 2px rgba(0, 0, 0, 0.12);
  transform: translateY(-1px);
}

.admin-link {
  cursor: pointer;
  font-size: 14px;
  font-weight: 500;
  color: #333;
  transition: color 0.2s ease;
  display: inline-flex;
  align-items: center;
  gap: 6px;
}

.admin-link:hover {
  color: #c0392b;
}

.admin-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 20px;
  height: 20px;
  font-size: 14px;
}

.nav-menu {
  display: flex;
  justify-content: center;
  border-bottom: none;
}

.nav-menu .el-menu-item {
  border-bottom: 2px solid transparent !important;
  height: 50px;
  line-height: 50px;
  font-size: 15px;
  color: #333;
  padding: 0 18px;
  font-family: 'STKaiti', 'KaiTi', 'Microsoft YaHei', sans-serif;
  letter-spacing: 0.5px;
  transition: color 0.2s ease, border-color 0.2s ease;
}

.nav-menu .el-menu-item:hover {
  color: #c0392b;
}

.nav-menu .el-menu-item.is-active {
  color: #c0392b;
  border-bottom-color: #c0392b !important;
}

@media (max-width: 768px) {
  .logo-text {
    font-size: 18px;
  }
  .admin-link {
    font-size: 13px;
  }
  .nav-menu .el-menu-item {
    font-size: 13px;
    padding: 0 10px;
  }
  .nav-container {
    padding: 0 10px;
  }
}
</style>
