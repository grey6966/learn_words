<template>
  <div class="progress-page">
    <div class="card">
      <div class="card-title">📊 学习进度统计</div>
      
      <div class="overall-progress">
        <h3>总体学习进度</h3>
        <div class="progress-display">
          <div class="progress-circle">
            <svg viewBox="0 0 100 100">
              <circle cx="50" cy="50" r="45" fill="none" stroke="#e0e0e0" stroke-width="8"/>
              <circle cx="50" cy="50" r="45" fill="none" 
                :stroke-dasharray="progressRate * 2.83" 
                stroke-dashoffset="0"
                stroke-width="8" 
                stroke-linecap="round"
                stroke="url(#gradient)"/>
              <defs>
                <linearGradient id="gradient" x1="0%" y1="0%" x2="100%" y2="0%">
                  <stop offset="0%" stop-color="#667eea"/>
                  <stop offset="100%" stop-color="#764ba2"/>
                </linearGradient>
              </defs>
            </svg>
            <div class="progress-text">
              <div class="progress-number">{{ progress.progressRate }}%</div>
              <div class="progress-label">完成率</div>
            </div>
          </div>
        </div>
      </div>

      <div class="stat-grid">
        <div class="stat-item">
          <div class="stat-number">{{ progress.totalWords }}</div>
          <div class="stat-label">总单词数</div>
        </div>
        <div class="stat-item" style="background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);">
          <div class="stat-number">{{ progress.studiedWords }}</div>
          <div class="stat-label">已学习</div>
        </div>
        <div class="stat-item" style="background: linear-gradient(135deg, #11998e 0%, #38ef7d 100%);">
          <div class="stat-number">{{ progress.knownWords }}</div>
          <div class="stat-label">已掌握</div>
        </div>
        <div class="stat-item" style="background: linear-gradient(135deg, #eb3349 0%, #f45c43 100%);">
          <div class="stat-number">{{ progress.errorWords }}</div>
          <div class="stat-label">待复习错词</div>
        </div>
      </div>

      <div class="chart-container">
        <h3>学习分布</h3>
        <Doughnut :data="chartData" :options="chartOptions" />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { Doughnut } from 'vue-chartjs'
import { Chart as ChartJS, ArcElement, Tooltip, Legend } from 'chart.js'
import { getProgress } from '../api'

ChartJS.register(ArcElement, Tooltip, Legend)

const progress = ref({
  totalWords: 0,
  studiedWords: 0,
  knownWords: 0,
  unknownWords: 0,
  errorWords: 0,
  progressRate: 0
})

const progressRate = computed(() => progress.value.progressRate)

const chartData = computed(() => ({
  labels: ['已掌握', '待复习错词', '未学习'],
  datasets: [{
    data: [
      progress.value.knownWords,
      progress.value.errorWords,
      progress.value.totalWords - progress.value.studiedWords
    ],
    backgroundColor: [
      '#38ef7d',
      '#f45c43',
      '#e0e0e0'
    ],
    borderWidth: 0
  }]
}))

const chartOptions = {
  responsive: true,
  maintainAspectRatio: false,
  plugins: {
    legend: {
      position: 'bottom',
      labels: {
        padding: 20,
        font: {
          size: 14
        }
      }
    }
  }
}

const loadProgress = async () => {
  const res = await getProgress('default')
  progress.value = res.data
}

onMounted(() => {
  loadProgress()
})
</script>

<style scoped>
.overall-progress {
  text-align: center;
  margin-bottom: 30px;
}

.overall-progress h3 {
  color: #333;
  margin-bottom: 20px;
  font-size: 20px;
}

.progress-display {
  display: flex;
  justify-content: center;
}

.progress-circle {
  position: relative;
  width: 200px;
  height: 200px;
}

.progress-circle svg {
  width: 100%;
  height: 100%;
  transform: rotate(-90deg);
}

.progress-text {
  position: absolute;
  top: 50%;
  left: 50%;
  transform: translate(-50%, -50%);
  text-align: center;
}

.progress-number {
  font-size: 36px;
  font-weight: 700;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  -webkit-background-clip: text;
  -webkit-text-fill-color: transparent;
  background-clip: text;
}

.progress-label {
  font-size: 14px;
  color: #666;
  margin-top: 5px;
}

.chart-container {
  margin-top: 40px;
  text-align: center;
}

.chart-container h3 {
  color: #333;
  margin-bottom: 20px;
  font-size: 20px;
}

.chart-container :deep(.chartjs-container) {
  height: 300px !important;
}
</style>
