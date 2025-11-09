import { createRouter, createWebHistory } from 'vue-router'
import HomeView from '../views/HomeView.vue'

const router = createRouter({
  history: createWebHistory(import.meta.env.BASE_URL),
  routes: [
    {
      path: '/',
      name: 'home',
      component: HomeView,
      children: [
        {//工作台
          path: 'dashboard',
          component: () => import('../views/dashboard/DashboardView.vue'),
        },
        {//数据报表
          path: 'datachart',
          component: () => import('../views/datachart/DataChartView.vue'),
        },
        {//订单管理
          path: 'order',
          component: () => import('../views/order/OrderView.vue'),
        },
        {//套餐管理
          path: 'setmeal',
          component: () => import('../views/setmeal/SetmealView.vue'),
        },
        {//菜品管理
          path: 'dish',
          component: () => import('../views/dish/DishView.vue'),
        },
        {//分类管理
          path: 'classify',
          component: () => import('../views/classify/ClassifyView.vue'),
        },
        {//员工管理
          path: 'employee',
          component: () => import('../views/employee/EmployeeView.vue'),
        }
      ]
    },
    //登陆页面
    {
      path: '/login',
      name: 'login',
      // route level code-splitting
      // this generates a separate chunk (About.[hash].js) for this route
      // which is lazy-loaded when the route is visited.
      component: () => import('../views/login/LoginView.vue'),
    },
    //home页面
    // {
    //   path: '/dashboard',
    //   name: 'dashboard',
    //   component: () => import('../views/dashboard/DashboardView.vue'),

    // },
    //dashboard页面

  ],
})

const isAuthenticated = () => {
  const user_account = JSON.parse(localStorage.getItem('user_account'));
  // console.log(user_account);
  if (user_account == null) return false;
  if (user_account.password == "admin") return true;//校验通过
  return false;//校验失败
}
router.beforeEach((to, from) => {
  // console.log(to);
  // console.log(from);
  //
  if (to.path !== '/login' && !isAuthenticated()) {
    return '/login';
  }

})
export default router
