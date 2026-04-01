<template>
  <div class="study">
    <div v-if="words.length === 0" class="loading">
      <p>加载中...</p>
    </div>

    <div v-else-if="currentIndex >= words.length" class="completed">
      <h2>🎉 恭喜完成本次学习！</h2>
      <p>你已经学习了 {{ words.length }} 个单词</p>
      <div class="actions">
        <button @click="restart" class="btn btn-primary">重新开始 🔄</button>
        <router-link to="/" class="btn btn-secondary">返回首页 🏠</router-link>
      </div>
    </div>

    <div v-else class="study-container">
      <div class="progress-indicator">
        <span>{{ currentIndex + 1 }} / {{ words.length }}</span>
      </div>

      <div class="card-container" @click="flipCard">
        <div class="card" :class="{ flipped: isFlipped }">
          <div class="card-front">
            <div class="word-text">{{ currentWord.word }}</div>
            <div class="phonetic" v-if="currentWord.phonetic">{{ currentWord.phonetic }}</div>
            <div class="hint">点击卡片查看释义</div>
          </div>
          <div class="card-back">
            <div class="word-text">{{ currentWord.word }}</div>
            <div class="meaning">{{ currentWord.meaning }}</div>
            <div class="example" v-if="currentWord.exampleSentence">
              💬 {{ currentWord.exampleSentence }}
            </div>
          </div>
        </div>
      </div>

      <div class="status-badge" v-if="currentProgress">
        <span :class="['status', currentProgress.status.toLowerCase()]">
          {{ getStatusText(currentProgress.status) }}
        </span>
      </div>

      <div class="buttons">
        <button @click="markAsDontKnow" class="btn btn-danger">
          不认识 ❌
        </button>
        <button @click="markAsKnow" class="btn btn-success">
          认识 ✅
        </button>
      </div>
    </div>
  </div>
</template>

<script>
import { wordApi } from '../api'

export default {
  name: 'Study',
  data() {
    return {
      words: [],
      currentIndex: 0,
      isFlipped: false,
      currentProgress: null
    }
  },
  computed: {
    currentWord() {
      return this.words[this.currentIndex]?.word || {}
    }
  },
  mounted() {
    this.loadWords()
  },
  methods: {
    async loadWords() {
      try {
        const response = await wordApi.getAllWordsWithProgress()
        this.words = this.shuffleArray(response.data)
        if (this.words.length > 0) {
          this.currentProgress = this.words[0].progress
        }
      } catch (error) {
        console.error('加载单词失败', error)
      }
    },
    shuffleArray(array) {
      const newArray = [...array]
      for (let i = newArray.length - 1; i > 0; i--) {
        const j = Math.floor(Math.random() * (i + 1))
        ;[newArray[i], newArray[j]] = [newArray[j], newArray[i]]
      }
      return newArray
    },
    flipCard() {
      this.isFlipped = !this.isFlipped
    },
    async markAsKnow() {
      try {
        const wordId = this.currentWord.id
        const response = await wordApi.markAsKnow(wordId)
        this.words[this.currentIndex].progress = response.data
        this.nextWord()
      } catch (error) {
        console.error('标记失败', error)
      }
    },
    async markAsDontKnow() {
      try {
        const wordId = this.currentWord.id
        const response = await wordApi.markAsDontKnow(wordId)
        this.words[this.currentIndex].progress = response.data
        this.nextWord()
      } catch (error) {
        console.error('标记失败', error)
      }
    },
    nextWord() {
      this.isFlipped = false
      this.currentIndex++
      if (this.currentIndex < this.words.length) {
        this.currentProgress = this.words[this.currentIndex].progress
      }
    },
    restart() {
      this.currentIndex = 0
      this.isFlipped = false
      this.words = this.shuffleArray(this.words)
      this.currentProgress = this.words[0]?.progress
    },
    getStatusText(status) {
      const statusMap = {
        'UNKNOWN': '不认识',
        'KNOW': '认识',
        'MASTERED': '已掌握'
      }
      return statusMap[status] || status
    }
  }
}
</script>

<style scoped>
.study {
  max-width: 600px;
  margin: 0 auto;
}

.loading,
.completed {
  background: white;
  padding: 3rem;
  border-radius: 20px;
  text-align: center;
  box-shadow: 0 10px 30px rgba(0, 0, 0, 0.1);
}

.completed h2 {
  color: #667eea;
  margin-bottom: 1rem;
  font-size: 2rem;
}

.completed p {
  color: #666;
  font-size: 1.2rem;
  margin-bottom: 2rem;
}

.progress-indicator {
  text-align: center;
  margin-bottom: 1.5rem;
  color: white;
  font-size: 1.2rem;
  font-weight: 600;
}

.card-container {
  perspective: 1000px;
  margin-bottom: 2rem;
  cursor: pointer;
}

.card {
  position: relative;
  width: 100%;
  height: 400px;
  transition: transform 0.6s;
  transform-style: preserve-3d;
}

.card.flipped {
  transform: rotateY(180deg);
}

.card-front,
.card-back {
  position: absolute;
  width: 100%;
  height: 100%;
  backface-visibility: hidden;
  background: white;
  border-radius: 20px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  padding: 2rem;
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.15);
}

.card-back {
  transform: rotateY(180deg);
}

.word-text {
  font-size: 3.5rem;
  font-weight: bold;
  color: #333;
  margin-bottom: 1rem;
}

.phonetic {
  font-size: 1.3rem;
  color: #666;
  margin-bottom: 1rem;
}

.meaning {
  font-size: 1.5rem;
  color: #667eea;
  text-align: center;
  line-height: 1.6;
}

.example {
  margin-top: 1.5rem;
  font-size: 1.1rem;
  color: #888;
  font-style: italic;
  text-align: center;
}

.hint {
  margin-top: 2rem;
  color: #aaa;
  font-size: 0.9rem;
}

.status-badge {
  text-align: center;
  margin-bottom: 1.5rem;
}

.status {
  padding: 0.5rem 1.5rem;
  border-radius: 20px;
  font-weight: 600;
  font-size: 0.9rem;
}

.status.unknown {
  background: #fee2e2;
  color: #dc2626;
}

.status.know {
  background: #fef3c7;
  color: #d97706;
}

.status.mastered {
  background: #d1fae5;
  color: #059669;
}

.buttons {
  display: flex;
  gap: 1.5rem;
  justify-content: center;
}

.btn {
  padding: 1rem 2.5rem;
  border-radius: 30px;
  font-size: 1.1rem;
  font-weight: 600;
  border: none;
  cursor: pointer;
  transition: all 0.3s;
}

.btn:hover {
  transform: scale(1.05);
}

.btn-primary {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  color: white;
}

.btn-secondary {
  background: white;
  color: #667eea;
  border: 2px solid #667eea;
  text-decoration: none;
}

.btn-success {
  background: linear-gradient(135deg, #10b981 0%, #059669 100%);
  color: white;
}

.btn-danger {
  background: linear-gradient(135deg, #ef4444 0%, #dc2626 100%);
  color: white;
}

.actions {
  display: flex;
  gap: 1rem;
  justify-content: center;
  flex-wrap: wrap;
}
</style>
