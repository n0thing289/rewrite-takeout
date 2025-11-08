<template>
  <!-- 第一栏 -->
  <div class="box">
    <div class="header">
      <div class="meta">
        <el-text type="primary" class="title">今日数据</el-text>
        <el-text type="info" class="date">2025.02.24</el-text>
      </div>
      <div class="link">
        <el-link type="info" href="" target="_blank">
          详细数据
          <el-icon>
            <ArrowRight />
          </el-icon>
        </el-link>
      </div>
    </div>

    <div class="body">
      <div class="row">
        <div class="item">
          <text class="title">营业额</text>
          <text class="content">$123</text>
        </div>
        <div class="item">
          <text class="title">营业额</text>
          <text class="content">$123</text>
        </div>
        <div class="item">
          <text class="title">订单完成率</text>
          <text class="content">10%</text>
        </div>
        <div class="item">
          <text class="title">平均客单价</text>
          <text class="content">$100</text>
        </div>
        <div class="item">
          <text class="title">新增客户</text>
          <text class="content">0</text>
        </div>
      </div>
    </div>
  </div>
  <div style="width: 100%; height: 15px;"></div>
  <!-- 第二栏 -->
  <div class="box2">
    <div class="header">
      <div class="meta">
        <el-text type="primary" class="title">订单管理</el-text>
        <el-text type="info" class="date">2025.02.24</el-text>
      </div>
      <div class="link">
        <el-link type="info" href="" target="_blank">
          订单明细
          <el-icon>
            <ArrowRight />
          </el-icon>
        </el-link>
      </div>
    </div>

    <div class="body">
      <div class="row">
        <ItemCard title="待接单" :content="1">
          <template #icon>
            <el-icon>
              <Tickets />
            </el-icon>
          </template>
        </ItemCard>
        <ItemCard title="待派送" :content="1">
          <template #icon>
            <el-icon>
              <Bicycle />
            </el-icon>
          </template>
        </ItemCard>
        <ItemCard title="已完成" :content="1">
          <template #icon>
            <el-icon>
              <Checked />
            </el-icon>
          </template>
        </ItemCard>
        <ItemCard title="已取消" :content="2">
          <template #icon>
            <el-icon>
              <Failed />
            </el-icon>
          </template>
        </ItemCard>
        <ItemCard title="全部订单" :content="1">
          <template #icon>
            <el-icon>
              <List />
            </el-icon>
          </template>
        </ItemCard>
      </div>
    </div>
  </div>
  <div style="width: 100%;height: 15px;"></div>
  <!-- 第三栏 -->
  <div class="box3">
    <HeaderCard title="菜品总览" :isNeedDateTitle="false" linkTitle="菜品管理"></HeaderCard>
    <BodyCard>
      <!-- itemcard -->
      <ItemCard title="已起售" :content="111">
        <template #icon>
          <el-icon>
            <CircleCheck />
          </el-icon>
        </template>
      </ItemCard>
    </BodyCard>
  </div>

</template>

<script setup>
import ItemCard from '@/components/dashboard/ItemCard.vue';
import HeaderCard from '@/components/dashboard/HeaderCard.vue';
import BodyCard from '@/components/dashboard/BodyCard.vue';
import BoxCard from '@/components/dashboard/BoxCard.vue';
</script>

<style lang="scss" scoped>
.box {
  // border: 1px red solid;
  background-color: rgb(255, 255, 255);
  /* x 偏移量 | y 偏移量 | 阴影模糊半径 | 阴影扩散半径 | 阴影颜色 */
  box-shadow: 0px 0px 20px 1px rgba(0, 0, 0, 0.2);

  .header {
    height: 40px;
    // border: 1px rgb(214, 214, 148) solid;
    display: flex;
    flex-wrap: nowrap;
    justify-content: space-between;
    align-items: center;

    .meta {
      display: flex;
      justify-content: center;
      align-items: center;
      padding-left: 15px;
      padding-top: 15px;

      .title {
        color: black;
        font-size: large;
        font-weight: bold;
        margin-right: 6px;
      }

      .date {}
    }

    .link {
      padding-top: 15px;
      padding-right: 15px;
    }
  }

  .body {
    width: 100%;
    display: flex;
    justify-content: center;

    .row {
      width: calc(100% - 30px);
      display: flex;
      justify-content: space-between;

      .item {
        width: 200px;
        height: 100px;
        background-color: rgb(238, 209, 134);
        display: flex;
        flex-direction: column;

        margin-top: 8px;
        margin-bottom: 10px;

        border-radius: 10px;

        .title {
          padding-top: 10px;
          padding-left: 5px;
          font-size: medium;
        }

        .content {
          padding-top: 10px;
          padding-left: 5px;
          font-size: x-large;
          font-weight: bold;
        }
      }
    }

  }

  //el-col实现一行5个均分
  // .el-col-5 {
  //   width: 20%;
  //   max-width: 20%; //加了这一个就有效了1210/5=242, 每一个的宽度应该是242才对,但是不加这个是252

  // }

}

.box2 {
  // border: 1px red solid;
  background-color: rgb(255, 255, 255);
  /* x 偏移量 | y 偏移量 | 阴影模糊半径 | 阴影扩散半径 | 阴影颜色 */
  box-shadow: 0px 0px 20px 1px rgba(0, 0, 0, 0.2);

  .header {
    height: 40px;
    // border: 1px rgb(214, 214, 148) solid;
    display: flex;
    flex-wrap: nowrap;
    justify-content: space-between;
    align-items: center;

    .meta {
      display: flex;
      justify-content: center;
      align-items: center;
      padding-left: 15px;
      padding-top: 15px;

      .title {
        color: black;
        font-size: large;
        font-weight: bold;
        margin-right: 6px;
      }

      .date {}
    }

    .link {
      padding-top: 15px;
      padding-right: 15px;
    }
  }

  .body {
    width: 100%;
    display: flex;
    justify-content: center;

    .row {
      width: calc(100% - 30px);
      display: flex;
      justify-content: space-between;

      .item {
        width: 200px;
        height: 60px;
        background-color: rgb(238, 209, 134);
        display: flex;
        justify-content: space-between;
        align-items: center;

        margin-top: 8px;
        margin-bottom: 10px;

        border-radius: 10px;

        .left {
          display: flex;
          // justify-content: flex-start;
          align-items: center;
          color: black;
          padding-left: 5px;

          .el-icon {
            font-size: x-large;
          }

          text {
            font-size: medium;
          }
        }

        .content {
          font-size: x-large;
          font-weight: bold;
          padding-right: 7px;
        }
      }
    }

  }
}
.box3{
    // border: 1px red solid;
      background-color: rgb(255, 255, 255);
      /* x 偏移量 | y 偏移量 | 阴影模糊半径 | 阴影扩散半径 | 阴影颜色 */
      box-shadow: 0px 0px 20px 1px rgba(0, 0, 0, 0.2);
}
</style>
