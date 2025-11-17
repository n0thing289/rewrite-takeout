<template>
  <div class="DataChartViewLayout">
    <div class="header">
      <!-- 头栏 -->
      <MyRadioGroupComponent>
        <template #left>
          <el-radio-group v-model="value" @change="(e) => { value = e; }">
            <el-radio-button label="昨日" :value="0"></el-radio-button>
            <el-radio-button label="近7日" :value="1"></el-radio-button>
            <el-radio-button label="近30日" :value="2"></el-radio-button>
            <el-radio-button label="本周" :value="3"></el-radio-button>
            <el-radio-button label="本月" :value="4"></el-radio-button>
          </el-radio-group>
          <el-text type="primary">已选时间: {{ '2025-02-17' }}至{{ '2025-02-23' }}</el-text>
        </template>

        <template #right>
          <el-button type="">
            <el-icon>
              <UploadFilled />
            </el-icon>
            <el-text type="primary">数据导出</el-text>
          </el-button>
        </template>
      </MyRadioGroupComponent>
    </div>

    <div style="width: 100%; height: 15px;"></div>

    <div class="main">
      <!-- 图表第一行 -->
      <el-row :gutter="15" class="row1" justify="space-between">
        <!-- 营业额统计 -->
        <el-col :span="12">
          <DemoCard chartType="line">
            <div class="header">
              <el-text type="primary" class="title">{{ "营业额统计" }}</el-text>
            </div>
          </DemoCard>
        </el-col>
        <!-- 用户统计 -->
        <el-col :span="12">
          <DemoCard chartType="line">
            <div class="header">
              <el-text type="primary" class="title">{{ "用户统计" }}</el-text>
            </div>
          </DemoCard>
        </el-col>

      </el-row>
      <div style="width: 100%; height: 15px;"></div>

      <!-- 图标第二行 -->
      <el-row :gutter="15" class="row2">
        <!-- 订单统计 -->
        <el-col :span="12">
          <DemoCard chartType="line">
            <div class="header">
              <el-text type="primary" class="title">{{ "订单统计" }}</el-text>
            </div>
            <div class="orderSubTitle">
              <div>
                <span>订单完成率</span>
                <span>40.0%</span>
              </div>
              <div>=</div>
              <div>
                <span>有效订单</span>
                <span>2</span>
              </div>
              <div> / </div>
              <div>
                <span>订单总数</span>
                <span>5</span>
              </div>
            </div>
          </DemoCard>
        </el-col>
        <!-- top10 -->
        <el-col :span="12">

          <DemoCard isTop10Mode>
            <div class="header">
              <el-text type="primary" class="title">{{ "销售额TOP10" }}</el-text>
            </div>
          </DemoCard>
        </el-col>

      </el-row>
    </div>
  </div>
</template>

<script setup>
import DemoCard from '@/components/datachart/DemoCard.vue';
import MyRadioGroupComponent from '@/components/public-components/MyRadioGroupComponent.vue'
import { ref } from 'vue';
const value = ref(0);

</script>

<style lang="scss" scoped>
.DataChartViewLayout {
  width: 100%;
  height: 100%;

  .header {
    .left {
      display: flex;
      justify-content: flex-start;
      align-items: center;

      .el-text {
        padding-left: 10px;
      }
    }

    .right {
      display: flex;
      flex-direction: row-reverse;
    }
  }

  .main {
    width: 100%;

    .header {
      display: flex;
      .title {
        font-size: x-large;
        font-weight: bold;
        margin-left: 15px;
        margin-top: 15px;
      }
    }

    .row2 {
      .orderSubTitle {
        display: flex;
        justify-content: flex-start;
        align-items: center;
        padding-left: 15px;
        padding-top: 15px;

        div {
          display: flex;
          flex-direction: column;
          padding-right: 15px;

          span:first-child {
            color: gray;
          }

          span:last-child {
            font-weight: bold;
          }
        }

        div:nth-child(even) {
          color: gray;
        }


      }

      :deep(.DemoCardLayout) {
        height: 100%;
      }
    }
  }
}
</style>
