//import './assets/main.css'
import './assets/mystyle/MyStyle.css'
import { createApp } from 'vue'
import { createPinia } from 'pinia'
import * as ElementPlusIconsVue from '@element-plus/icons-vue'

import App from './App.vue'
import router from './router'

const app = createApp(App)
//注册pinna
app.use(createPinia())
//注册路由
app.use(router)
//导入element-plus图标库
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}
app.mount('#app')
