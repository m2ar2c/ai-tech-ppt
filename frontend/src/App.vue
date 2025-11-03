<template>
  <div id="app">
    <el-container class="layout">
      <el-header class="layout__header">
        <div class="layout__title">欠税总览分析系统</div>
      </el-header>
      <el-main>
        <router-view />
      </el-main>
    </el-container>
  </div>
</template>

<script>
export default {
  name: 'App'
};
</script>

<style scoped>
.layout {
  min-height: 100vh;
  background-color: #f5f7fa;
}

.layout__header {
  background-color: #409EFF;
  color: #fff;
  font-size: 20px;
  display: flex;
  align-items: center;
  justify-content: center;
  height: 64px;
}

.layout__title {
  font-weight: 600;
  letter-spacing: 2px;
}
</style>
