<template>
  <!-- <div ref="chart" style="width: 600px; height: 400px;"></div> -->
  <div class="DemoCardLayout publicBackgroundStyle">
    <!-- 标题插槽 -->
    <slot></slot>
    <div style="width: 100%; height: 15px;"></div>
    <!-- 图标 -->
    <e-charts :option="option" class="public chart" v-if="!isTop10Mode"></e-charts>
    <!-- 投top10表格 -->
    <div class="public top10" v-else>
      <el-scrollbar>
        <el-row :gutter="0" v-for="item in top10Arr" :key="item.name">
          <el-col :span="4">
            <el-text type="primary" class="text">{{ item.name }}</el-text>
          </el-col>
          <el-col :span="20">
            <el-progress :text-inside="true" :stroke-width="26" :percentage="70" style="text-align: left;">
              <span>{{ item.number }}</span>
            </el-progress>
          </el-col>
        </el-row>
      </el-scrollbar>
    </div>

  </div>
</template>

<script setup>
import { onMounted, ref } from 'vue';

const top10Arr = ref([
  {
    name: "麻婆豆腐",
    number: 9
  },
  {
    name: '清蒸鲈鱼',
    number: 1
  },
  {
    name: '蒜香排骨',
    number: 1
  },
  {
    name: '酸菜鱼',
    number: 1
  },
  {
    name: '清远鸡',
    number: 12
  },
  {
    name: "佛跳墙",
    number: 4
  },
  {
    name: '东北大锅炖',
    number: 2
  },
  {
    name: '潮汕生腌',
    number: 3
  },
  {
    name: '啫啫鸡',
    number: 10
  },
  {
    name: '白切鸭',
    number: 6
  },
]);
const listArr = (top10Arr) => {
  let listedTop10Arr = [];
  for (let i = 0; i < top10Arr.length - 1; i++) {
    let max = top10Arr[i].number;
    let maxIndex = i;
    for (let j = (i + 1); j <= top10Arr.length - 1; j++) {
      if (top10Arr[j].number > max) {
        max = top10Arr[j].number;
        maxIndex = j;
      }
    }
    let temp = top10Arr[i];
    top10Arr[i] = top10Arr[maxIndex];
    top10Arr[maxIndex] = temp;
  }
  top10Arr.value = top10Arr;
}

const { chartType, isTop10Mode } = defineProps({
  title: {
    type: String,
    default: '标题'
  },
  chartType: {
    type: String,
    default: 'bar'
  },
  isTop10Mode: {
    type: Boolean,
    default: false
  }
})
console.log(chartType);

const option = {
  // title: {
  //   text: "title",
  //   left: '10',
  //   textStyle:{},
  //   subtext:'111\n\n\n',
  //   subtextStyle:{}
  // },
  grid: {
    left: '40',
    top: '20',
    right: '40',
    bottom: '40'
  },
  tooltip: {},
  xAxis: {
    data: ['衬衫', '羊毛衫', '雪纺衫', '裤子', '高跟鞋', '袜子']
  },
  yAxis: {},
  series: [{
    name: '销量',
    type: chartType,
    data: [5, 20, 36, 10, 10, 20]
  }]
}

onMounted(() => {
  listArr(top10Arr.value);
})
</script>

<style lang="scss" scoped>
.DemoCardLayout {
  .header {
    .title {
      font-size: x-large;
      font-weight: bold;
    }
  }

  .public {
    width: 100%;
    height: 400px;
  }

  .chart {}

  .top10 {
    width: 100%;

    .el-scrollbar {
      width: 100%;
    }

    .el-row {
      width: 100%;
      margin-bottom: 40px;

      :deep(.el-col:first-child) {
        display: flex;
        justify-content: flex-end;
        padding-right: 5px;
      }
    }

    .text {
      display: flex;
      flex-direction: row;
      justify-content: flex-end;
      align-items: center;
    }

    .el-progress {
      width: calc(100% - 20px);
    }

    .el-progress :deep(.el-progress-bar__inner) {
      text-align: left;
    }

    .el-progress :deep(.el-progress-bar__outer) {
      border-radius: 0;
    }

    .el-progress :deep(.el-progress-bar__inner) {
      border-top-left-radius: 0;
      border-top-right-radius: 100px;
      border-bottom-left-radius: 0;
      border-bottom-right-radius: 100px;
    }

  }
}
</style>
