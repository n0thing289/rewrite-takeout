<template>
  <el-container class="HomeViewLayout">
    <el-header class="header">
      <!-- logo -->
      <el-row justify="space-between" class="row">
        <el-col :span="12">
          <!-- left -->
          <el-row :gutter="0" justify="start" align="middle" style="height :100%;">
            <el-col :span="5">
              <el-image class="img" src="src\assets\login\icon_logo.png" fit="fill" lazy loading="lazy" />
            </el-col>
            <el-col :span="2">
              <el-button size="small" @click="menuCollapse = !menuCollapse">
                <el-icon>
                  <Fold />
                </el-icon>
              </el-button>
            </el-col>
            <el-col :span="2">
              <el-text tag="mark">营业中</el-text>
            </el-col>
          </el-row>
        </el-col>
        <el-col :span="12">
          <el-row justify="end" align="middle" style="height:100%;">
            <el-col :span="5">
              <el-button>
                <el-icon>
                  <Clock />
                </el-icon>
                营业状态设置
              </el-button>
            </el-col>
            <el-col :span="4">
              <el-select v-model="value" placeholder="管理员">
                <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
              </el-select>
            </el-col>
          </el-row>
        </el-col>
      </el-row>


    </el-header>
    <el-container class="asidemain">
      <el-row class="row">
        <el-col :span="3">
          <el-aside class="aside">
            <!-- 左侧菜单导航 -->
            <el-menu router :default-active="defaultActive()" mode="vertical" :collapse="menuCollapse">
              <el-menu-item>
                <div style="width: 100%;height: 30px;">
              </div>
              </el-menu-item>
              <el-menu-item index="/dashboard">
                <template #title>
                  <div class="isActived">
                    <el-icon>
                      <HomeFilled />
                    </el-icon>
                    <span>工作台</span>
                  </div>
                </template>
              </el-menu-item>
              <el-menu-item index="/datachart">
                <template #title>
                  <el-icon>
                    <PieChart />
                  </el-icon>
                  <span>数据报表</span>
                </template>
              </el-menu-item>
              <el-menu-item index="/order">
                <template #title>
                  <el-icon>
                    <List />
                  </el-icon>
                  <span>订单管理</span>
                </template>
              </el-menu-item>
              <el-menu-item index="/setmeal">
                <template #title>
                  <el-icon>
                    <Present />
                  </el-icon>
                  <span>套餐管理</span>
                </template>
              </el-menu-item>
              <el-menu-item index="/dish">
                <template #title>
                  <el-icon>
                    <Dish />
                  </el-icon>
                  <span>菜品管理</span>
                </template>
              </el-menu-item>
              <el-menu-item index="/classify">
                <template #title>
                  <el-icon>
                    <Menu />
                  </el-icon>
                  <span>分类管理</span>
                </template>

              </el-menu-item>
              <el-menu-item index="/employee">
                <template #title>
                  <el-icon>
                    <Avatar />
                  </el-icon>
                  <span>员工管理</span>
                </template>
              </el-menu-item>
            </el-menu>
          </el-aside>
        </el-col>
        <el-col :span="21">
          <el-main class="main">
            <!-- <transition name="el-fade-in-linear">
              <router-view />
            </transition> -->
            <router-view v-slot="{ Component }">
              <transition name="el-fade-in-linear">
                <component :is="Component" />
              </transition>
            </router-view>
          </el-main>
        </el-col>
      </el-row>
    </el-container>
  </el-container>
</template>

<script setup>
import { onMounted, ref } from 'vue';
const value = ref('');
const options = ref([
  {
    label: '修改密码',
    value: '修改密码'
  },
  {
    label: '退出登陆',
    value: '退出登陆'
  }
]);
import { useRoute, useRouter } from 'vue-router';
onMounted(() => {
  // console.log(useRoute());
  if (useRoute().path === '/') useRouter().push('/dashboard');
})
const defaultActive = () => {
  let lastIndex = useRoute().fullPath.lastIndexOf('/') == 0 ?
    useRoute().fullPath.length : useRoute().fullPath.lastIndexOf('/');
  // console.log(useRoute().fullPath.substring(0, lastIndex));
  return useRoute().fullPath.substring(0, lastIndex);
}
const menuCollapse = ref(false);
</script>

<style lang="scss" scoped>
.HomeViewLayout {
  height: 100%;
  width: 100%;
  max-width: 100%;

  .header {
    width: 100%;
    height: 60px;
    background: rgb(255, 162, 60);
    background: linear-gradient(90deg, rgba(255, 162, 60, 1) 0%, rgba(255, 156, 33, 1) 100%, rgba(255, 215, 0, 1) 100%);

    .row {
      width: 100%;
      height: 100%;
    }
  }

  .asidemain {
    width: 100%;
    height: calc(100vh - 60px); //依赖.header的height

    .row {
      width: 100%;
      height: 100%;

      .aside {
        width: 100%;
        height: 100%;

        .el-menu {
          max-width: 100%;
          height: 100%;
          --el-menu-text-color: #fff;
          --el-menu-active-color: #111;
          background: rgb(80, 80, 91);
          background: linear-gradient(90deg, rgba(80, 80, 91, 1) 0%, rgba(61, 61, 68, 1) 100%, rgba(0, 212, 255, 1) 100%);

          .el-menu-item {
            display: flex;
            align-items: center;
            justify-content: left;
          }



          //设置了默认左边框为白色
          .el-menu-item {
            // border-left: #fff solid 6px;
          }

          //设置鼠标悬停时el-menu-item的样式
          .el-menu-item:hover {
            background-size: contain;
            // border-left: #ffffff solid 6px !important;
            background-color: #ffffff !important;
            color: #000000 !important;

            //less语法，实现鼠标悬停时icon变色
            i {
              color: #000000;
            }
          }

          //设置选中el-menu-item时的样式
          .el-menu-item.is-active {
            background-size: contain;
            // border-left: #33A2EF solid 6px !important;
            // background-color: #E2EFF9 !important;
            // color: #38B2FF !important;
            // border-left: #000000 solid 6px !important;
            background-color: #ffffff !important;
            color: #000000 !important;
          }


        }



      }

      .main {
        width: 100%;
        height: 100%;
        max-width: 100%;
        // border: 1px gold solid;
        background-color: #fffbfb;
      }
    }
  }
}
</style>
