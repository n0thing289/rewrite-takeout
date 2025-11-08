<template>
  <div class="item">
    <div class="left">
      <!-- icon -->
      <slot name="icon"></slot>
      <!-- 标题 -->
      <text>{{ title }}</text>
    </div>
    <!-- 展示的内容 -->
    <text class="right">{{ content }}</text>
  </div>
</template>

<script lang="js" setup>
defineProps({
  title: {
    type: String,
    default: "输入标题"
  },
  content: {
    type: Number,
    default: 0
  }
});
</script>

<style lang="scss" scoped>
.item {
  width: 200px;
  height: 60px;
  background-color: rgb(238, 209, 134);
  display: flex;
  justify-content: space-between;
  align-items: center;

  margin-top: 8px;
  margin-bottom: 10px;

  border-radius: 10px;

  .left {
    display: flex;
    // justify-content: flex-start;
    align-items: center;
    color: black;
    padding-left: 5px;

    .el-icon {
      font-size: x-large;
    }

    text {
      font-size: medium;
    }
  }

  .right {
    font-size: x-large;
    font-weight: bold;
    padding-right: 7px;
  }
}
</style>
