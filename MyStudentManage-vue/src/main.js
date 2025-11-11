import { createApp } from 'vue'

import App from './App.vue'
import router from './router'//引入路由
import ElementPlus from 'element-plus'//引入element-plus
import 'element-plus/dist/index.css'//引入element-plus样式
import zhCn from 'element-plus/es/locale/lang/zh-cn'//引入element-plus中文语言包
import * as ElementPlusIconsVue from '@element-plus/icons-vue'//引入element-plus图标

import './assets/main.css'

const app = createApp(App)

app.use(router)
app.use(ElementPlus, {locale: zhCn})
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

app.mount('#app')
