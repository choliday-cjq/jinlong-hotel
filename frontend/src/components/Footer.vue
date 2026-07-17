<template>
  <footer class="site-footer">
    <div class="footer-links">
      <div class="footer-logo">
        <img src="/images/weblogo.png" alt="锦龙酒店管理公司" />
      </div>
      <router-link to="/">首页</router-link>
      <router-link to="/hotels">酒店介绍</router-link>
      <router-link to="/food">美食鉴赏</router-link>
      <router-link to="/banquet">宴会预定</router-link>
       <router-link to="/contact">联系方式</router-link>
    </div>
  </footer>
</template>

<style scoped>
.site-footer {
  background: #1a1a1a;
  padding: 14px 20px;
  margin-top: 20px;
}

.footer-links {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: center;
  align-items: center;
  gap: 24px;
  flex-wrap: wrap;
}

.footer-logo {
  display: flex;
  align-items: center;
}

.footer-logo img {
  width: 32px;
  height: auto;
  display: block;
}

.footer-links a {
  color: #ccc;
  text-decoration: none;
  font-size: 14px;
  transition: color 0.2s ease;
}

.footer-links a:hover {
  color: #fff;
}
</style>
