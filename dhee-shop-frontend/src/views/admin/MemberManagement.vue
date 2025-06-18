<template>
  <div class="member-management">
    <!-- 搜索和操作区域 -->
    <el-card class="box-card operation-container" shadow="never">
      <el-row type="flex" justify="space-between" align="middle">
        <el-col :span="20">
          <el-form :inline="true" :model="searchForm" class="demo-form-inline">
            <el-form-item label="会员名称">
              <el-input v-model="searchForm.name" placeholder="输入会员名称、电话、邮箱"></el-input>
            </el-form-item>
            <el-form-item>
              <el-button type="primary" @click="onSearch">
                <el-icon><Search /></el-icon> 查询
              </el-button>
            </el-form-item>
          </el-form>
        </el-col>
        <el-col :span="4" style="text-align: right;">
          <el-button type="warning" @click="addUser">
            <el-icon><Plus /></el-icon> 添加用户
          </el-button>
        </el-col>
      </el-row>
    </el-card>

    <!-- 表格区域 -->
    <el-card class="box-card table-container" shadow="never">
      <el-table :data="tableData" style="width: 100%" border>
        <el-table-column prop="id" label="ID" width="80" align="center" />
        <el-table-column prop="username" label="用户名" width="180" align="center">
          <template #default="scope">
            <el-link type="primary">{{ scope.row.username }}</el-link>
          </template>
        </el-table-column>
        <el-table-column prop="gender" label="性别" width="100" align="center" />
        <el-table-column prop="phone" label="手机" width="180" align="center" />
        <el-table-column prop="email" label="邮箱" width="200" align="center" />
        <el-table-column prop="address" label="地址" align="center" />
        <el-table-column prop="joinDate" label="加入时间" width="180" align="center" />
        <el-table-column prop="level" label="等级" width="120" align="center" />
        <el-table-column prop="status" label="状态" width="120" align="center">
          <template #default="scope">
            <el-tag type="success">{{ scope.row.status }}</el-tag>
          </template>
        </el-table-column>
        <el-table-column label="操作" width="200" fixed="right" align="center">
          <template #default>
            <el-button-group>
              <el-button type="success" :icon="Check" circle />
              <el-button type="primary" :icon="Edit" circle />
              <el-button type="danger" :icon="Delete" circle />
            </el-button-group>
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
import { Search, Plus, Check, Edit, Delete } from '@element-plus/icons-vue';

// 搜索表单数据
const searchForm = ref({
  name: ''
});

// 表格模拟数据
const tableData = ref([
  { id: 1, username: '张三', gender: '男', phone: '13000000000', email: 'admin@mail.com', address: '北京市 海淀区', joinDate: '2014-6-11 11:11:42', level: '普通用户', status: '已启用' },
  { id: 2, username: '张小泉', gender: '男', phone: '13000000000', email: 'admin@mail.com', address: '北京市 海淀区', joinDate: '2014-6-11 11:11:42', level: '普通用户', status: '已启用' },
  { id: 3, username: '张小泉', gender: '男', phone: '13000000000', email: 'admin@mail.com', address: '北京市 海淀区', joinDate: '2014-6-11 11:11:42', level: '银牌用户', status: '已启用' },
  { id: 4, username: '张小泉', gender: '男', phone: '13000000000', email: 'admin@mail.com', address: '北京市 海淀区', joinDate: '2014-6-11 11:11:42', level: '银牌用户', status: '已启用' },
  { id: 5, username: '张小泉', gender: '男', phone: '13000000000', email: 'admin@mail.com', address: '北京市 海淀区', joinDate: '2014-6-11 11:11:42', level: '银牌用户', status: '已启用' },
]);

const onSearch = () => {
  console.log('搜索条件:', searchForm.value);
  // 在这里执行搜索逻辑
};

const addUser = () => {
  console.log('触发添加用户');
  // 在这里执行添加用户逻辑，例如弹出对话框
};
</script>

<style scoped>
.member-management {
  padding: 20px;
}
.operation-container.el-card {
  margin-bottom: 20px;
}
.el-form-item {
  margin-bottom: 0; /* 在行内表单中移除下边距 */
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