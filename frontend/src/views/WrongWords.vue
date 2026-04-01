<template>
  <div class="wrong-words">
    <div class="header">
      <h2>📝 错词本</h2>
      <p v-if="wrongWords.length > 0">共 {{ wrongWords.length }} 个单词需要复习</p>
    </div>

    <div v-if="wrongWords.length === 0" class="empty-state">
      <div class="empty-icon">🎉</div>
      <h3>太棒了！没有错题</h3>
      <p>继续保持，你做得很好！</p>
      <router-link to="/study" class="btn btn-primary">去学习新单词</router-link>
    </div>

    <div v-else class="words-list">
      <div v-for="item in wrongWords" :key="item.id" class="word-item">
        <div class="word-info">
          <div class="word">{{ item.word?.word }}</div>
          <div class="phonetic" v-if="item.word?.phonetic">{{ item.word?.phonetic }}</div>
          <div class="meaning">{{ item.word?.meaning }}</div>
        </div>
        <div class="word-stats">
          <div class="stat">
            <span class="stat-icon">❌</span>
            <span class="stat-value">{{ item.wrongCount }} 次错误</span>
          </div>
          <div class="stat">
            <span class="stat-icon">🔄</span>
            <span class="stat-value">{{ item.reviewCount }} 次复习</span>
          </div>
        </div>
        <div class="word-actions">
          <button @click="markAsKnow(item.word?.id)" class="btn-small btn-success">
            已记住 ✅
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script>
import { wordApi } from '../api'

export default {
  name: 'WrongWords',
  data() {
    return {
      wrongWords: []
    }
  },
  mounted() {
    this.loadWrongWords()
  },
  methods: {
    async loadWrongWords() {
      try {
        const response = await wordApi.getWrongWords()
        this.wrongWords = response.data
      } catch (error) {
        console.error('加载错词失败', error)
      }
    },
    async markAsKnow(wordId) {
      try {
        await wordApi.markAsKnow(wordId)
        await this.loadWrongWords()
      } catch (error) {
        console.error('标记失败', error)
      }
    }
  }
}
</script>

<style scoped>
.wrong-words {
  max-width: 800px;
  margin: 0 auto;
}

.header {
  text-align: center;
  margin-bottom: 2rem;
  color: white;
}

.header h2 {
  font-size: 2.5rem;
  margin-bottom: 0.5rem;
}

.header p {
  font-size: 1.1rem;
  opacity: 0.9;
}

.empty-state {
  background: white;
  padding: 3rem;
  border-radius: 20px;
  text-align: center;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

.empty-icon {
  font-size: 5rem;
  margin-bottom: 1rem;
}

.empty-state h3 {
  color: #333;
  font-size: 1.5rem;
  margin-bottom: 0.5rem;
}

.empty-state p {
  color: #666;
  margin-bottom: 2rem;
}

.words-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
}

.word-item {
  background: white;
  padding: 1.5rem;
  border-radius: 16px;
  display: flex;
  align-items: center;
  gap: 1.5rem;
  box-shadow: 0 5px 15px rgba(0, 0, 0, 0.08);
  transition: transform 0.3s;
}

.word-item:hover {
  transform: translateX(5px);
}

.word-info {
  flex: 1;
}

.word {
  font-size: 1.5rem;
  font-weight: bold;
  color: #333;
  margin-bottom: 0.25rem;
}

.phonetic {
  color: #666;
  font-size: 0.95rem;
  margin-bottom: 0.25rem;
}

.meaning {
  color: #667eea;
  font-size: 1.05rem;
}

.word-stats {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
  min-width: 120px;
}

.stat {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.9rem;
  color: #666;
}

.stat-icon {
  font-size: 1rem;
}

.word-actions {
  display: flex;
  gap: 0.5rem;
}

.btn-small {
  padding: 0.5rem 1rem;
  border-radius: 8px;
  font-size: 0.9rem;
  font-weight: 600;
  border: none;
  cursor: pointer;
  transition: all 0.3s;
}

.btn-small:hover {
  transform: scale(1.05);
}

.btn-success {
  background: linear-gradient(135deg, #10b981 0%, #059669 100%);
  color: white;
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
</style>
