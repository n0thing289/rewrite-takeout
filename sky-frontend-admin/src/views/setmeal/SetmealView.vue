<template>
  <div class="SetmealViewLayout publicBackgroundStyle">
    <div class="header">
      <MySearchHeaderComponent>
        <template #left>
          <div class="item">
            <div class="left">
              <span>套餐名称:</span>
            </div>
            <div class="right">
              <el-input v-model="input" placeholder="请填写订单号" class="setmeal-el-input" />
            </div>
          </div>
          <div class="item">
            <div class="left"> <span>套餐分类:</span> </div>
            <div class="right">
              <el-input v-model="input" placeholder="请填写手机号" class="setmeal-el-input" />
            </div>
          </div>
          <div class="item">
            <div class="left"><span>售卖状态:</span> </div>
            <div class="right">
              <el-select v-model="value" placeholder="请选择" class="setmeal-el-select">
                <el-option v-for="item in options" :key="item.value" :label="item.value" :value="item.value" />
              </el-select>
            </div>
          </div>
          <div class="item">
            <div class="right">
              <el-button @click="console.log(value)">查询</el-button>
            </div>
          </div>
        </template>
      </MySearchHeaderComponent>
    </div>
  </div>
</template>

<script setup>
import MySearchHeaderComponent from '@/components/public-components/MySearchHeaderComponent.vue';
import { ref } from 'vue';
const value = ref('');
const input = ref('');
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
</script>

<style lang="scss" scoped>
.SetmealViewLayout {
  width: 100%;

}
</style>
