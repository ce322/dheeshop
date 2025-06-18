<template>  
    <div class="product-management">  
      <!-- 搜索和操作区域 -->  
      <el-card class="box-card operation-container" shadow="never">  
        <el-row type="flex" justify="space-between" align="middle">  
          <el-col :span="20">  
            <el-form :inline="true" :model="searchForm" class="demo-form-inline">  
              <el-form-item label="商品名称">  
                <el-input v-model="searchForm.name" placeholder="输入商品名称"></el-input>  
              </el-form-item>  
              <el-form-item>  
                <el-button type="primary" @click="onSearch">  
                  <el-icon><Search /></el-icon> 查询  
                </el-button>  
              </el-form-item>  
            </el-form>  
          </el-col>  
          <el-col :span="4" style="text-align: right;">  
            <el-button type="warning" @click="addProduct">  
              <el-icon><Plus /></el-icon> 添加商品  
            </el-button>  
          </el-col>  
        </el-row>  
      </el-card>  
  
      <!-- 表格区域 -->  
      <el-card class="box-card table-container" shadow="never">  
        <el-table :data="tableData" style="width: 100%" border>  
          <el-table-column prop="id" label="ID" width="80" align="center" />  
          <el-table-column label="商品名称" width="180" align="center">  
             <template #default="scope">  
              <el-link type="primary">{{ scope.row.name }}</el-link>  
            </template>  
          </el-table-column>  
          <el-table-column prop="category" label="商品类别" width="120" align="center" />  
          <el-table-column prop="model" label="商品型号" width="150" align="center" />  
          <el-table-column prop="color" label="商品颜色" width="150" align="center" />  
          <el-table-column prop="price" label="商品价格" width="150" align="center" />  
          <el-table-column prop="quantity" label="商品数量" width="150" align="center" />  
          <el-table-column label="图片" align="center">  
             <template #default="scope">  
                <el-image   
                  style="width: 60px; height: 60px"  
                  :src="scope.row.imageUrl"   
                  :preview-src-list="[scope.row.imageUrl]"  
                  fit="cover"   
                />  
            </template>  
          </el-table-column>  
          <el-table-column label="操作" width="180" fixed="right" align="center">  
            <template #default="scope">  
              <el-button type="primary" :icon="Edit" @click="handleEdit(scope.row)" circle />  
              <el-button type="danger" :icon="Delete" @click="handleDelete(scope.row)" circle />  
            </template>  
          </el-table-column>  
        </el-table>  
        
        <!-- 分页区域 -->  
        <div class="pagination-container">  
          <span>第1页/共5条记录</span>  
          <el-pagination  
            background  
            layout="prev, pager, next"  
            :total="50"  
            class="ml-auto"  
          />  
        </div>  
      </el-card>  
    </div>  
  </template>  
  
  <script setup>  
  import { ref } from 'vue';  
  import { ElMessage, ElMessageBox } from 'element-plus';  
  import { Search, Plus, Edit, Delete } from '@element-plus/icons-vue';  
  
  // 搜索表单数据  
  const searchForm = ref({  
    name: ''  
  });  
  
  // 表格模拟数据  
  const tableData = ref([  
    // 注意：为了演示，这里的模拟数据列名和图片中的列名有所不同，但结构是正确的  
    { id: 1, name: '张三', category: '男', model: '13000000000', color: 'admin@mail.com', price: '北京市 海淀区', quantity: '2014-6-11 11:11:42', imageUrl: '/api/placeholder/100/100' },  
    { id: 2, name: '张小泉', category: '男', model: '13000000000', color: 'admin@mail.com', price: '北京市 海淀区', quantity: '2014-6-11 11:11:42', imageUrl: '/api/placeholder/100/100' },  
    { id: 3, name: '张小泉', category: '男', model: '13000000000', color: 'admin@mail.com', price: '北京市 海淀区', quantity: '2014-6-11 11:11:42', imageUrl: '/api/placeholder/100/100' },  
    { id: 4, name: '张小泉', category: '男', model: '13000000000', color: 'admin@mail.com', price: '北京市 海淀区', quantity: '2014-6-11 11:11:42', imageUrl: '/api/placeholder/100/100' },  
    { id: 5, name: '张小泉', category: '男', model: '13000000000', color: 'admin@mail.com', price: '北京市 海淀区', quantity: '2014-6-11 11:11:42', imageUrl: '/api/placeholder/100/100' },  
  ]);  
  
  const onSearch = () => {  
    ElMessage.info(`正在搜索商品: ${searchForm.value.name || '全部'}`);  
  };  
  
  const addProduct = () => {  
    ElMessage.success('跳转到添加商品页面');  
    // 实际项目中会跳转到新的页面或弹出对话框  
  };  
  
  const handleEdit = (row) => {  
     ElMessage.info(`正在编辑商品 #${row.id}`);  
     // 实际项目中会跳转到编辑页面或弹出对话框  
  };  
  
  const handleDelete = (row) => {  
    ElMessageBox.confirm(`你确定要删除商品 "${row.name}" 吗?`, '警告', {  
      confirmButtonText: '确定删除',  
      cancelButtonText: '取消',  
      type: 'warning',  
    }).then(() => {  
      ElMessage.success('删除成功');  
    }).catch(() => {  
      ElMessage.info('已取消删除');  
    });  
  };  
  </script>  
  
  <style scoped>  
  .product-management {  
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