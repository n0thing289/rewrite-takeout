<template>
  <div class="AddEmployeeViewLayout">
    <el-form ref="formRef" :model="employeeFormData" label-width="auto">
      <el-form-item label="姓名" prop="name">
        <el-input v-model="employeeFormData.name" placeholder="请输入姓名" />
      </el-form-item>
      <el-form-item label="账号名" prop="username">
        <el-input v-model="employeeFormData.username" placeholder="请输入账号名" />
      </el-form-item>
      <el-form-item label="密码" prop="password" type="password" show-password>
        <el-input v-model="employeeFormData.password" placeholder="请输入密码" />
      </el-form-item>
      <el-form-item label="手机" prop="phone">
        <el-input v-model="employeeFormData.phone" placeholder="请输入手机" />
      </el-form-item>
      <el-form-item label="性别" prop="sex">
        <el-select v-model="employeeFormData.sex" placeholder="请选择性别">
          <el-option label="男" :value="0" />
          <el-option label="女" :value="1" />
        </el-select>
      </el-form-item>
      <el-form-item label="身份证" prop="id_number">
        <el-input v-model="employeeFormData.id_number" placeholder="请输入身份证" />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select v-model="employeeFormData.status" placeholder="请选择状态">
          <el-option label="启用" :value="1" />
          <el-option label="禁用" :value="0" />
        </el-select>
      </el-form-item>
    </el-form>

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
import { ref } from 'vue';

const employeeFormData = ref({});
employeeFormData.value.status = 1;
</script>

<style lang="scss" scoped>
.AddEmployeeViewLayout {
  .el-form {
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
