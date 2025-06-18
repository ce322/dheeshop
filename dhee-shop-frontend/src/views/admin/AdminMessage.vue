<template>  
    <div class="message-management">  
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
  
      <!-- 空白卡片，用于布局 -->  
      <el-card class="box-card blank-card" shadow="never"></el-card>  
  
      <!-- 表格区域 -->  
      <el-card class="box-card table-container" shadow="never">  
        <el-table :data="tableData" style="width: 100%" border>  
          <el-table-column prop="id" label="ID" width="120" align="center" />  
          <el-table-column label="留言标题" width="200" align="center">  
             <template #default="scope">  
              <el-link type="primary">{{ scope.row.title }}</el-link>  
            </template>  
          </el-table-column>  
          <el-table-column prop="content" label="留言内容" align="center" />  
          <el-table-column prop="timestamp" label="留言时间" width="220" align="center" />  
          <el-table-column prop="username" label="用户名" width="180" align="center" />  
          <el-table-column label="操作" width="150" align="center">  
            <template #default="scope">  
              <el-button type="warning" :icon="Delete" @click="handleDelete(scope.row)">  
                删除  
              </el-button>  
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
    { id: 1, title: '张三', content: '北京市 海淀区', timestamp: '2014-6-11 11:11:42', username: '普通用户' },  
    { id: 1, title: '张三', content: '北京市 海淀区', timestamp: '2014-6-11 11:11:42', username: '普通用户' },  
    { id: 1, title: '张三', content: '北京市 海淀区', timestamp: '2014-6-11 11:11:42', username: '普通用户' },  
    { id: 1, title: '张三', content: '北京市 海淀区', timestamp: '2014-6-11 11:11:42', username: '普通用户' },  
    { id: 1, title: '张三', content: '北京市 海淀区', timestamp: '2014-6-11 11:11:42', username: '普通用户' },  
  ]);  
  
  const onSearch = () => {  
    ElMessage.info(`正在搜索用户: ${searchForm.value.username || '全部'}`);  
  };  
  
  const handleDelete = (row) => {  
    ElMessageBox.confirm(  
      `你确定要删除标题为 "${row.title}" 的留言吗?`,  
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
  .message-management {  
    padding: 20px;  
  }  
  .operation-container.el-card,  
  .table-container.el-card {  
    margin-bottom: 20px;  
  }  
  .blank-card {  
    height: 60px; /* 根据图片调整一个合适的高度 */  
    margin-bottom: 20px;  
    border: 1px solid #e6e6e6; /* 确保有边框 */  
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
  </style>  