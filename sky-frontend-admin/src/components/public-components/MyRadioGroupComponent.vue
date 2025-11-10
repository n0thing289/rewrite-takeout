<template>
  <!-- 头栏 -->
  <div class="MyRadioComponentLayout">
    <el-row :gutter="0" align="middle" justify="space-between">
      <el-col :span="12" class="left">
        <!-- <el-radio-group v-model="value" @change="(e) => { value = e; }">
            <el-radio-button label="全部订单" :value="0"></el-radio-button>
            <el-radio-button label="待接单" :value="1"></el-radio-button>
            <el-radio-button label="待派送" :value="2"></el-radio-button>
            <el-radio-button label="派送中" :value="3"></el-radio-button>
            <el-radio-button label="已完成" :value="4"></el-radio-button>
            <el-radio-button label="已取消" :value="5"></el-radio-button>
          </el-radio-group> -->
        <slot name="left"></slot>
      </el-col>
      <!-- 右侧 -->
      <el-col :span="12" class="right">
        <slot name="right"></slot>
      </el-col>
    </el-row>
  </div>

</template>

<script lang="js" setup>

</script>

<style lang="scss" scoped>
.MyRadioComponentLayout {

  width: 100%;
  height: 50px;

  .el-row {
    height: 100%;

    .left {
      height: 100%;
      display: flex;
      justify-content: flex-start;
      align-items: center;

      .el-text {
        width: fit-content;
        padding-left: 10px;
        white-space: nowrap;
        flex: 1;
      }

      :deep(.el-radio-group) {
        flex: 1;
        height: 100%;
        width: 100%;
        display: flex;
        justify-content: space-between;
        flex-wrap: wrap;
      }

      :deep(.el-radio-button) {
        flex: 1;
        height: 100%;
      }

      :deep(.el-radio-button__inner) {
        width: 100%;
        height: 100%;
        display: flex;
        justify-content: center;
        align-items: center;
        // color: yellowgreen;
      }
    }

    .right {
      display: flex;
      flex-direction: row-reverse;
    }
  }

}
</style>
