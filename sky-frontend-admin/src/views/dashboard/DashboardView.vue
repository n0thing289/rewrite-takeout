<template>
  <div class="DashboardViewLayout">
    <!-- 第一栏 -->
    <div class="box publicBackgroundStyle">
      <HeaderCard title="今日数据" isNeedDateTitle linkTitle="详细数据" />
      <BodyCard>
        <ItemCard title="营业额" :content="'$1000'" isVertical>
        </ItemCard>
        <ItemCard title="有效订单" :content="1" isVertical>
        </ItemCard>
        <ItemCard title="订单完成率" :content="'1%'" isVertical>
        </ItemCard>
        <ItemCard title="平均客单价" :content="'$100'" isVertical>
        </ItemCard>
        <ItemCard title="新增客户" :content="0" isVertical>
        </ItemCard>
      </BodyCard>
    </div>
    <div style="width: 100%; height: 15px;"></div>
    <!-- 第二栏 -->
    <div class="row2 publicBackgroundStyle">
      <HeaderCard title="订单管理" isNeedDateTitle linkTitle="订单明细" />
      <BodyCard>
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
      </BodyCard>
    </div>
    <div style="width: 100%;height: 15px;"></div>
    <!-- 第三栏 -->
    <div class="row3">
      <div class="box3 publicBackgroundStyle">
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
          <ItemCard title="已停售" :content="121">
            <template #icon>
              <el-icon>
                <CircleClose />
              </el-icon>
            </template>
          </ItemCard>

          <ItemCard title="新增菜品" isBtn>
          </ItemCard>
        </BodyCard>
      </div>
      <div class="box3 publicBackgroundStyle">
        <HeaderCard title="套餐总览" :isNeedDateTitle="false" linkTitle="套餐管理"></HeaderCard>
        <BodyCard>
          <!-- itemcard -->
          <ItemCard title="已起售" :content="11">
            <template #icon>
              <el-icon>
                <CircleCheck />
              </el-icon>
            </template>
          </ItemCard>
          <ItemCard title="已停售" :content="0">
            <template #icon>
              <el-icon>
                <CircleClose />
              </el-icon>
            </template>
          </ItemCard>

          <ItemCard title="新增套餐" isBtn>
          </ItemCard>
        </BodyCard>
      </div>
    </div>
    <div style="width: 100%;height: 15px;"></div>
    <!-- 第四栏 -->
    <div class="row4 publicBackgroundStyle">
      <div class="header">
        <span>订单信息</span>
        <el-radio-group class="btn" v-model="isCollapse" fill="rgb(253, 193, 0)" text-color="black">
          <el-radio-button :value="false">待接单</el-radio-button>
          <el-radio-button :value="true">待派送</el-radio-button>
        </el-radio-group>
      </div>
      <div class="body">
        <el-table :data="tableData" style="width: 100%">
          <el-table-column prop="date" label="Date" width="180" />
          <el-table-column prop="name" label="Name" width="180" />
          <el-table-column prop="address" label="Address" />
        </el-table>
      </div>
    </div>
  </div>
</template>

<script setup>
import ItemCard from '@/components/dashboard/ItemCard.vue';
import HeaderCard from '@/components/dashboard/HeaderCard.vue';
import BodyCard from '@/components/dashboard/BodyCard.vue';
import { ref } from 'vue';
// import BoxCard from '@/components/dashboard/BoxCard.vue';

const isCollapse = ref(false);
</script>

<style lang="scss" scoped>
.DashboardViewLayout {

  // .background {
  //   // border: 1px red solid;
  //   background-color: rgb(255, 255, 255);
  //   /* x 偏移量 | y 偏移量 | 阴影模糊半径 | 阴影扩散半径 | 阴影颜色 */
  //   box-shadow: 0px 0px 20px 1px rgba(0, 0, 0, 0.2);
  // }

  .box {
    // .header {
    //   height: 40px;
    //   // border: 1px rgb(214, 214, 148) solid;
    //   display: flex;
    //   flex-wrap: nowrap;
    //   justify-content: space-between;
    //   align-items: center;

    //   .meta {
    //     display: flex;
    //     justify-content: center;
    //     align-items: center;
    //     padding-left: 15px;
    //     padding-top: 15px;

    //     .title {
    //       color: black;
    //       font-size: large;
    //       font-weight: bold;
    //       margin-right: 6px;
    //     }

    //     .date {}
    //   }

    //   .link {
    //     padding-top: 15px;
    //     padding-right: 15px;
    //   }
    // }

    // .body {
    //   width: 100%;
    //   display: flex;
    //   justify-content: center;

    //   .row {
    //     width: calc(100% - 30px);
    //     display: flex;
    //     justify-content: space-between;

    //     .item {
    //       width: 200px;
    //       height: 100px;
    //       background-color: rgb(238, 209, 134);
    //       display: flex;
    //       flex-direction: column;

    //       margin-top: 8px;
    //       margin-bottom: 10px;

    //       border-radius: 10px;

    //       .title {
    //         padding-top: 10px;
    //         padding-left: 5px;
    //         font-size: medium;
    //       }

    //       .content {
    //         padding-top: 10px;
    //         padding-left: 5px;
    //         font-size: x-large;
    //         font-weight: bold;
    //       }
    //     }
    //   }

    // }
  }

  .row2 {
    .el-icon {
      font-size: x-large;
    }
  }


  .row3 {
    display: flex;
    justify-content: space-between;

    .box3 {
      width: calc(50% - 10px);
    }
  }

  .row4 {
    .header {
      width: 100%;
      height: 40px;
      // border: 1px rgb(214, 214, 148) solid;
      display: flex;
      flex-wrap: nowrap;
      justify-content: space-between;
      align-items: center;
      padding-left: 15px;
      padding-top: 15px;

      span {
        color: black;
        font-size: large;
        font-weight: bold;

      }

      .btn {
        padding-right: 15px;
      }
    }

    .body {
      width: 100%;
      margin-top: 8px;
      margin-bottom: 10px;
    }
  }
}
</style>
