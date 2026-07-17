<template>
  <div class="contact-page">
    <div class="page-hero">
      <h1>联系方式</h1>
      <p>四大品牌联系方式，期待您的光临</p>
    </div>

    <div class="container">
      <div class="contact-grid">
        <el-card
          v-for="brand in brands"
          :key="brand.id"
          class="contact-card"
          :class="{ active: selectedBrand?.id === brand.id }"
          shadow="hover"
          @click="selectBrand(brand)"
        >
          <div class="card-header">
            <span class="brand-badge" :style="{ background: brand.color }">{{ brand.type }}</span>
            <h3>{{ brand.name }}</h3>
          </div>
          <div class="card-body">
            <div class="info-item">
              <el-icon><Location /></el-icon>
              <span>{{ brand.address }}</span>
            </div>
            <div class="info-item">
              <el-icon><Phone /></el-icon>
              <span>{{ brand.phone }}</span>
            </div>
            <div class="info-item">
              <el-icon><Clock /></el-icon>
              <span>{{ brand.hours }}</span>
            </div>
            <el-button
              type="primary"
              :color="brand.color"
              class="map-btn"
              @click.stop="openAmap(brand)"
            >
              <el-icon><MapLocation /></el-icon>
              高德地图
            </el-button>
          </div>
        </el-card>
      </div>

      <!-- 地图区域 -->
      <div class="map-section">
        <div class="map-toolbar">
          <span class="map-title">品牌位置</span>
          <span v-if="selectedBrand" class="map-subtitle">{{ selectedBrand.name }}</span>
        </div>
        <div ref="mapRef" class="map-container">
          <div v-if="!hasKey" class="map-placeholder">
            <el-icon :size="36"><MapLocation /></el-icon>
            <p>地图区域 — 可嵌入高德地图</p>
            <small>
              请在 <code>frontend/src/views/Contact.vue</code> 中把
              <code>AMAP_KEY</code> 替换为你的高德 Key 后刷新页面
            </small>
            <el-button type="primary" class="apply-key-btn" @click="openAmapApply">
              申请高德 Key
            </el-button>
          </div>
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { brands } from '../config/brands'
import { Location, Phone, Clock, MapLocation } from '@element-plus/icons-vue'

// 高德地图 Key：请前往 https://lbs.amap.com/api/javascript-api-v2/guide/abc/prepare 申请
const AMAP_KEY = 'YOUR_AMAP_KEY'
const hasKey = AMAP_KEY && AMAP_KEY !== 'YOUR_AMAP_KEY'

const mapRef = ref(null)
const selectedBrand = ref(brands[0])

onMounted(() => {
  if (hasKey) {
    loadAmap()
  }
})

function selectBrand(brand) {
  selectedBrand.value = brand
  if (hasKey && window.AMap && window.mapInstance) {
    searchBrand(brand)
  }
}

function loadAmap() {
  if (window.AMap) {
    initMap()
    return
  }
  const script = document.createElement('script')
  script.src = `https://webapi.amap.com/maps?v=2.0&key=${AMAP_KEY}&plugin=AMap.PlaceSearch`
  script.onload = () => initMap()
  script.onerror = () => console.error('高德地图加载失败')
  document.head.appendChild(script)
}

function initMap() {
  const AMap = window.AMap
  if (!AMap || !mapRef.value) return

  window.mapInstance = new AMap.Map(mapRef.value, {
    zoom: 14,
    center: [120.467, 32.533]
  })

  AMap.plugin(['AMap.PlaceSearch'], () => {
    window.placeSearch = new AMap.PlaceSearch({ city: '海安市' })
    searchBrand(selectedBrand.value)
  })
}

function searchBrand(brand) {
  if (!window.placeSearch || !window.mapInstance) return
  window.placeSearch.search(brand.name, (status, result) => {
    if (status === 'complete' && result.info === 'OK') {
      const pois = result.poiList?.pois || []
      if (pois.length > 0) {
        const poi = pois[0]
        window.mapInstance.setCenter(poi.location)
        const marker = new window.AMap.Marker({
          position: poi.location,
          title: brand.name
        })
        window.mapInstance.clearMap()
        marker.setMap(window.mapInstance)
      }
    }
  })
}

function openAmap(brand) {
  const url = `https://ditu.amap.com/search?query=${encodeURIComponent(brand.name)}&city=320621`
  window.open(url, '_blank')
}

function openAmapApply() {
  window.open('https://lbs.amap.com/api/javascript-api-v2/guide/abc/prepare', '_blank')
}
</script>

<style scoped>
.page-hero {
  background: linear-gradient(135deg, #27ae60, #2ecc71);
  color: #fff;
  text-align: center;
  padding: 60px 20px;
}

.page-hero h1 { font-size: 36px; margin-bottom: 12px; }
.page-hero p { font-size: 16px; opacity: 0.8; }

.container {
  max-width: 1200px;
  margin: 0 auto;
  padding: 40px 20px;
}

.contact-grid {
  display: grid;
  grid-template-columns: repeat(2, 1fr);
  gap: 24px;
  margin-bottom: 40px;
}

.contact-card {
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
  border: 2px solid transparent;
}

.contact-card:hover,
.contact-card.active {
  transform: translateY(-2px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.1);
  border-color: var(--el-color-primary);
}

.card-header {
  margin-bottom: 20px;
}

.brand-badge {
  display: inline-block;
  color: #fff;
  font-size: 12px;
  padding: 2px 10px;
  border-radius: 4px;
  margin-bottom: 10px;
}

.card-header h3 {
  font-size: 20px;
  color: #1a1a1a;
}

.info-item {
  display: flex;
  align-items: flex-start;
  gap: 10px;
  margin-bottom: 14px;
  font-size: 14px;
  color: #555;
  line-height: 1.6;
}

.info-item .el-icon {
  margin-top: 2px;
  color: #999;
  flex-shrink: 0;
}

.map-btn {
  margin-top: 8px;
  width: 100%;
}

.map-section {
  margin-top: 40px;
}

.map-toolbar {
  display: flex;
  align-items: center;
  gap: 12px;
  margin-bottom: 16px;
}

.map-title {
  font-size: 18px;
  font-weight: 500;
  color: #1a1a1a;
}

.map-subtitle {
  font-size: 14px;
  color: #888;
}

.map-container {
  height: 360px;
  border-radius: 12px;
  overflow: hidden;
  background: #f5f5f5;
  border: 1px solid #e0e0e0;
}

.map-placeholder {
  height: 100%;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  color: #999;
  text-align: center;
  padding: 20px;
}

.map-placeholder p {
  margin-top: 12px;
  font-size: 16px;
}

.map-placeholder small {
  margin-top: 8px;
  font-size: 13px;
  color: #bbb;
  max-width: 500px;
  line-height: 1.6;
}

.map-placeholder code {
  background: #e8e8e8;
  padding: 2px 6px;
  border-radius: 4px;
  font-family: 'Courier New', monospace;
  color: #666;
}

.apply-key-btn {
  margin-top: 16px;
}

@media (max-width: 768px) {
  .contact-grid {
    grid-template-columns: 1fr;
  }
  .map-container {
    height: 280px;
  }
}
</style>
