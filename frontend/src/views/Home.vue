<template>
  <div class="home-page">
    <!-- 全屏轮播 -->
    <section class="hero">
      <el-carousel height="560px" :interval="5000" arrow="always">
        <el-carousel-item v-for="(item, i) in slides" :key="i">
          <div class="slide" :style="{ background: item.bg }">
            <div class="slide-overlay">
              <h1>{{ item.title }}</h1>
              <p>{{ item.desc }}</p>
            </div>
          </div>
        </el-carousel-item>
      </el-carousel>
    </section>

    <!-- 品牌快速入口 -->
    <section class="brands-section">
      <div class="container">
        <h2 class="section-title">旗下品牌</h2>
        <p class="section-sub">四大品牌，覆盖餐饮与酒店，满足您的品质需求</p>
        <div class="brands-grid">
          <BrandCard
            v-for="brand in brands"
            :key="brand.id"
            :brand="brand"
            @click="$router.push({ path: '/hotels', query: { brand: brand.id } })"
          />
        </div>
      </div>
    </section>

    <!-- 精选美食预览 -->
    <section class="food-preview">
      <div class="container">
        <h2 class="section-title">精选美食</h2>
        <p class="section-sub">匠心烹制，味蕾的极致享受</p>
        <div class="food-grid">
          <div v-for="dish in featuredDishes" :key="dish.id" class="food-item">
            <div class="food-img" :style="{ background: dish.color }">
              <span class="food-placeholder">{{ dish.name }}</span>
            </div>
            <div class="food-info">
              <h4>{{ dish.name }}</h4>
              <p>{{ dish.description }}</p>
            </div>
          </div>
        </div>
        <div class="section-more">
          <el-button type="danger" round @click="$router.push('/food')">浏览更多美食</el-button>
        </div>
      </div>
    </section>

    <!-- 酒店预览 -->
    <section class="hotel-preview">
      <div class="hotel-hero-row">
        <aside class="hotel-side-box hotel-side-box-left">
          <div class="hotel-side-content">
            <h3>沉浸式客房体验</h3>
            <p>融合东方美学与现代智能，为您打造安静舒适的私享空间。每间客房均选用高级寝具、静音空调与定制化照明，细节处体现尊贵品质。</p>
          </div>
        </aside>

        <div class="hotel-hero-carousel">
          <el-carousel height="380px" :autoplay="true" :interval="5000" arrow="always" trigger="click">
            <el-carousel-item v-for="(img, index) in hotelSlides" :key="index">
              <div class="hotel-hero-slide" :style="{ backgroundImage: `url(${img})` }"></div>
            </el-carousel-item>
          </el-carousel>
          <div class="hotel-hero-overlay">
            <h2 class="section-title">品质住宿</h2>
            <p class="section-sub">东方美学与现代智能的完美融合</p>
          </div>
        </div>

        <aside class="hotel-side-box hotel-side-box-right">
          <div class="hotel-side-content">
            <h3>专属礼遇服务</h3>
            <p>24小时礼宾与管家服务，配备高级浴品与快速入住体验，让您在旅途中的每一刻，都能享受尊贵而贴心的待客之道。</p>
          </div>
        </aside>
      </div>
      <div class="container">
        <div class="hotel-cards">
          <div v-for="hotel in hotelBrands" :key="hotel.id" class="hotel-card">
            <div class="hotel-img" :style="{ background: hotel.color }">
              <span class="hotel-placeholder">{{ hotel.name }}</span>
            </div>
            <div class="hotel-info">
              <h3>{{ hotel.name }}</h3>
              <p>{{ hotel.tagline }}</p>
            </div>
          </div>
        </div>
      </div>
    </section>
  </div>
</template>

<script setup>
import { brands } from '../config/brands'
import { dishes } from '../config/dishes'
import BrandCard from '../components/BrandCard.vue'

const slides = [
  { title: '国恒品悦酒店', desc: '经典淮扬菜', bg: "url('/images/ghpymt.jpg') center/cover no-repeat" },
  { title: '年年有鱼·全鱼宴', desc: '以江河鲜鱼为特色，打造全鱼盛宴', bg: "url('/images/nnyy.jpg') center/cover no-repeat" },
  { title: '28层佛跳墙', desc: '28层食材层层堆叠，闽菜官府菜精髓', bg: "url('/images/ftq.jpg') center/cover no-repeat" },
  { title: '华新品悦酒店', desc: '新中式轻奢，东方美学与智能设施融合', bg: "url('/images/hxpy.jpg') center/cover no-repeat" }
]

const featuredDishes = dishes.slice(0, 4).map((d, i) => ({
  ...d,
  color: ['#3498db', '#e74c3c', '#f39c12', '#2ecc71'][i]
}))

