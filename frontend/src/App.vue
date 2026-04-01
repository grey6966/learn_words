<template>
  <div class="container">
    <h1 style="color: white; text-align: center; margin: 30px 0; font-size: 32px;">📚 背单词</h1>
    <nav class="nav">
      <router-link to="/study" class="nav-link">🎯 学习单词</router-link>
      <router-link to="/error" class="nav-link">📖 错词本</router-link>
      <router-link to="/progress" class="nav-link">📊 学习进度</router-link>
    </nav>
    <router-view />
  </div>
</template>

<script setup>
</script>
