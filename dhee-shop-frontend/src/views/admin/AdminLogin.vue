
<template>
  <div class="login-container">
    <el-card class="login-card">
      <template #header>
        <div class="card-header">
          <h2>DheeShop 管理后台</h2>
        </div>
      </template>

      <el-form
          ref="formRef"
          :model="data.loginForm"
          :rules="data.rules"
          label-width="80px"
          @submit.prevent="login"
      >
        <el-form-item label="用户名" prop="adminName">
          <el-input
              v-model="data.loginForm.adminName"
              placeholder="请输入管理员用户名"
              prefix-icon="User"
          />
        </el-form-item>

        <el-form-item label="密码" prop="adminPass">
          <el-input
              v-model="data.loginForm.adminPass"
              type="password"
              placeholder="请输入密码"
              prefix-icon="Lock"
              show-password
              @keyup.enter="login"
          />
        </el-form-item>

        <el-form-item>
          <el-button
              type="primary"
              :loading="loading"
              @click="login"
              style="width: 100%"
          >
            {{ loading ? '登录中...' : '登录' }}
          </el-button>
        </el-form-item>
        
        <el-form-item class="register-form-item">
          <div class="register-link">
            <el-link type="primary" @click="handleRegister">注册账号</el-link>
          </div>
        </el-form-item>
      </el-form>
    </el-card>
  </div>
</template>

<script>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'
import request from '../../util/request.js'
import router from '@/router/index.js'

export default {
  name: 'AdminLogin',
  setup() {
    const data = reactive({
      loginForm: {
        adminName: '',
        adminPass: ''
      },
      rules: {
        adminName: [
          { required: true, message: '请输入用户名', trigger: 'blur' },
          { min: 2, max: 20, message: '用户名长度在 2 到 20 个字符', trigger: 'blur' },
          { pattern: /^[a-zA-Z0-9_]+$/, message: '用户名只能包含字母、数字和下划线', trigger: 'blur' }
        ],
        adminPass: [
          { required: true, message: '请输入密码', trigger: 'blur' },
          { min: 6, max: 20, message: '密码长度在 6 到 20 个字符', trigger: 'blur' }
        ]
      }
    })

    const formRef = ref()
    const loading = ref(false)

    const login = async () => {
      if (!formRef.value) return
      
      try {
        await formRef.value.validate()
        loading.value = true
        const res = await request.post('/admin/login', data.loginForm)
        if (res.data.code === 1) {
          ElMessage.success('登录成功')
          try {
            await router.push('/admin/dashboard')
          } catch (error) {
            ElMessage.error('跳转失败: ' + error.message)
          }
        } else {
          ElMessage.error(res.data.msg)
        }
      } catch (error) {
        console.error('登录失败：', error)
      } finally {
        loading.value = false
      }
    }

    const handleRegister = () => {
      router.push('/admin/register')
    }

    return {
      data,
      formRef,
      loading,
      login,
      handleRegister
    }
  }
}
</script>

<style scoped>
.login-container {
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
}

.login-card {
  width: 400px;
}

.card-header {
  text-align: center;
}

.card-header h2 {
  margin: 0;
  color: #409eff;
}

/* 专门针对注册链接的样式 */
.register-form-item {
  margin-bottom: 0;
}

.register-link {
  text-align: right;
  width: 100%;
}

/* 使用深度选择器覆盖 Element Plus 默认样式 */
.register-form-item :deep(.el-form-item__content) {
  justify-content: flex-end;
}

/* 或者使用更强的样式覆盖 */
:deep(.register-form-item .el-form-item__content) {
  display: flex !important;
  justify-content: flex-end !important;
}
</style>