const hotelBrands = brands.filter(b => b.type === '酒店').map(b => ({
  ...b,
  color: b.id === 'hxpy' ? '#2ecc71' : '#3498db'
}))

const hotelSlides = ['/images/zs1.jpg', '/images/zs2.jpg', '/images/zs3.jpg','/images/zs5.jpg','/images/zs6.jpg']
</script>

<style scoped>
.hero { margin-bottom: 0; }

.slide {
  height: 100%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.slide-overlay {
  text-align: center;
  color: #fff;
}

.slide-overlay h1 {
  font-size: 48px;
  font-weight: 600;
  margin-bottom: 16px;
  text-shadow: 0 2px 8px rgba(0,0,0,0.3);
}

.slide-overlay p {
  font-size: 20px;
  opacity: 0.9;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 0 20px;
}

.section-title {
  font-size: 32px;
  font-weight: 600;
  text-align: center;
  margin-bottom: 12px;
  color: #1a1a1a;
}

.section-sub {
  text-align: center;
  color: #888;
  font-size: 16px;
  margin-bottom: 40px;
}

.brands-section {
  padding: 80px 0;
  background: #fff;
}

.brands-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

.food-preview {
  padding: 80px 0;
  background: #f8f9fa;
}

.food-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

.food-item {
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  transition: transform 0.3s;
}

.food-item:hover { transform: translateY(-4px); }

.food-img {
  height: 180px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.food-placeholder {
  color: #fff;
  font-size: 18px;
  font-weight: 600;
}

.food-info {
  padding: 16px;
}

.food-info h4 {
  font-size: 16px;
  margin-bottom: 6px;
  color: #1a1a1a;
}

.food-info p {
  font-size: 13px;
  color: #999;
  line-height: 1.5;
}

.section-more {
  text-align: center;
  margin-top: 40px;
}

.hotel-preview {
  padding: 0 0 80px;
  background: #fff;
}

.hotel-hero-row {
  display: flex;
  align-items: stretch;
  justify-content: center;
  gap: 18px;
  margin-bottom: 40px;
}

.hotel-side-box {
  flex: 0 0 220px;
  background: rgba(237, 242, 247, 0.95);
  border-radius: 24px;
  padding: 28px 22px;
  box-shadow: 0 10px 30px rgba(0,0,0,0.05);
  display: flex;
  align-items: center;
}

.hotel-side-content {
  width: 100%;
}

.hotel-side-content h3 {
  font-size: 20px;
  margin-bottom: 14px;
  color: #1a1a1a;
}

.hotel-side-content p {
  font-size: 14px;
  color: #555;
  line-height: 1.75;
}

.hotel-hero-carousel {
  position: relative;
  flex: 1;
  min-width: 520px;
  max-width: 860px;
}

.hotel-hero-slide {
  height: 520px;
  background-size: cover;
  background-position: center;
  background-repeat: no-repeat;
  border-radius: 24px;
  overflow: hidden;
}

.hotel-hero-overlay {
  position: absolute;
  inset: 0;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  background: rgba(0, 0, 0, 0.22);
  color: #fff;
  text-align: center;
  padding: 20px;
}

.hotel-hero-overlay .section-title,
.hotel-hero-overlay .section-sub {
  color: #fff;
}

.hotel-hero-overlay .section-title {
  font-size: 42px;
  margin-bottom: 12px;
}

.hotel-hero-overlay .section-sub {
  font-size: 18px;
}

@media (max-width: 1100px) {
  .hotel-hero-row {
    flex-direction: column;
    align-items: center;
  }

  .hotel-side-box {
    width: 100%;
    max-width: 760px;
  }

  .hotel-hero-carousel {
    min-width: auto;
    max-width: 100%;
  }
}

@media (max-width: 768px) {
  .hotel-hero-row {
    gap: 14px;
  }

  .hotel-side-box {
    padding: 22px;
  }

  .hotel-hero-slide {
    height: 380px;
  }
}

.hotel-cards {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-top: 40px;
}

.hotel-card {
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  transition: transform 0.3s;
}

.hotel-card:hover { transform: translateY(-4px); }

.hotel-img {
  height: 240px;
  display: flex;
  align-items: center;
  justify-content: center;
}

.hotel-placeholder {
  color: #fff;
  font-size: 24px;
  font-weight: 600;
}

.hotel-info {
  padding: 20px;
  background: #fff;
}

.hotel-info h3 {
  font-size: 20px;
  margin-bottom: 8px;
}

.hotel-info p {
  font-size: 14px;
  color: #888;
}

@media (max-width: 768px) {
  .brands-grid { grid-template-columns: repeat(2, 1fr); }
  .food-grid { grid-template-columns: repeat(2, 1fr); }
  .hotel-cards { grid-template-columns: 1fr; }
  .slide-overlay h1 { font-size: 28px; }
  .slide-overlay p { font-size: 16px; }
}
</style>
