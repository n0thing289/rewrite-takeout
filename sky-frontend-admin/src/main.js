//import './assets/main.css'
//自己的样式
import './assets/mystyle/MyStyle.css'
//vue
import { createApp } from 'vue'
import App from './App.vue'
import router from './router'
//pinia
import { createPinia } from 'pinia'
//elementplus 图标
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
//elementplus 国际化
import ElementPlus from 'element-plus'
import zhCn from 'element-plus/es/locale/lang/zh-cn'
//elementplus 过度动画
import { ElCollapseTransition } from 'element-plus'
import 'element-plus/theme-chalk/base.css'// fade/zoom
//echarts 和 echarts插件
import Echarts from 'vue-echarts';
import { use } from "echarts/core";
import { CanvasRenderer } from 'echarts/renderers'
import { BarChart, LineChart } from 'echarts/charts'// 引入柱状图图表，图表后缀都为 Chart
import { GridComponent, TooltipComponent, TitleComponent } from 'echarts/components'
use([
  CanvasRenderer,
  BarChart,
  LineChart,
  GridComponent,
  TooltipComponent,
  TitleComponent

]);

const app = createApp(App)
//注册pinna
app.use(createPinia())
//注册路由
app.use(router)
//导入element-plus图标库
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}
//开启elementplus国际化
app.use(ElementPlus, {
  locale: zhCn,
})
//使用elementplus 过度动画组件
app.component('el-fade-in-linear', ElCollapseTransition)
app.component('el-fade-in', ElCollapseTransition)
app.component('el-zoom-in-left', ElCollapseTransition)
app.component('el-zoom-in-center', ElCollapseTransition)
app.component('el-zoom-in-top', ElCollapseTransition)
app.component('el-zoom-in-bottom', ElCollapseTransition)
app.component('el-collapse-transition', ElCollapseTransition)
//引入echarts的插件, 然后就可以用组件的方式使用
app.component('e-charts', Echarts)
app.mount('#app')

