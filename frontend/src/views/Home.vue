<template>
  <div class="home">
    <div class="header">
      <h2>今日单词学习</h2>
      <div class="progress">
        进度：{{ currentIndex + 1 }} / {{ words.length }}
      </div>
    </div>

    <div v-if="words.length > 0" class="learning-area">
      <WordCard ref="wordCardRef" :word="words[currentIndex]" />

      <div class="action-buttons">
        <button class="btn btn-danger" @click="handleAnswer(false)">
          ❌ 不认识
        </button>
        <button class="btn btn-success" @click="handleAnswer(true)">
          ✅ 认识
        </button>
      </div>
    </div>

    <div v-else class="empty-state">
      <div class="empty-icon">🎉</div>
      <h3>今日学习完成！</h3>
      <p>太棒了，继续保持！</p>
      <button class="btn btn-primary" @click="loadWords">
        再学一组
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getRandomWords, recordLearning } from '../api'
import WordCard from '../components/WordCard.vue'

const words = ref([])
const currentIndex = ref(0)
const wordCardRef = ref(null)

const loadWords = async () => {
  try {
    const res = await getRandomWords(10)
    words.value = res.data
    currentIndex.value = 0
  } catch (err) {
    console.error('加载单词失败', err)
  }
}

const handleAnswer = async (isKnown) => {
  try {
    await recordLearning(words.value[currentIndex.value].id, isKnown)
    
    if (currentIndex.value < words.value - 1) {
      currentIndex.value++
    } else {
      words.value = []
    }
    
    if (wordCardRef.value) {
      wordCardRef.value.reset()
    }
  } catch (err) {
    console.error('记录学习失败', err)
  }
}

onMounted(() => {
  loadWords()
})
</script>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 40px;
}

.header h2 {
  color: white;
  font-size: 28px;
}

.progress {
  background: rgba(255, 255, 255, 0.2);
  padding: 8px 20px;
  border-radius: 20px;
  color: white;
  font-weight: 500;
}

.learning-area {
  display: flex;
  flex-direction: column;
  gap: 30px;
}

.action-buttons {
  display: flex;
  gap: 20px;
  justify-content: center;
}

.btn {
  padding: 16px 40px;
  border: none;
  border-radius: 50px;
  font-size: 18px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s;
}

.btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.2);
}

.btn-success {
  background: #10b981;
  color: white;
}

.btn-danger {
  background: #ef4444;
  color: white;
}

.btn-primary {
  background: white;
  color: #667eea;
}

.empty-state {
  background: white;
  border-radius: 20px;
  padding: 60px 40px;
  text-align: center;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.15);
}

.empty-icon {
  font-size: 80px;
  margin-bottom: 20px;
}

.empty-state h3 {
  font-size: 28px;
  color: #333;
  margin-bottom: 10px;
}

.empty-state p {
  color: #999;
  margin-bottom: 30px;
}
</style>
