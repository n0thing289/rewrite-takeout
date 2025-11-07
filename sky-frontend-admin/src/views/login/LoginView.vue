<template>
  <div class="layout">
    <div class="container">
      <!-- 左侧 -->
      <div class="aside">
        <el-image
          src="src\assets\login\login-l.png"
          lazy
          loading="lazy"
          fit="fill"
          class="img"
        ></el-image>
      </div>
      <!-- 右侧 -->
      <div class="main">
        <div class="main-header">
          <el-image
            src="src\assets\login\icon_logo.png"
            lazy
            loading="lazy"
            fit="fill"
            class="img"
          ></el-image>
        </div>

        <div class="main-input">
          <el-input placeholder="请输入账号" v-model="username">
            <template #prefix>
              <el-icon>
                <User />
              </el-icon>
            </template>
          </el-input>
          <el-input placeholder="请输入密码" v-model="password" show-password>
            <template #prefix>
              <el-icon>
                <Lock />
              </el-icon>
            </template>
          </el-input>
        </div>

        <!-- 登陆按钮 -->
        <el-button class="main-button" type="" @click="login">登陆</el-button>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const username = ref('admin')
const password = ref('admin')
const login = () => {
  console.log('login >>>', 'username=' + username.value + '&password=' + password.value)
  //假装登陆
  localStorage.setItem('user_account', JSON.stringify({
    username:username.value,
    password:password.value}));
  router.push('/dashboard')
}
</script>

<style lang="scss" scoped>
.layout {
  height: 100vh;
  width: 100vw;
  display: flex;
  justify-content: center;
  align-items: center;
  background-color: rgba(50, 50, 50, 1);

  .container {
    height: 500px;
    width: 1000px;
    display: flex;
    flex-wrap: nowrap;
    border-radius: 20px;
    overflow: hidden;

    .aside {
      height: 100%;
      width: 60%;

      .img {
        width: 100%;
        height: 100%;
      }
    }

    .main {
      height: 100%;
      width: 40%;
      display: flex;
      flex-direction: column;
      justify-content: center;
      align-items: center;
      background-color: white;

      .main-header {
        .img {
          // width: 100px;
          // height: 50px;
        }
      }

      .main-input {
        height: fit-content;
        width: 300px;

        .el-input {
          margin-top: 30px;
        }
      }

      .main-button {
        height: fit-content;
        width: 250px;
        margin-top: 30px;
      }
    }
  }
}
</style>
