<template>
  <div class="hotels-page">
    <div class="page-hero">
      <h1>酒店介绍</h1>
      <p>锦龙旗下四大品牌，覆盖高端餐饮与精品酒店</p>
    </div>

    <div class="container">
      <el-tabs v-model="activeTab" type="border-card" class="brand-tabs">
        <el-tab-pane v-for="brand in brands" :key="brand.id" :label="brand.name" :name="brand.id">
          <div class="brand-detail">
            <div class="brand-header">
              <span class="brand-type-tag" :style="{ background: brand.color }">{{ brand.type }}</span>
              <h2>{{ brand.name }}</h2>
              <p class="brand-tagline">{{ brand.tagline }}</p>
            </div>

            <div class="brand-body">
              <div class="brand-slider">
                <el-carousel height="340px" :autoplay="true" arrow="always" trigger="click">
                  <el-carousel-item v-for="(img, index) in getSliderImages(brand.id)" :key="index">
                    <img class="slider-image" :src="img" alt="酒店图片" loading="lazy" />
                  </el-carousel-item>
                </el-carousel>
              </div>

              <div class="brand-info">
                <div class="brand-desc">
                  <p v-for="(para, idx) in (brand.longDescription || brand.tagline + '，致力于为客户提供卓越的品质体验。更多详细介绍待补充。').split('\n').filter(Boolean)" :key="idx">{{ para }}</p>
                </div>

                <el-descriptions :column="1" border>
                  <el-descriptions-item label="地址">{{ brand.address }}</el-descriptions-item>
                  <el-descriptions-item label="电话">{{ brand.phone }}</el-descriptions-item>
                  <el-descriptions-item label="营业时间">{{ brand.hours }}</el-descriptions-item>
                </el-descriptions>
              </div>
            </div>
          </div>
        </el-tab-pane>
      </el-tabs>
    </div>
  </div>
</template>

<script setup>
import { ref, watch } from 'vue'
import { useRoute } from 'vue-router'
import { brands } from '../config/brands'

const route = useRoute()

const activeTab = ref(route.query.brand || brands[0].id)

watch(() => route.query.brand, (newBrand) => {
  if (newBrand) activeTab.value = newBrand
})

const brandSliderMap = {
  nyyy: ['/images/nnyy2.jpg', '/images/nnyy3.jpg'],
  ftq: ['/images/ftq.jpg','/images/yh2.jpg'],
  hxpy: ['/images/py1.jpg','/images/py3.jpg'],
  ghpy: ['/images/gh1.jpg','/images/gh2.jpg']
}

const getSliderImages = (brandId) => {
  return brandSliderMap[brandId] || ['/images/ftq.jpg']
}
</script>

<style scoped>
.page-hero {
  background: linear-gradient(135deg, #2c3e50, #34495e);
  color: #fff;
  text-align: center;
  padding: 60px 20px;
}

.page-hero h1 {
  font-size: 36px;
  margin-bottom: 12px;
}

.page-hero p {
  font-size: 16px;
  opacity: 0.8;
}

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
}

.brand-tabs {
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
}

.brand-detail {
  padding: 20px;
}

.brand-header {
  margin-bottom: 30px;
}

.brand-type-tag {
  display: inline-block;
  color: #fff;
  font-size: 12px;
  padding: 3px 12px;
  border-radius: 4px;
  margin-bottom: 12px;
}

.brand-header h2 {
  font-size: 28px;
  margin-bottom: 8px;
}

.brand-tagline {
  font-size: 16px;
  color: #888;
}

.brand-body {
  display: block;
}

.brand-slider {
  float: left;
  width: min(42%, 420px);
  min-width: 280px;
  margin-right: 24px;
  margin-bottom: 24px;
}

.slider-image {
  width: 100%;
  height: 340px;
  display: block;
  object-fit: cover;
  border-radius: 12px;
}

.brand-info {
  overflow: hidden;
}

.brand-desc p {
  font-size: 15px;
  line-height: 1.8;
  color: #555;
  margin-bottom: 12px;
}

.brand-desc p:last-child {
  margin-bottom: 0;
}

@media (max-width: 1024px) {
  .brand-slider {
    float: none;
    width: 100%;
    margin-right: 0;
  }
}

@media (max-width: 768px) {
  .brand-body {
    display: block;
  }
}
</style>
