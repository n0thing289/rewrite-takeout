<template>
  <div class="MyBlackButtonComponentLayout">
    <div v-if="black" class="black">
      <slot></slot>
    </div>

    <div v-else-if="yellow" class="yellow">
      <slot></slot>
    </div>

    <div v-else-if="red" class="red">
      <slot></slot>
    </div>

    <div v-else-if="blue" class="blue">
      <slot></slot>
    </div>

    <div v-else>
      <slot></slot>
    </div>
  </div>
</template>

<script lang="js" setup>
defineProps({
  black: {
    type: Boolean,
    default: false,
  },
  yellow: {
    type: Boolean,
    default: false,
  },
  red: {
    type: Boolean,
    default: false,
  },
  blue: {
    type: Boolean,
    default: false,
  }
})
</script>

<style lang="scss" scoped>
.MyBlackButtonComponentLayout {
  .black {
    :deep(.el-button) {
      color: white;
      background-color: black;
      border-color: black;
    }

    :deep(.el-button:hover) {
      color: black;
      background-color: white;
      border-color: #dfdfdf;
    }
  }

  .yellow {
    :deep(.el-button) {
      color: black;
      background-color: rgba(246, 193, 8, 1);
      border-color: rgba(246, 193, 8, 1);
    }

    :deep(.el-button:hover) {
      color: rgba(246, 193, 8, 1);
      background-color: black;
      border-color: #dfdfdf;
    }
  }

  .red {
    :deep(.el-button) {
      color: rgb(255, 78, 78);
      background-color: rgba(246, 193, 8, 0);
      border-color: rgba(246, 193, 8, 0);
    }

    :deep(.el-button:hover) {
      color: white;
      background-color: rgb(255, 78, 78);
      border-color: rgb(255, 78, 78);
    }
  }

  .blue {
    :deep(.el-button) {
      color: rgb(64, 158, 255);
      background-color: rgba(246, 193, 8, 0);
      border-color: rgba(246, 193, 8, 0);
    }

    :deep(.el-button:hover) {
      color: white;
      background-color: rgb(64, 158, 255);
      border-color: rgb(64, 158, 255);
    }
  }
}
</style>
