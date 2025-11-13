<template>
  <div class="AddSetmealViewLayout">
    <el-form ref="formRef" :model="form" label-width="auto" style="max-width: 600px">
      <el-form-item label="Activity name" prop="name">
        <el-input v-model="input" placeholder="请输入套餐名称" />
      </el-form-item>
      <el-form-item label="Activity zone" prop="zone">
        <el-input v-model="input" placeholder="请输入套餐分类" />
      </el-form-item>
      <el-form-item label="Activity time" prop="time">
        <el-input v-model="input" placeholder="请输入套餐价格" />
      </el-form-item>
      <el-form-item label="Activity time" prop="time">
        <el-button type='warning'>+添加菜品</el-button>
      </el-form-item>
      <el-form-item label="Activity time" prop="time">
        套餐图片
        图片大小不超过2m
        仅能上传png jpeg jpg类型图片
        建议上传200*200或300*300尺寸的图片
      </el-form-item>
      <el-form-item label="Activity time" prop="time">
        <el-input>
          套餐描述
        </el-input>
      </el-form-item>
      <el-form-item label="Activity time" prop="time">C</el-form-item>
    </el-form>

    <div>
      <el-button-group>
          <el-button type="primary">取消</el-button>
          <el-button type="primary" >保存</el-button>
          <el-button type="primary">保存并继续添加</el-button>
      </el-button-group>
    </div>
  </div>
</template>

<script lang="js" setup>

</script>

<style lang="scss" scoped>
.AddSetmealViewLayout{

}
</style>
