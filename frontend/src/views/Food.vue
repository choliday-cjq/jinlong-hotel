<template>
  <div class="food-page">
    <div class="page-hero">
      <h1>美食鉴赏</h1>
      <p>匠心烹制，品味舌尖上的盛宴</p>
    </div>

    <div class="container">
      <!-- 品牌筛选 -->
      <div class="filter-bar">
        <el-radio-group v-model="filterBrand" size="large">
          <el-radio-button label="all">全部品牌</el-radio-button>
          <el-radio-button label="nyyy">年年有鱼·全鱼宴</el-radio-button>
          <el-radio-button label="ftq">28层佛跳墙</el-radio-button>
        </el-radio-group>
      </div>

      <!-- 菜品网格 -->
      <div class="dishes-grid">
        <div
          v-for="dish in filteredDishes"
          :key="dish.id"
          class="dish-card"
          @click="openLightbox(dish)"
        >
          <div class="dish-img" :style="{ background: dishDisplayColor(dish) }">
            <div class="dish-overlay">
              <span>{{ dish.name }}</span>
            </div>
          </div>
          <div class="dish-info">
            <h4>{{ dish.name }}</h4>
            <p>{{ dish.description }}</p>
          </div>
        </div>
      </div>

      <div v-if="filteredDishes.length === 0" class="empty-state">
        <p>暂无菜品，敬请期待</p>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import { dishes } from '../config/dishes'

const filterBrand = ref('all')

const filteredDishes = computed(() => {
  if (filterBrand.value === 'all') return dishes
  return dishes.filter(d => d.brandId === filterBrand.value)
})

const dishColors = ['#3498db', '#e74c3c', '#f39c12', '#2ecc71', '#9b59b6', '#1abc9c', '#e67e22', '#2c3e50']
function dishDisplayColor(dish) {
  return dishColors[dish.id % dishColors.length]
}

function openLightbox(dish) {
  alert('灯箱效果 — 后期放入真实图片后启用完整浏览功能')
}
</script>

<style scoped>
.page-hero {
  background-image: linear-gradient(rgba(0,0,0,0.25), rgba(0,0,0,0.25)), url('https://images.unsplash.com/photo-1504674900247-0877df9cc836?auto=format&fit=crop&w=1950&q=80');
  background-size: cover;
  background-position: center;
  color: #fff;
  text-align: center;
  padding: 80px 20px;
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

.filter-bar {
  text-align: center;
  margin-bottom: 40px;
}

.dishes-grid {
  display: grid;
  grid-template-columns: repeat(4, 1fr);
  gap: 24px;
}

.dish-card {
  background: #fff;
  border-radius: 12px;
  overflow: hidden;
  box-shadow: 0 2px 12px rgba(0,0,0,0.08);
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
}

.dish-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0,0,0,0.12);
}

.dish-img {
  height: 200px;
  position: relative;
  overflow: hidden;
}

.dish-overlay {
  position: absolute;
  inset: 0;
  background: rgba(0,0,0,0.3);
  display: flex;
  align-items: center;
  justify-content: center;
  opacity: 0;
  transition: opacity 0.3s;
}

.dish-card:hover .dish-overlay {
  opacity: 1;
}

.dish-overlay span {
  color: #fff;
  font-size: 20px;
  font-weight: 600;
}

.dish-info {
  padding: 16px;
}

.dish-info h4 {
  font-size: 16px;
  margin-bottom: 6px;
}

.dish-info p {
  font-size: 13px;
  color: #999;
  line-height: 1.5;
}

.empty-state {
  text-align: center;
  padding: 80px 0;
  color: #999;
}

@media (max-width: 768px) {
  .dishes-grid {
    grid-template-columns: repeat(2, 1fr);
  }
}
</style>
