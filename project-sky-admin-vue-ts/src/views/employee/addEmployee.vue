<template>
  <div class="addBrand-container">
    <div class="container">
      <el-form :model="ruleForm" :rules="rules" ref="ruleForm" label-width="180px">
        <el-form-item label="账号" prop="username">
          <el-input v-model="ruleForm.username"></el-input>
        </el-form-item>
        <el-form-item label="员工姓名" prop="name">
          <el-input v-model="ruleForm.name"></el-input>
        </el-form-item>
        <el-form-item label="手机号" prop="phone">
          <el-input v-model="ruleForm.phone"></el-input>
        </el-form-item>
        <el-form-item label="性别" prop="sex">
          <el-radio v-model="ruleForm.sex" label="1">男</el-radio>
          <el-radio v-model="ruleForm.sex" label="2">女</el-radio>
        </el-form-item>
        <el-form-item label="身份证号" prop="idNumber">
          <el-input v-model="ruleForm.idNumber"></el-input>
        </el-form-item>
        <div class="subBox">
          <el-button type="primary" @click="submitForm('ruleForm', false)">保存</el-button>
          <el-button v-if="this.optType === 'add'" type="primary" @click="submitForm('ruleForm', true)">保存并继续添加员工
          </el-button>
          <el-button @click="() => this.$router.push('/employee')">返回</el-button>
        </div>
      </el-form>
    </div>
  </div>
</template>

<script lang="ts">
import { addEmp, getEmp, editEmp } from '@/api/employee'
import { red } from 'color-name'
export default {
  data() {
    return {
      ruleForm: {
        username: '',
        name: '',
        phone: '',
        sex: 1,
        idNumber: '',
      },
      rules: {
        username: [
          { required: true, message: '请输入账号', trigger: 'blur' },
          { min: 3, max: 5, message: '长度在3到5个字之间' }
        ],
        name: [
          { required: true, message: '请输入账号', trigger: 'blur' },
          { min: 3, max: 5, message: '长度在3到5个字之间' }
        ],
        phone: [
          {
            required: true, message: '请输入手机号', trigger: 'blur', validator: (rule, phone, callback) => {
              if (phone === '' || !(/^1(3|4|5|6|7|8)\d{9}$/.test(phone))) {
                callback(new Error('请输入正确的手机号!'))
              } else {
                callback()
              }
            }
          },
        ],
        idNumber: [
          {
            required: true, message: '请输入身份证号', trigger: 'blur', validator: (rule, phone, callback) => {
              if (phone === '' || !(/(^\d{15}$)|(^\d{18}$)|(^\d{17}(x|X)$)/.test(phone))) {
                callback(new Error('请输入正确的身份证号!'))
              } else {
                callback()
              }
            }
          },
        ]
      },
      optType: '',
    }
  },
  methods: {
    submitForm(formName, isContinue) {
      //校验
      this.$refs.ruleForm.validate(validated => {
        //
        if (validated) {
          if (this.optType === 'add') addEmp(this.ruleForm).then(res => {
            if (res.data.code = 1) {
              this.$message.success('员工添加成功')
              if (isContinue) {
                this.ruleForm = {
                  username: '',
                  name: '',
                  phone: '',
                  sex: 1,
                  idNumber: '',
                }
              } else {
                this.$router.push('/employee')
              }
            } else {
              this.$message.error(res.data.msg)
            }
          })

          if (this.optType === 'update') editEmp(this.ruleForm, res => {
            if (res.data.code == 1) {
              this.$message.success = '员工信息修改成功'
              this.$router.push('/employee')
            }
          }, err => { })
        }
      })
    }
  },
  created() {
    this.optType = this.$route.query.id ? 'update' : 'add'
    if (this.optType === 'update') {
      getEmp({ id: this.$route.query.id }, res => {
        if (res.data.code === 1) this.ruleForm = res.data.data
      }, err => { })
    }
  }
}
</script>

<style lang="scss" scoped>
.addBrand {
  &-container {
    margin: 30px;
    margin-top: 30px;

    .HeadLable {
      background-color: transparent;
      margin-bottom: 0px;
      padding-left: 0px;
    }

    .container {
      position: relative;
      z-index: 1;
      background: #fff;
      padding: 30px;
      border-radius: 4px;

      // min-height: 500px;
      .subBox {
        padding-top: 30px;
        text-align: center;
        border-top: solid 1px $gray-5;
      }
    }

    .idNumber {
      margin-bottom: 39px;
    }

    .el-form-item {
      margin-bottom: 29px;
    }

    .el-input {
      width: 293px;
    }
  }
}
</style>
