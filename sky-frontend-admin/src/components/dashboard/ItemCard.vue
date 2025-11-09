<template>
  <div class="item public" v-if="!isBtn" :class="isVertical ? 'verticalStyle' : ''">
    <div class="left">
      <!-- icon -->
      <slot name="icon"></slot>
      <!-- 标题 -->
      <text>{{ title }}</text>
    </div>
    <!-- 展示的内容 -->
    <text class="right">{{ content }}</text>
  </div>

  <div class="addDishBtn public" v-else>
    <el-icon>
      <CirclePlus />
    </el-icon>
    <span>{{ title }}</span>
  </div>
</template>

<script lang="js" setup>
defineProps({
  title: {
    type: String,
    default: "输入标题"
  },
  content: {
    type: String,
    default: 'default_str'
  },
  isBtn: {
    type: Boolean,
    default: false
  },
  isVertical: {
    type: Boolean,
    default: false
  }
});
</script>

<style lang="scss" scoped>
.public {
  width: 200px;
  min-height: 60px;
  margin-top: 8px;
  margin-bottom: 10px;
}

//item与边框的左间距
$item-default-space: 10px;
$item-content-left-space: 10px;
$item-left-PaddingLeft-space: 10px;
$item-right-PaddingLeft-space: 10px;
$verticalStyle-left-text-PaddingLeft-space: 10px;//第一栏的文字和子项左侧的间距
.item {
  background-color: rgb(238, 209, 134);
  display: flex;
  justify-content: space-between;
  align-items: center;
  border-radius: 10px;
  flex: 2; //均分宽度

  .left {
    display: flex;
    // justify-content: flex-start;
    align-items: center;
    color: black;
    padding-left: $item-left-PaddingLeft-space;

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
    padding-right: $item-right-PaddingLeft-space;
  }
}

.addDishBtn {
  background-color: yellowgreen;
  border-radius: 10px;
  flex: 1;
  display: flex;
  flex-direction: column;
  justify-content: center;
  align-items: center;

  .el-icon {
    font-size: larger;
  }

  span {
    font-size: small;
  }
}

.verticalStyle {
  flex-direction: column;
  align-items: flex-start;

  .left {
    padding-top: 10px;
    padding-left: $verticalStyle-left-text-PaddingLeft-space;
    font-size: medium;

    // text {

    // }
  }

  .right {
    padding-top: 10px;
    padding-left: $verticalStyle-left-text-PaddingLeft-space;
    padding-bottom: 10px;
    font-size: x-large;
    font-weight: bold;
  }
}
</style>
