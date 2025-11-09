<template>
  <div class="header">
    <div class="meta">
      <el-text type="primary" class="title">{{ title }}</el-text>
      <el-text type="info" class="date" v-if="isNeedDateTitle">2025.02.24</el-text>
    </div>
    <div class="link">
      <el-link type="info" href="" target="_blank">
        {{ linkTitle }}
        <el-icon>
          <ArrowRight />
        </el-icon>
      </el-link>
    </div>
  </div>
</template>

<script lang="js" setup>
defineProps({
  title: {
    type: String,
    default: "请输入标题"
  },
  linkTitle: {
    type: String,
    default: "请输入链接文字"
  },
  isNeedDateTitle: {
    type: Boolean,
    default: false
  }
})
</script>

<style lang="scss" scoped>
.header {
  width: 100%;
  height: 40px;
  // border: 1px rgb(214, 214, 148) solid;
  display: flex;
  flex-wrap: nowrap;
  justify-content: space-between;
  align-items: center;

  .meta {
    display: flex;
    justify-content: center;
    align-items: center;
    padding-left: 15px;
    padding-top: 15px;

    .title {
      color: black;
      font-size: large;
      font-weight: bold;
      margin-right: 6px;
    }

    .date {}
  }

  .link {
    padding-top: 15px;
    padding-right: 15px;
  }
}
</style>
