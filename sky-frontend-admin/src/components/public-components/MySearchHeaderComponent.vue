<template>
  <div class="MySearchHeaderComponentLayout">
    <el-row :gutter="0" justify="space-between" align="middle">
      <!-- 左侧 -->
      <el-col :span="18" class="left">
        <!-- <div>
            <span>订单号:</span>
            <el-input v-model="input" placeholder="请填写订单号" />
          </div>
          <div>
            <span>手机号:</span>
            <el-input v-model="input" placeholder="请填写手机号" />
          </div>
          <div>
            <span>下单时间:</span>
            <el-date-picker v-model="value2" type="daterange" unlink-panels range-separator="至" start-placeholder="开始日期"
              end-placeholder="结束日期" :shortcuts="shortcuts" size="default" />
          </div>
          <div><el-button>查询</el-button></div> -->
        <slot name="left"></slot>
      </el-col>

      <!-- 右侧 -->
      <el-col :span="24 - 18" class="right">
        <slot name="right"></slot>
      </el-col>
    </el-row>
  </div>
</template>

<script setup>

</script>

<style lang="scss" scoped>
.MySearchHeaderComponentLayout {
  padding-top: 20px;
  padding-bottom: 20px;

  .left {
    width: 100%;
    height: 100%;
    display: flex;

    padding-left: 20px;
    flex-wrap: nowrap;
    justify-content: flex-start;
    align-items: center;


    :deep(.item) {
      flex: 4;
      height: 100%;
      display: flex;
      flex-wrap: nowrap;
      justify-content: flex-start;
      align-items: center;
      padding-right: 5px;

      .left {
        min-width: fit-content;
        font-size: small;
        padding-right: 5px;
        // flex:1;
      }

      .right {
        flex-basis: 200px;

        .orderview-el-input {
          width: 100%;
        }

        .orderview-el-date-picker {
          width: 100%;

        }

        .setmeal-el-input {
          width: 100%;
        }

        .setmeal-el-select {
          width: 100%;
        }
      }

      // :deep(.item:last-child) {
      //   padding-left: 5px;
      // }
    }

    :deep(.item:last-child) {
      flex: 1;
      padding: 0;
    }
  }

  .right {
    display: flex;
    flex-wrap: nowrap;
    justify-content: flex-end;
    align-items: center;
    padding-right: 20px;
  }
}
</style>
