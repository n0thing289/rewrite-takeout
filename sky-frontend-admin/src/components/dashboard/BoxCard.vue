<template>
  <div class="box">
    <slot></slot>
  </div>
</template>

<script lang="js" setup>

</script>

<style lang="scss" scoped>
.box{
  // border: 1px red solid;
  background-color: rgb(255, 255, 255);
  /* x 偏移量 | y 偏移量 | 阴影模糊半径 | 阴影扩散半径 | 阴影颜色 */
  box-shadow: 0px 0px 20px 1px rgba(0, 0, 0, 0.2);
}
</style>
