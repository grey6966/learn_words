<template>
  <div class="wrong-words">
    <div class="header">
      <h2>📖 错词本</h2>
      <div class="count">共 {{ wrongWords.length }} 个单词</div>
    </div>

    <div v-if="wrongWords.length > 0" class="word-list">
      <div v-for="word in wrongWords" :key="word.id" class="word-item">
        <div class="word-info">
          <div class="word">{{ word.word }}</div>
          <div class="phonetic">{{ word.phonetic }}</div>
          <div class="definition">{{ word.definition }}</div>
        </div>
        <button class="btn-remove" @click="removeWord(word.id)">
          ✓ 已掌握
        </button>
      </div>
    </div>

    <div v-else class="empty-state">
      <div class="empty-icon">🌟</div>
      <h3>太棒了！</h3>
      <p>暂无非掌握单词，继续加油！</p>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { getWrongWords, removeWrongWord, recordLearning } from '../api'

const wrongWords = ref([])

const loadWrongWords = async () => {
  try {
    const res = await getWrongWords()
    wrongWords.value = res.data
  } catch (err) {
    console.error('加载错词本失败', err)
  }
}

const removeWord = async (wordId) => {
  try {
    await recordLearning(wordId, true)
    await removeWrongWord(wordId)
    await loadWrongWords()
  } catch (err) {
    console.error('移除单词失败', err)
  }
}

onMounted(() => {
  loadWrongWords()
})
</script>

<style scoped>
.header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 30px;
}

.header h2 {
  color: white;
  font-size: 28px;
}

.count {
  background: rgba(255, 255, 255, 0.2);
  padding: 8px 20px;
  border-radius: 20px;
  color: white;
  font-weight: 500;
}

.word-list {
  display: flex;
  flex-direction: column;
  gap: 15px;
}

.word-item {
  background: white;
  border-radius: 15px;
  padding: 25px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  box-shadow: 0 4px 20px rgba(0, 0, 0, 0.1);
  transition: all 0.3s;
}

.word-item:hover {
  transform: translateY(-2px);
  box-shadow: 0 8px 30px rgba(0, 0, 0, 0.15);
}

.word-info {
  flex: 1;
}

.word {
  font-size: 24px;
  font-weight: 700;
  color: #333;
  margin-bottom: 5px;
}

.phonetic {
  font-size: 14px;
  color: #999;
  margin-bottom: 10px;
}

.definition {
  font-size: 16px;
  color: #666;
  line-height: 1.6;
}

.btn-remove {
  background: linear-gradient(135deg, #10b981 0%, #059669 100%);
  color: white;
  border: none;
  padding: 12px 24px;
  border-radius: 25px;
  font-size: 14px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-remove:hover {
  transform: scale(1.05);
  box-shadow: 0 4px 15px rgba(16, 185, 129, 0.4);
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
}
</style>
