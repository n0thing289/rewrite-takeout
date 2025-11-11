<template>
  <div class="OrderViewLayout">
    <!-- 头栏 -->
    <div class="header">
      <MyHeaderComponent>
        <template #left>
          <el-radio-group v-model="value" @change="(e) => { value = e; }">
            <el-radio-button label="全部订单" :value="0"></el-radio-button>
            <el-radio-button label="待接单" :value="1"></el-radio-button>
            <el-radio-button label="待派送" :value="2"></el-radio-button>
            <el-radio-button label="派送中" :value="3"></el-radio-button>
            <el-radio-button label="已完成" :value="4"></el-radio-button>
            <el-radio-button label="已取消" :value="5"></el-radio-button>
          </el-radio-group>
        </template>
      </MyHeaderComponent>
    </div>
    <!-- 分割用 -->
    <div style="width: 100%; height: 20px;"></div>
    <!-- 表格主体 -->
    <div class="main publicBackgroundStyle">
      <MySearchHeaderComponent>
        <template #left>
          <div class="item">
            <div class="left">
              <span>订单号:</span>
            </div>
            <div class="right">
              <el-input v-model="input" placeholder="请填写订单号" class="orderview-el-input" />
            </div>
          </div>

          <div class="item">
            <div class="left">
              <span>手机号:</span>
            </div>
            <div class="right">
              <el-input v-model="input" placeholder="请填写手机号" class="orderview-el-input" />
            </div>
          </div>

          <div class="item">
            <div class="left">
              <span>下单时间:</span>
            </div>
            <div class="right">
              <el-date-picker v-model="value2" type="daterange" unlink-panels range-separator="至"
                start-placeholder="开始日期" end-placeholder="结束日期" :shortcuts="shortcuts" size="default"
                class="orderview-el-date-picker" />

            </div>
          </div>

          <div class="item">
            <div class="right">
              <el-button @click="console.log(input)">查询</el-button>
            </div>
          </div>
        </template>
      </MySearchHeaderComponent>
      <!-- 表格 -->
      <div class="table">
        <el-table :data="tableData" style="width: 100%">
          <el-table-column type="selection" width="55" />
          <el-table-column prop="id" label="订单号" />
          <el-table-column prop="status" label="订单状态" />
          <el-table-column prop="username" label="用户名" />
          <el-table-column prop="phone" label="手机号" />
          <el-table-column prop="address" label="地址" />
          <el-table-column prop="orderDateTime" label="下单时间" />
          <el-table-column prop="finalMoney" label="实收金额" />
          <el-table-column prop="opration" label="操作">
            <template #default="scope">
              <el-button size="small" type="danger" @click="handleEdit(scope.$index, scope.row)">
                取消
              </el-button>
              <el-button size="small" type="primary" @click="handleDelete(scope.$index, scope.row)">
                查看
              </el-button>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </div>

</template>

<script setup>
import { ref } from 'vue';
import MyHeaderComponent from '@/components/public-components/MyRadioGroupComponent.vue';
import MySearchHeaderComponent from '@/components/public-components/MySearchHeaderComponent.vue';

const value = ref(0);
const value2 = ref(0);
const input = ref('');
const shortcuts = ref([
  {
    text: 'lastweek',
    onClick: () => {
      console.log('lastweek');
    }
  }
]);
const tableData = [
  {
    id: 13823887397,
    status: "已取消",
    username: "派蒙1号",
    phone: '110',
    address: 'No. 189, Grove St, Los Angeles',
    orderDateTime: '2025-11-10 09:11',
    finalMoney: 243
  },
  {
    id: 13823887397,
    status: "已取消",
    username: "派蒙1号",
    phone: '110',
    address: 'No. 189, Grove St, Los Angeles',
    orderDateTime: '2025-11-10 09:11',
    finalMoney: 243
  },
  {
    id: 13823887397,
    status: "已取消",
    username: "派蒙1号",
    phone: '110',
    address: 'No. 189, Grove St, Los Angeles',
    orderDateTime: '2025-11-10 09:11',
    finalMoney: 243
  },
  {
    id: 13823887397,
    status: "已取消",
    username: "派蒙1号",
    phone: '110',
    address: 'No. 189, Grove St, Los Angeles',
    orderDateTime: '2025-11-10 09:11',
    finalMoney: 243
  },
]

</script>

<style lang="scss" scoped>
.OrderViewLayout {
  .main {

    .table {
      padding-top: 10px;

    }
  }
}
</style>
