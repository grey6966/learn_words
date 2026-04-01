<template>
  <div class="statistics">
    <div class="header">
      <h2>📊 学习统计</h2>
    </div>

    <div class="stats-grid">
      <div class="stat-card">
        <div class="stat-icon">📚</div>
        <div class="stat-number">{{ stats.learnedWords || 0 }}</div>
        <div class="stat-label">已学习单词</div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">✅</div>
        <div class="stat-number">{{ stats.knownWords || 0 }}</div>
        <div class="stat-label">已掌握单词</div>
      </div>

      <div class="stat-card">
        <div class="stat-icon">❌</div>
        <div class="stat-number">{{ stats.wrongWords || 0 }}</div>
        <div class="stat-label">待复习单词</div>
      </div>
    </div>

    <div class="progress-card">
      <h3>学习进度</h3>
      <div class="progress-bar-container">
        <div class="progress-bar" :style="{ width: progressPercent + '%' }"></div>
      </div>
      <div class="progress-text">
        掌握率：{{ progressPercent.toFixed(1) }}%
      </div>
    </div>

    <div class="tips-card">
      <h3>💡 学习建议</h3>
      <ul>
        <li>每天坚持学习，日积月累效果最好</li>
        <li>定期复习错词本中的单词</li>
        <li>结合例句记忆，效果更佳</li>
        <li>学习时可以大声朗读，增强记忆</li>
      </ul>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { getStatistics } from '../api'

const stats = ref({})

const loadStatistics = async () => {
  try {
    const res = await getStatistics()
    stats.value = res.data
  } catch (err) {
    console.error('加载统计数据失败', err)
  }
}

const progressPercent = computed(() => {
  if (!stats.value.learnedWords) return 0
  return (stats.value.knownWords / stats.value.learnedWords) * 100
})

onMounted(() => {
  loadStatistics()
})
</script>

<style scoped>
.header {
  margin-bottom: 30px;
}

.header h2 {
  color: white;
  font-size: 28px;
}

.stats-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 20px;
  margin-bottom: 30px;
}

.stat-card {
  background: white;
  border-radius: 20px;
  padding: 30px 20px;
  text-align: center;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  transition: all 0.3s;
}

.stat-card:hover {
  transform: translateY(-5px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.15);
}

.stat-icon {
  font-size: 40px;
  margin-bottom: 15px;
}

.stat-number {
  font-size: 36px;
  font-weight: 700;
  color: #667eea;
  margin-bottom: 8px;
}

.stat-label {
  font-size: 14px;
  color: #999;
}

.progress-card {
  background: white;
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  margin-bottom: 30px;
}

.progress-card h3 {
  color: #333;
  margin-bottom: 20px;
  font-size: 18px;
}

.progress-bar-container {
  height: 20px;
  background: #f0f0f0;
  border-radius: 10px;
  overflow: hidden;
  margin-bottom: 15px;
}

.progress-bar {
  height: 100%;
  background: linear-gradient(90deg, #667eea 0%, #764ba2 100%);
  border-radius: 10px;
  transition: width 0.5s ease;
}

.progress-text {
  text-align: right;
  font-size: 16px;
  font-weight: 600;
  color: #667eea;
}

.tips-card {
  background: white;
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
}

.tips-card h3 {
  color: #333;
  margin-bottom: 20px;
  font-size: 18px;
}

.tips-card ul {
  list-style: none;
}

.tips-card li {
  padding: 10px 0;
  color: #666;
  line-height: 1.6;
  border-bottom: 1px solid #f0f0f0;
}

.tips-card li:last-child {
  border-bottom: none;
}

@media (max-width: 640px) {
  .stats-grid {
    grid-template-columns: 1fr;
  }
}
</style>
