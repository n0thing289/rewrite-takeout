<template>
  <div class="AddClassifyViewLayout">
    <div><!-- 菜品/套餐分类-->
      <el-form ref="formRef" :model="classifyFormData" label-width="auto">
        <el-form-item label="分类名称" prop="name">
          <el-input v-model="classifyFormData.name" placeholder="请输入分类名称" />
        </el-form-item>
        <el-form-item label="分类类别" prop="type">
          <el-select v-model="classifyFormData.type" placeholder="请选择类别">
            <el-option label="菜品分类" :value="1" />
            <el-option label="套餐分类" :value="2" />
          </el-select>
        </el-form-item>
        <el-form-item label="排序优先级" prop="sort">
          <el-input v-model="classifyFormData.sort" placeholder="排序优先级" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="classifyFormData.status" placeholder="请选择状态">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
      </el-form>
    </div>

    <el-button-group class="footer">
      <el-button type="default">取消</el-button>
      <MyButtonComponent black>
        <el-button>保存</el-button>
      </MyButtonComponent>
      <MyButtonComponent yellow>
        <el-button type="primary" @click="() => {
          console.log(form);
        }">保存并继续添加</el-button>
      </MyButtonComponent>
    </el-button-group>
  </div>
</template>

<script lang="js" setup>
import { onBeforeMount, ref } from 'vue';
import { useRoute } from 'vue-router';

const type = ref(0);

const classifyFormData = ref({
  status: 1,
});

onBeforeMount(() => {
  // console.log(useRoute().query);
  type.value = Number.parseInt(useRoute().query.type);
  classifyFormData.value.type = type.value;
})
</script>

<style lang="scss" scoped>
.AddClassifyViewLayout{
  .el-form{
    width: 800px;
    margin: 50px auto 50px;
  }
    .footer {
      display: flex;
      justify-content: center;
      align-items: center;
      column-gap: 10px;
    }
}
</style>
