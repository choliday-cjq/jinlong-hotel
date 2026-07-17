<template>
  <div class="brand-card" :style="{ borderTopColor: brand.color }" @click="$emit('click')">
    <div class="card-tag">{{ brand.type }}</div>
    <h3 class="card-name">{{ brand.name }}</h3>
    <p class="card-desc">{{ brand.tagline }}</p>
    <span class="card-link">了解更多 →</span>
  </div>
</template>

<script setup>
defineProps({
  brand: { type: Object, required: true }
})
defineEmits(['click'])
</script>

<style scoped>
.brand-card {
  background: #fff;
  border-radius: 12px;
  border-top: 4px solid;
  padding: 28px 24px;
  cursor: pointer;
  transition: transform 0.3s, box-shadow 0.3s;
  box-shadow: 0 2px 12px rgba(0, 0, 0, 0.08);
}

.brand-card:hover {
  transform: translateY(-4px);
  box-shadow: 0 8px 24px rgba(0, 0, 0, 0.12);
}

.card-tag {
  display: inline-block;
  background: #f5f5f5;
  color: #666;
  font-size: 12px;
  padding: 2px 10px;
  border-radius: 4px;
  margin-bottom: 12px;
}

.card-name {
  font-size: 20px;
  font-weight: 600;
  color: #1a1a1a;
  margin-bottom: 8px;
}

.card-desc {
  font-size: 14px;
  color: #666;
  line-height: 1.6;
  margin-bottom: 16px;
}

.card-link {
  font-size: 14px;
  color: #c0392b;
  font-weight: 500;
}
</style>
