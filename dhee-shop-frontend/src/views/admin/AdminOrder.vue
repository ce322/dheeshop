<template>
  <div class="order-management">
    <!-- 搜索区域 -->
    <el-card class="box-card operation-container" shadow="never">
      <el-form :inline="true" :model="searchForm" class="demo-form-inline">
        <el-form-item label="用户名称">
          <el-input v-model="searchForm.username" placeholder="输入用户名称"></el-input>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="onSearch">
            <el-icon><Search /></el-icon> 查询
          </el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 为了布局和图片一致，这里放一个空白card -->
    <el-card class="box-card blank-card" shadow="never"></el-card>

    <!-- 表格区域 -->
    <el-card class="box-card table-container" shadow="never">
      <el-table :data="tableData" style="width: 100%" border>
        <el-table-column prop="id" label="ID" width="180" align="center">
          <template #default="scope">
            <a href="#" class="id-link">{{ scope.row.id }}</a>
          </template>
        </el-table-column>
        <el-table-column prop="orderTime" label="下单时间" width="250" align="center" />
        <el-table-column prop="userType" label="用户" align="center" />
        <el-table-column prop="status" label="状态" width="180" align="center">
          <template #default="scope">
            <el-tag type="success">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="220" align="center">
          <template #default="scope">
            <el-button type="success" @click="handleShip(scope.row)">发货</el-button>
            <el-button type="warning" :icon="Delete" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <!-- 分页区域 -->
      <div class="pagination-container">
        <span>第1页/共5条记录</span>
        <el-pagination
            background
            layout="prev, pager, next"
            :total="5"
            class="ml-auto"
        />
      </div>
    </el-card>
  </div>
</template>

<script setup>
import { ref } from 'vue';
import { ElMessage, ElMessageBox } from 'element-plus';
import { Search, Delete } from '@element-plus/icons-vue';

// 搜索表单数据
const searchForm = ref({
  username: ''
});

// 表格模拟数据
const tableData = ref([
  { id: 1, orderTime: '2014-6-11 11:11:42', userType: '普通用户', status: '已付款' },
  { id: 2, orderTime: '2014-6-11 11:11:42', userType: '普通用户', status: '已付款' },
  { id: 3, orderTime: '2014-6-11 11:11:42', userType: '银牌用户', status: '已付款' },
  { id: 4, orderTime: '2014-6-11 11:11:42', userType: '银牌用户', status: '已付款' },
  { id: 5, orderTime: '2014-6-11 11:11:42', userType: '银牌用户', status: '已付款' },
]);

const onSearch = () => {
  ElMessage.info(`正在搜索用户: ${searchForm.value.username || '全部'}`);
};

const handleShip = (row) => {
  ElMessage.success(`订单 #${row.id} 已标记为发货`);
};

const handleDelete = (row) => {
  ElMessageBox.confirm(
      `你确定要删除订单 #${row.id} 吗?`,
      '警告',
      {
        confirmButtonText: '确定删除',
        cancelButtonText: '取消',
        type: 'warning',
      }
  ).then(() => {
    ElMessage.success('删除成功');
  }).catch(() => {
    ElMessage.info('已取消删除');
  });
};
</script>

<style scoped>
.order-management {
  padding: 20px;
}
.operation-container.el-card,
.table-container.el-card {
  margin-bottom: 20px;
}
.blank-card {
  height: 60px; /* 根据图片调整一个合适的高度 */
  margin-bottom: 20px;
}
.el-form-item {
  margin-bottom: 0;
}
.pagination-container {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-top: 20px;
}
.ml-auto {
  margin-left: auto;
}
.id-link {
  color: #e6a23c; /* 橙色，与图片中ID颜色一致 */
  text-decoration: underline;
}
.id-link:hover {
  color: #ebb563;
}
</style>