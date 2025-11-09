<template>
  <div class="DataChartViewLayout">
    <div class="header">
      <!-- 头栏 -->
      <el-row :gutter="0" align="middle" justify="space-between">
        <el-col :span="12" class="left">
          <el-radio-group v-model="value" @change="(e) => { value = e; }">
            <el-radio-button label="昨日" :value="0"></el-radio-button>
            <el-radio-button label="近7日" :value="1"></el-radio-button>
            <el-radio-button label="近30日" :value="2"></el-radio-button>
            <el-radio-button label="本周" :value="3"></el-radio-button>
            <el-radio-button label="本月" :value="4"></el-radio-button>
          </el-radio-group>
          <el-text type="primary">已选时间: {{ '2025-02-17' }}至{{ '2025-02-23' }}</el-text>
        </el-col>
        <el-col :span="12" class="right">
          <el-button type="">
            <el-icon>
              <UploadFilled />
            </el-icon>
            <el-text type="primary">数据导出</el-text>
          </el-button>
        </el-col>
      </el-row>
    </div>

    <div style="width: 100%; height: 15px;"></div>

    <div class="main">
      <!-- 图表第一行 -->
      <el-row :gutter="15" class="row1" justify="space-between">

        <el-col :span="12">
          <DemoCard chartType="line">
            <div class="header">
              <el-text type="primary" class="title">{{ "营业额统计" }}</el-text>
            </div>
          </DemoCard>
        </el-col>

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

        <el-col :span="12">
          <DemoCard chartType="line">
            <div class="header">
              <el-text type="primary" class="title">{{ "订单统计" }}</el-text>
            </div>
          </DemoCard>
        </el-col>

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
import { ref } from 'vue';
const value = ref(0);

</script>

<style lang="scss" scoped>
.DataChartViewLayout {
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
    .header {
      display: flex;

      .title {
        font-size: x-large;
        font-weight: bold;
        margin-left: 15px;
        margin-top: 15px;
      }
    }
  }
}
</style>
