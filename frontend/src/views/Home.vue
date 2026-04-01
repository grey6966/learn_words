<template>
  <div class="home">
    <div class="hero">
      <h2>欢迎使用背单词应用 🌟</h2>
      <p>轻松学习，高效记忆</p>
    </div>

    <div class="stats-container" v-if="statistics">
      <div class="stat-card">
        <div class="stat-icon">📖</div>
        <div class="stat-content">
          <div class="stat-number">{{ statistics.totalWords }}</div>
          <div class="stat-label">总单词数</div>
        </div>
      </div>
      <div class="stat-card mastered">
        <div class="stat-icon">🎓</div>
        <div class="stat-content">
          <div class="stat-number">{{ statistics.masteredWords }}</div>
          <div class="stat-label">已掌握</div>
        </div>
      </div>
      <div class="stat-card know">
        <div class="stat-icon">✅</div>
        <div class="stat-content">
          <div class="stat-number">{{ statistics.knowWords }}</div>
          <div class="stat-label">认识</div>
        </div>
      </div>
      <div class="stat-card unknown">
        <div class="stat-icon">❓</div>
        <div class="stat-content">
          <div class="stat-number">{{ statistics.unknownWords }}</div>
          <div class="stat-label">不认识</div>
        </div>
      </div>
    </div>

    <div class="progress-section" v-if="statistics">
      <h3>学习进度</h3>
      <div class="progress-bar-container">
        <div class="progress-bar" :style="{ width: statistics.masteredRate + '%' }"></div>
      </div>
      <p class="progress-text">已掌握 {{ statistics.masteredRate.toFixed(1) }}%</p>
    </div>

    <div class="actions">
      <router-link to="/study" class="btn btn-primary">开始学习 🚀</router-link>
      <router-link to="/wrong-words" class="btn btn-secondary">复习错词 📝</router-link>
    </div>
  </div>
</template>

<script>
import { wordApi } from '../api'

export default {
  name: 'Home',
  data() {
    return {
      statistics: null
    }
  },
  mounted() {
    this.loadStatistics()
  },
  methods: {
    async loadStatistics() {
      try {
        const response = await wordApi.getStatistics()
        this.statistics = response.data
      } catch (error) {
        console.error('加载统计数据失败', error)
      }
    }
  }
}
</script>

<style scoped>
.home {
  text-align: center;
}

.hero {
  background: white;
  padding: 3rem 2rem;
  border-radius: 20px;
  margin-bottom: 2rem;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

.hero h2 {
  font-size: 2.5rem;
  color: #333;
  margin-bottom: 0.5rem;
}

.hero p {
  font-size: 1.2rem;
  color: #666;
}

.stats-container {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(200px, 1fr));
  gap: 1.5rem;
  margin-bottom: 2rem;
}

.stat-card {
  background: white;
  padding: 1.5rem;
  border-radius: 16px;
  display: flex;
  align-items: center;
  gap: 1rem;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s;
}

.stat-card:hover {
  transform: translateY(-5px);
}

.stat-icon {
  font-size: 2.5rem;
}

.stat-content {
  text-align: left;
}

.stat-number {
  font-size: 2rem;
  font-weight: bold;
  color: #333;
}

.stat-label {
  color: #666;
  font-size: 0.9rem;
}

.progress-section {
  background: white;
  padding: 2rem;
  border-radius: 16px;
  margin-bottom: 2rem;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
}

.progress-section h3 {
  color: #333;
  margin-bottom: 1rem;
}

.progress-bar-container {
  height: 30px;
  background: #e0e0e0;
  border-radius: 15px;
  overflow: hidden;
  margin-bottom: 0.5rem;
}

.progress-bar {
  height: 100%;
  background: linear-gradient(90deg, #667eea, #764ba2);
  border-radius: 15px;
  transition: width 0.5s ease;
}

.progress-text {
  color: #666;
  font-size: 1.1rem;
}

.actions {
  display: flex;
  gap: 1rem;
  justify-content: center;
  flex-wrap: wrap;
}

.btn {
  padding: 1rem 2.5rem;
  border-radius: 30px;
  font-size: 1.1rem;
  font-weight: 600;
  text-decoration: none;
  transition: all 0.3s;
  border: none;
  cursor: pointer;
}

.btn-primary {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.btn-primary:hover {
  transform: scale(1.05);
  box-shadow: 0 10px 25px rgba(102, 126, 234, 0.4);
}

.btn-secondary {
  background: white;
  color: #667eea;
  border: 2px solid #667eea;
}

.btn-secondary:hover {
  background: #667eea;
  color: white;
}
</style>
