<template>
  <div class="card-container" @click="flipCard">
    <div class="card" :class="{ flipped: isFlipped }">
      <div class="card-front">
        <div class="word">{{ word.word }}</div>
        <div class="phonetic">{{ word.phonetic }}</div>
        <div class="hint">点击卡片查看释义</div>
      </div>
      <div class="card-back">
        <div class="definition">{{ word.definition }}</div>
        <div class="example" v-if="word.example">
          <strong>例句：</strong>{{ word.example }}
        </div>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'

const props = defineProps({
  word: {
    type: Object,
    required: true
  }
})

const isFlipped = ref(false)

const flipCard = () => {
  isFlipped.value = !isFlipped.value
}

defineExpose({
  reset: () => {
    isFlipped.value = false
  }
})
</script>

<style scoped>
.card-container {
  perspective: 1000px;
  cursor: pointer;
  width: 100%;
  height: 350px;
}

.card {
  position: relative;
  width: 100%;
  height: 100%;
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
  border-radius: 20px;
  padding: 40px;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;
  box-shadow: 0 20px 60px rgba(0, 0, 0, 0.15);
}

.card-front {
  background: white;
}

.card-back {
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  transform: rotateY(180deg);
  color: white;
}

.word {
  font-size: 48px;
  font-weight: 700;
  color: #333;
  margin-bottom: 15px;
}

.phonetic {
  font-size: 20px;
  color: #999;
  margin-bottom: 30px;
}

.hint {
  font-size: 14px;
  color: #bbb;
  margin-top: 20px;
}

.definition {
  font-size: 24px;
  font-weight: 500;
  line-height: 1.6;
  text-align: center;
  margin-bottom: 30px;
}

.example {
  font-size: 16px;
  line-height: 1.6;
  opacity: 0.9;
  text-align: center;
}
</style>
