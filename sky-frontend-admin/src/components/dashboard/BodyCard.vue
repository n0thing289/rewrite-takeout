<template>
  <div class="body">
    <div class="row">
      <slot></slot>
    </div>
  </div>
</template>

<script lang="js" setup>

</script>

<style lang="scss" scoped>
.body {
  width: 100%;
  display: flex;
  justify-content: center;

  .row {
    width: calc(100% - 30px);
    display: flex;
    justify-content: space-between;
    column-gap: 10px;
  }
}
</style>
