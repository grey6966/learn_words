<template>
  <div id="app">
    <nav class="navbar">
      <div class="container">
        <h1 class="logo">📚 背单词</h1>
        <div class="nav-links">
          <router-link to="/" class="nav-link">学习</router-link>
          <router-link to="/wrong" class="nav-link">错词本</router-link>
          <router-link to="/stats" class="nav-link">统计</router-link>
        </div>
      </div>
    </nav>
    <main class="main">
      <router-view />
    </main>
  </div>
</template>

<script setup>
</script>

<style>
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

body {
  font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, sans-serif;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
  min-height: 100vh;
}

#app {
  min-height: 100vh;
}

.navbar {
  background: rgba(255, 255, 255, 0.95);
  box-shadow: 0 2px 20px rgba(0, 0, 0, 0.1);
  position: sticky;
  top: 0;
  z-index: 100;
}

.container {
  max-width: 800px;
  margin: 0 auto;
  padding: 0 20px;
  display: flex;
  justify-content: space-between;
  align-items: center;
  height: 60px;
}

.logo {
  font-size: 20px;
  color: #667eea;
}

.nav-links {
  display: flex;
  gap: 30px;
}

.nav-link {
  text-decoration: none;
  color: #666;
  font-weight: 500;
  transition: color 0.3s;
}

.nav-link.router-link-active {
  color: #667eea;
}

.nav-link:hover {
  color: #667eea;
}

.main {
  padding: 40px 20px;
  max-width: 800px;
  margin: 0 auto;
}
</style>
