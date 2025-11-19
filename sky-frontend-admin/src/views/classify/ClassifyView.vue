<template>
  <div class="ClassifyViewLayout publicBackgroundStyle">
    <div class="header">
      <MySearchHeaderComponent>
        <template #left>
          <div class="item">
            <div class="left">
              <span>分类名称:</span>
            </div>
            <div class="right">
              <el-input v-model="input" placeholder="请填写分类名称" class="classify-el-input" />
            </div>
          </div>
          <div class="item">
            <div class="left"> <span>分类类型:</span> </div>
            <div class="right">
              <el-select v-model="value" placeholder="请选择" class="setmeal-el-select">
                <el-option v-for="item in options" :key="item.value" :label="item.value" :value="item.value" />
              </el-select>
            </div>
          </div>
          <!-- <div class="item">
            <div class="left"><span>售卖状态:</span> </div>
            <div class="right">
              <el-select v-model="value" placeholder="请选择" class="setmeal-el-select">
                <el-option v-for="item in options" :key="item.value" :label="item.value" :value="item.value" />
              </el-select>
            </div>
          </div> -->
          <div class="item">
            <div class="right">
              <MyButtonComponent black>
                <el-button @click="console.log(value)">查询</el-button>
              </MyButtonComponent>
            </div>
          </div>
        </template>

        <template #right>
          <MyButtonComponent black>
            <el-button type="default" @click="() => {
              router.push({
                path: '/classify/add',
                replace: true,
                query: { type: 1 }
              })
            }">+ 新建菜品分类</el-button>
          </MyButtonComponent>

          <MyButtonComponent yellow>
            <el-button type="default" @click="() => {
              router.push({
                path: '/classify/add',
                replace: true,
                query: { type: 2 }
              })
            }">+ 新建套餐分类</el-button>
          </MyButtonComponent>
        </template>
      </MySearchHeaderComponent>
    </div>

    <div class="main">
      <!-- 表格 -->
      <div class="table">
        <el-table :data="tableData" style="width: 100%">
          <el-table-column type="selection" width="55" align="center" />
          <el-table-column prop="classifyName" label="分类名称" width="100" align="center" />
          <el-table-column prop="classifyType" label="分类类型" width="120" align="center" />
          <el-table-column prop="sort" label="排序" width="120" align="center" />
          <el-table-column prop="status" label="状态" align="center" />
          <el-table-column prop="lastOperationTime" label="操作时间" align="center" />
          <el-table-column prop="opration" label="操作" align="center">
            <template #default="scope">
              <div style="display: flex; justify-content: center; align-items: center;">
                <MyButtonComponent blue>
                  <el-button size="small" type="primary" @click="handleEdit(scope.$index, scope.row)">
                    修改
                  </el-button>
                </MyButtonComponent>
                <MyButtonComponent red>
                  <el-button size="small" type="danger" @click="handleDelete(scope.$index, scope.row)">
                    删除
                  </el-button>
                </MyButtonComponent>
                <MyButtonComponent red>
                  <el-button size="small" type="danger" @click="handleDelete(scope.$index, scope.row)">
                    禁用
                  </el-button>
                </MyButtonComponent>
              </div>
            </template>
          </el-table-column>
        </el-table>
      </div>
      <!-- 分页 -->
      <div class="pagination">
        <MyPaginationComponent>
          <el-pagination v-model:current-page="currentPage4" v-model:page-size="pageSize4"
            :page-sizes="[100, 200, 300, 400]" :size="size" :disabled="disabled" :background="background"
            layout="total, sizes, prev, pager, next, jumper" :total="400" @size-change="handleSizeChange"
            @current-change="handleCurrentChange" />
        </MyPaginationComponent>
      </div>
    </div>
  </div>
</template>

<script setup>
import MyButtonComponent from '@/components/public-components/MyButtonComponent.vue';
import MySearchHeaderComponent from '@/components/public-components/MySearchHeaderComponent.vue';
import MyPaginationComponent from '@/components/public-components/MyPaginationComponent.vue';
import { ref } from 'vue';
import router from '@/router';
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
const tableData = ref([
  {
    id: 19897987,
    setmealName: '超值套餐1',
    imgUrl: 'https://ts3.tc.mm.bing.net/th/id/OIP-C.G_yfHiP_RTNUcIrEn4IAugHaE7?w=310&h=198&c=7&rs=1&bgcl=fffffe&r=0&o=6&cb=ucfimgc1&dpr=1.5&pid=23.1',
    classify: '川菜',
    price: 99,
    status: "已起售",
    lastOperationTime: "2025-11-11",
  }
]);
</script>

<style lang="scss" scoped>
.DishViewLayout {
  width: 100%;

  .header {}

  .main {
    .table {}
  }
}
</style>
