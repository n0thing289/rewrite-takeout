<template>
  <el-container class="layout">
    <el-header class="header">
      <!-- logo -->
      <el-image src="src\assets\login\icon_logo.png"/>
      <el-button>折叠按钮</el-button>
      <div> <text>营业中</text></div>
      <el-button>营业状态设置</el-button>
      <el-select v-model="value" placeholder="管理员" style="width: 240px">
        <!-- <el-option
          v-for="item in options"
          :key="item.value"
          :label="item.label"
          :value="管理员"
        /> -->
     </el-select>
    </el-header>
    <el-container class="asidemain">
      <el-aside class="aside">
        <!-- 左侧菜单导航 -->
          <el-menu>
            <el-menu-item>工作台</el-menu-item>
            <el-menu-item>数据报表</el-menu-item>
            <el-menu-item>订单管理</el-menu-item>
            <el-menu-item>套餐管理</el-menu-item>
            <el-menu-item>菜品管理</el-menu-item>
            <el-menu-item>分类管理</el-menu-item>
            <el-menu-item>员工管理</el-menu-item>
          </el-menu>
        </el-aside>
      <el-main class="main">Main</el-main>
    </el-container>
  </el-container>
</template>

<script setup></script>

<style lang="scss" scoped>
.layout {
  height: 100%;
  width: 100%;

  .header {
    width: 100vw;
    height: 100px;
    border: 1px saddlebrown solid;
  }

  .asidemain{
      width: 100vw;
      height: calc(100vh - 100px);
      .aside{
        width: 20vw;
        height: 100%;
        border: 1px rebeccapurple solid;
      }
      main{
        width: 80vw;
        height: 100%;
        border: 1px gold solid;
      }
    }
}
</style>
