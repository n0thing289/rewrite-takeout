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
              <div style="display: flex;justify-content: center;align-items: center;">
                <MyButtonComponent red>
                  <el-button size="small" type="danger" @click="handleEdit(scope.$index, scope.row)">
                    取消
                  </el-button>
                </MyButtonComponent>
                <MyButtonComponent blue>
                  <el-button size="small" type="primary" @click="handleInspect(scope.$index, scope.row)">
                    查看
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

      <!-- 对话框 -->
      <el-dialog v-model="dialogVisible" title="订单信息" width="800" :before-close="handleClose" class="dialog">
        <div class="body">
          <el-row :gutter="0" justify="space-between" class="row1">
            <el-col :span="12">
              <div class="left">
                <span>订单号: </span>
                <span>173973987937</span>
                <span>
                  <el-button disabled type="primary" size="small" round>待派送</el-button>
                </span>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="right">
                <span>下单时间: </span>
                <span>2025-11-13 8:00</span>
              </div>
            </el-col>
          </el-row>
          <el-divider />
          <el-row :gutter="0" class="row2">
            <el-col :span="12">
              <div class="left">
                <div> <span>用户名: </span> <span>盼盼1号</span></div>
                <div> <span>预计送达时间: </span> <span>2025-02-24 11:21</span></div>
                <div> <span>地址: </span> <span>高明区广东职业技术学院</span> </div>
              </div>
            </el-col>
            <el-col :span="12">
              <div class="right">
                <div><span>手机号: </span> <span>18911011011</span></div>
              </div>
            </el-col>
          </el-row>
          <el-row class="row3">
            <el-col :span="24" class="line">
              <el-button type="warning" size="small" disabled style="color: black;margin-left: 10px;">备注</el-button>
              <span>备注内容备注内容备注内容备注内容备注内容</span>
            </el-col>
          </el-row>
          <el-row :gutter="0" class="row4">
            <el-col :span="4">
              <div class="left">
                <span>菜品</span>
              </div>
            </el-col>
            <el-col :span="20">
              <div class="right">
                <div class="item"><span>翘嘴2斤x1</span> <span>$9.9</span></div>
                <div class="item"><span>清炒西兰花x1</span> <span>$9.9</span></div>
                <div class="item"><span>王老吉x3</span> <span>$9.9</span></div>
                <div class="item"><span>鸡蛋汤</span> <span>$9.9</span></div>
                <div class="item"><span>雪花啤酒x3</span> <span>$9.9</span></div>
                <div class="item"><span>跺脚鱼头x3</span> <span>$9.9</span></div>
              </div>
              <span class="dishsmallcount">菜品小计: <span class="count">$999</span></span>
            </el-col>
          </el-row>
          <el-divider />
          <el-row :gutter="0" class="row5">
            <el-col :span="4">
              <div class="left">
                <span>费用</span>
              </div>

            </el-col>
            <el-col :span="20">
              <div class="right">
                <div class="item"> <span>菜品小计: </span><span>$999</span></div>
                <div class="item"> <span>派送费: </span> <span>$9</span></div>
                <div class="item"> <span>打包费:</span> <span>$9</span></div>
                <div class="item"> <span>合计: </span> <span>$999</span></div>
                <div class="item"> <span>支付渠道: </span> <span>微信支付</span></div>
                <div class="item"> <span>支付时间: </span> <span>2025-11-13 12:00</span></div>
              </div>
            </el-col>
          </el-row>
        </div>
        <template #footer>
          <div class="dialog-footer">
            <el-button @click="dialogVisible = false">Cancel</el-button>
            <el-button type="primary" @click="dialogVisible = false">
              Confirm
            </el-button>
          </div>
        </template>
      </el-dialog>
    </div>
  </div>

</template>

<script setup>
import { ref } from 'vue';
import MyHeaderComponent from '@/components/public-components/MyRadioGroupComponent.vue';
import MySearchHeaderComponent from '@/components/public-components/MySearchHeaderComponent.vue';
import MyPaginationComponent from '@/components/public-components/MyPaginationComponent.vue';
import MyButtonComponent from '@/components/public-components/MyButtonComponent.vue';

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
const dialogVisible = ref(false);
const handleInspect = (index, row) => {
  console.log(index, row);
  dialogVisible.value = !dialogVisible.value;
}
</script>

<style lang="scss" scoped>
.OrderViewLayout {
  .main {

    .table {
      padding-top: 10px;

    }
  }

  .dialog {


    .body {
      padding: 20px;
      background-color: rgb(250, 250, 250);

      .el-button {
        background-color: var(--el-button-bg-color);
        cursor: default;

      }

      .row1 {
        .left {
          display: flex;
          justify-content: flex-start;
          align-items: center;
          column-gap: 15px;

        }

        .right {
          display: flex;
          justify-content: flex-end;
          align-items: center;
          column-gap: 15px;
        }
      }

      .row2 {
        .left {
          display: flex;
          flex-direction: column;
          row-gap: 5px;

          div {
            display: flex;
            justify-content: space-between;
            align-items: center;

            span:first-child {
              font-weight: bold;
            }

            span:last-child {
              padding-right: 50px;
            }
          }
        }

        .right {
          div {
            display: flex;
            justify-content: space-between;
            align-items: center;

            span:first-child {
              font-weight: bold;
            }

            span:last-child {
              padding-right: 50px;
            }
          }
        }
      }

      .row3 {
        margin: 10px 0 10px;
        padding: 10px 0 10px;
        border: 1px rgba(248, 245, 224, 1) solid;
        background-color: rgba(255, 251, 241, 1);

        .line {
          display: flex;
          column-gap: 20px;
        }
      }

      .row4 {
        .left {}

        .right {
          display: flex;
          flex-wrap: wrap;
          justify-content: space-between;
          row-gap: 10px;

          .item {
            flex-basis: calc(100% / 2); //每个item得到父元素容器的宽度的一般
            display: flex;
            justify-content: space-between;
            align-items: center;

            span:last-child {
              padding-right: 100px;
            }
          }
        }

        .dishsmallcount {
          display: block;
          padding-top: 20px;
          // font-size: ;
          font-weight: bolder;

          .count {
            font-weight: normal;
            color: red;
          }
        }
      }

      .row5 {
        @extend .row4;
      }
    }

  }
}
</style>
