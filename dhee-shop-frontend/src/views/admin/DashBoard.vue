<template>
  <div class="dashboard-page">
    <div class="breadcrumb">
      <el-breadcrumb separator=">">
        <el-breadcrumb-item :to="{ path: '/' }">首页</el-breadcrumb-item>
      </el-breadcrumb>
    </div>

    <el-alert
        title="欢迎使用后台管理系统(v1.2), 你本次登陆时间为2016年7月12日13时34分, 登陆IP:192.168.1.110"
        type="success"
        :closable="false"
        show-icon
        class="welcome-alert"
    />

    <el-row :gutter="20" class="stat-cards">
      <el-col :span="6">
        <el-card shadow="never" class="stat-card" style="--card-bg: #20c997;">
          <div class="card-content">
            <div class="icon-wrapper">
              <el-icon><User /></el-icon>
            </div>
            <div class="text-wrapper">
              <div class="stat-number">34522</div>
              <div class="stat-label">商城用户</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="never" class="stat-card" style="--card-bg: #fd7e14;">
          <div class="card-content">
            <div class="icon-wrapper">
              <el-icon><PriceTag /></el-icon>
            </div>
            <div class="text-wrapper">
              <div class="stat-number">140</div>
              <div class="stat-label">商品种类</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="never" class="stat-card" style="--card-bg: #ffc107;">
          <div class="card-content">
            <div class="icon-wrapper">
              <el-icon><ShoppingCart /></el-icon>
            </div>
            <div class="text-wrapper">
              <div class="stat-number">345</div>
              <div class="stat-label">商城订单</div>
            </div>
          </div>
        </el-card>
      </el-col>
      <el-col :span="6">
        <el-card shadow="never" class="stat-card" style="--card-bg: #17a2b8;">
          <div class="card-content">
            <div class="icon-wrapper">
              <el-icon><TrendCharts /></el-icon>
            </div>
            <div class="text-wrapper">
              <div class="stat-number">¥ 34,500</div>
              <div class="stat-label">交易记录</div>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <el-card class="box-card">
      <template #header>
        <div class="clearfix">
          <span>最新消息</span>
        </div>
      </template>
      <div v-for="o in 5" :key="o" class="text item">
        <el-icon><Warning /></el-icon>
        {{ '后台系统找那个是开通了。 ' }}
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { User, PriceTag, ShoppingCart, TrendCharts, Warning } from '@element-plus/icons-vue';
</script>

<style scoped>
/* 这里只保留 Dashboard 页面自己需要的样式 */
.breadcrumb {
  margin-bottom: 20px;
  background-color: #fff;
  padding: 10px 20px;
  border-radius: 4px;
}
.welcome-alert {
  margin-bottom: 20px;
}
.stat-cards {
  margin-bottom: 20px;
}
.stat-card .el-card__body {
  padding: 0;
}
.card-content {
  display: flex;
  align-items: center;
  color: white;
}
.icon-wrapper {
  padding: 20px;
  font-size: 40px;
  background-color: var(--card-bg);
  display: flex;
  align-items: center;
  justify-content: center;
  border-radius: 4px 0 0 4px;
}
.text-wrapper {
  padding: 10px 20px;
  background-color: white;
  color: #333;
  flex-grow: 1;
  text-align: center;
}
.stat-number {
  font-size: 28px;
  font-weight: bold;
}
.stat-label {
  font-size: 14px;
  color: #6c757d;
}
.box-card {
  width: 100%;
}
.text {
  font-size: 14px;
}
.item {
  margin-bottom: 18px;
}
.item:last-child {
  margin-bottom: 0;
}
</style>