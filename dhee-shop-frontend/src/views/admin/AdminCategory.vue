<template>  
    <div class="category-management">  
      <!-- 搜索和操作区域 -->  
      <el-card class="box-card operation-container" shadow="never">  
        <el-row type="flex" justify="space-between" align="middle">  
          <el-col :span="20">  
            <el-form :inline="true" :model="searchForm" class="demo-form-inline">  
              <el-form-item label="类别名称">  
                <el-input v-model="searchForm.name" placeholder="输入类别名称"></el-input>  
              </el-form-item>  
              <el-form-item>  
                <el-button type="primary" @click="onSearch">  
                  <el-icon><Search /></el-icon> 查询  
                </el-button>  
              </el-form-item>  
            </el-form>  
          </el-col>  
          <el-col :span="4" style="text-align: right;">  
            <el-button type="warning" @click="addCategory">  
              <el-icon><Plus /></el-icon> 添加类别  
            </el-button>  
          </el-col>  
        </el-row>  
      </el-card>  
  
      <!-- 表格区域 -->  
      <el-card class="box-card table-container" shadow="never">  
        <el-table :data="tableData" style="width: 100%" border>  
          <el-table-column prop="id" label="ID" width="180" align="center" />  
          <el-table-column prop="name" label="类别名称" align="center">  
             <template #default="scope">  
              <el-link type="primary">{{ scope.row.name }}</el-link>  
            </template>  
          </el-table-column>  
          <el-table-column label="操作" width="180" align="center">  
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
  import { Search, Plus, Delete } from '@element-plus/icons-vue';  
  
  // 搜索表单数据  
  const searchForm = ref({  
    name: ''  
  });  
  
  // 表格模拟数据  
  const tableData = ref([  
    { id: 1, name: '张三' },  
    { id: 2, name: '张小泉' },  
    { id: 3, name: '张小泉' },  
    { id: 4, name: '张小泉' },  
    { id: 5, name: '张小泉' },  
  ]);  
  
  const onSearch = () => {  
    ElMessage.info(`正在搜索: ${searchForm.value.name || '全部'}`);  
    // 在这里执行搜索逻辑  
  };  
  
  const addCategory = () => {  
    ElMessageBox.prompt('请输入新的类别名称', '添加类别', {  
      confirmButtonText: '确定',  
      cancelButtonText: '取消',  
      inputPattern: /.+/,  
      inputErrorMessage: '类别名称不能为空',  
    })  
      .then(({ value }) => {  
        ElMessage({  
          type: 'success',  
          message: `你添加了新的类别: ${value}`,  
        });  
        // 在这里执行添加逻辑  
      })  
      .catch(() => {  
        ElMessage({  
          type: 'info',  
          message: '已取消添加',  
        });  
      });  
  };  
  
  const handleDelete = (row) => {  
    ElMessageBox.confirm(  
      `你确定要删除类别 "${row.name}" 吗?`,  
      '警告',  
      {  
        confirmButtonText: '确定删除',  
        cancelButtonText: '取消',  
        type: 'warning',  
      }  
    )  
      .then(() => {  
        ElMessage({  
          type: 'success',  
          message: '删除成功',  
        });  
         // 在这里执行删除逻辑  
      })  
      .catch(() => {  
        ElMessage({  
          type: 'info',  
          message: '已取消删除',  
        });  
      });  
  };  
  </script>  
  
  <style scoped>  
  .category-management {  
    padding: 20px;  
  }  
  .operation-container.el-card {  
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
  </style>  