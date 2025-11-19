<template>
  <div class="EmployeeViewLayout publicBackgroundStyle">
    <!-- 当前页面头部 -->
    <div class="header">
      <MySearchHeaderComponent>
        <template #left>
          <div class="item">
            <div class="left">
              <span>员工姓名:</span>
            </div>
            <div class="right">
              <el-input v-model="input" placeholder="请输入员工形名" class="employee-el-input" />
            </div>
            <MyButtonComponent black>
              <el-button @click="console.log(value)">查询</el-button>
            </MyButtonComponent>
          </div>
        </template>

        <template #right>
          <MyButtonComponent yellow>
            <el-button @click="()=>{
              router.push({path:'/employee/add', replace:true})
            }">+ 添加员工</el-button>
          </MyButtonComponent>
        </template>
      </MySearchHeaderComponent>
    </div>
    <!-- 表格主体 -->
    <div class="main">
      <!-- 表格 -->
      <div class="table">
        <el-table :data="tableData" style="width: 100%">
          <el-table-column type="selection" width="55" align="center" />
          <el-table-column prop="employeeName" label="员工形名" width="100" align="center" />
          <el-table-column prop="account" label="账号" width="120" align="center" />
          <el-table-column prop="phone" label="手机号" width="120" align="center" />
          <el-table-column prop="status" label="账号状态" width="120" align="center" />
          <el-table-column prop="lastOperationTime" label="最后操作时间" align="center" />
          <el-table-column prop="opration" label="操作" align="center">
            <template #default="scope">
              <div style="display: flex; justify-content: center; align-items: center;">
                <MyButtonComponent blue>
                  <el-button size="small" type="primary" @click="handleEdit(scope.$index, scope.row)">
                    修改
                  </el-button>
                </MyButtonComponent>
                <MyButtonComponent :blue="!isDisable ? true : false" :red="isDisable ? true : false">
                  <el-button size="small" type="danger" @click="handleDelete(scope.$index, scope.row)">
                    {{ isDisable ? '禁用' : '启用' }}
                  </el-button>
                </MyButtonComponent>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>
    </div>
  </div>
</template>

<script setup>
import MySearchHeaderComponent from '@/components/public-components/MySearchHeaderComponent.vue';
import MyButtonComponent from '@/components/public-components/MyButtonComponent.vue';
import { ref } from 'vue';
import router from '@/router';
const tableData = ref([
  {
    id: 19897987,
    employeeName: '王小明',
    account: 'admin',
    phone: '110',
    status: '启用中',
    lastOperationTime: "2025-11-11",
  }
]);
const isDisable = ref(false);
</script>

<style lang="scss" scoped>
.EmployeeViewLayout {}
</style>
