// main.js
import { createApp } from 'vue'
import App from './App.vue'
import router from './router/index.js'  // 确保路径正确
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
import { createPinia } from 'pinia'
const app = createApp(App)
app.use(router)
app.use(ElementPlus)
app.use(createPinia())
app.mount('#app')