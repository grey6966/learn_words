<template>
  <div class="error-book-page">
    <div class="card">
      <div class="card-title">📖 错词本复习</div>
      
      <div v-if="errorWords.length > 0" class="study-container">
        <div class="progress-info">
          <span>待复习：{{ currentIndex + 1 }} / {{ errorWords.length }}</span>
          <div class="progress-bar">
            <div class="progress-fill" :style="{ width: ((currentIndex + 1) / errorWords.length * 100) + '%' }"></div>
          </div>
        </div>

        <div class="word-card-container" @click="flipCard">
          <div class="word-card" :class="{ flipped: isFlipped }">
            <div class="card-face card-front">
              <div class="word-text">{{ currentWord.word }}</div>
              <div class="phonetic">{{ currentWord.phonetic }}</div>
              <div class="hint-text">点击卡片查看释义</div>
            </div>
            <div class="card-face card-back">
              <div class="word-text">{{ currentWord.word }}</div>
              <div class="meaning-text">{{ currentWord.meaning }}</div>
              <div class="example-text" v-if="currentWord.exampleSentence">
                {{ currentWord.exampleSentence }}
              </div>
            </div>
          </div>
        </div>

        <div class="action-buttons">
          <button class="btn btn-danger" @click.stop="nextWord">
            ⏭️ 继续复习
          </button>
          <button class="btn btn-success" @click.stop="markAsKnown">
            ✅ 已掌握，移出错词本
          </button>
        </div>
      </div>

      <div v-else class="empty-state">
        <div class="empty-icon">🎉</div>
        <p>太棒了！你没有需要复习的错词</p>
        <button class="btn btn-primary" @click="loadErrorWords" style="margin-top: 20px;">
          刷新
        </button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { getErrorWords, submitStudyResult } from '../api'

const errorWords = ref([])
const currentIndex = ref(0)
const isFlipped = ref(false)

const currentWord = computed(() => errorWords.value[currentIndex.value] || {})

const loadErrorWords = async () => {
  const res = await getErrorWords('default', 50)
  errorWords.value = res.data
  currentIndex.value = 0
  isFlipped.value = false
}

const flipCard = () => {
  isFlipped.value = !isFlipped.value
}

const nextWord = () => {
  if (currentIndex.value < errorWords.value.length - 1) {
    currentIndex.value++
  } else {
    alert('🎉 已完成本次错词复习！')
    loadErrorWords()
  }
  isFlipped.value = false
}

const markAsKnown = async () => {
  await submitStudyResult({
    wordId: currentWord.value.id,
    userId: 'default',
    known: true
  })
  
  errorWords.value.splice(currentIndex.value, 1)
  
  if (errorWords.value.length === 0) {
    alert('🎉 太棒了！所有错词都已掌握！')
  } else if (currentIndex.value >= errorWords.value.length) {
    currentIndex.value = errorWords.value.length - 1
  }
  isFlipped.value = false
}

onMounted(() => {
  loadErrorWords()
})
</script>

<style scoped>
.study-container {
  display: flex;
  flex-direction: column;
  align-items: center;
}

.progress-info {
  width: 100%;
  margin-bottom: 30px;
  color: #666;
  font-weight: 600;
}

.word-card-container {
  width: 100%;
  max-width: 500px;
  height: 320px;
  perspective: 1000px;
  cursor: pointer;
  margin-bottom: 30px;
}

.word-card {
  width: 100%;
  height: 100%;
  position: relative;
  transform-style: preserve-3d;
  transition: transform 0.6s ease;
}

.word-card.flipped {
  transform: rotateY(180deg);
}

.card-face {
  position: absolute;
  width: 100%;
  height: 100%;
  backface-visibility: hidden;
  border-radius: 20px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 40px;
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.15);
}

.card-front {
  background: linear-gradient(135deg, #eb3349 0%, #f45c43 100%);
  color: white;
}

.card-back {
  background: linear-gradient(135deg, #f093fb 0%, #f5576c 100%);
  color: white;
  transform: rotateY(180deg);
}

.word-text {
  font-size: 48px;
  font-weight: 700;
  margin-bottom: 15px;
  text-transform: capitalize;
}

.phonetic {
  font-size: 20px;
  opacity: 0.9;
  margin-bottom: 20px;
}

.meaning-text {
  font-size: 24px;
  text-align: center;
  line-height: 1.6;
  margin-bottom: 20px;
}

.example-text {
  font-size: 16px;
  opacity: 0.9;
  text-align: center;
  line-height: 1.5;
  font-style: italic;
}

.hint-text {
  font-size: 14px;
  opacity: 0.8;
  margin-top: 20px;
}

.action-buttons {
  display: flex;
  gap: 20px;
  width: 100%;
  max-width: 500px;
}

.action-buttons .btn {
  flex: 1;
  padding: 18px;
  font-size: 16px;
}

.empty-state {
  text-align: center;
  padding: 60px 20px;
  color: #666;
}

.empty-icon {
  font-size: 64px;
  margin-bottom: 20px;
}

.empty-state p {
  font-size: 18px;
}
</style>
