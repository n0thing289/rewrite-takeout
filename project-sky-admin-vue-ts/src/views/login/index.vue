<template>
  <div class="login-page">
    <div class="ambient ambient-one" />
    <div class="ambient ambient-two" />
    <main class="login-shell">
      <section class="brand-stage">
        <img
          class="brand-lockup"
          src="@/assets/brand/lockup-light.svg"
          alt="食序商家经营台"
        />
        <div class="stage-copy">
          <p class="stage-eyebrow">
            <span />
            MERCHANT WORKSPACE
          </p>
          <h1>把好味道<br /><em>经营成好生意</em></h1>
          <p class="stage-description">
            订单、菜品、员工与经营数据，一站打理。
          </p>
        </div>
        <img
          class="merchant-scene"
          src="@/assets/brand/merchant-scene.svg"
          alt="温暖的餐馆经营场景插画"
        />
      </section>

      <section class="login-panel">
        <div class="login-form-wrap">
          <p class="form-eyebrow">WELCOME BACK</p>
          <h2>登录商家经营台</h2>
          <p class="form-subtitle">欢迎回来，继续把今天的生意照顾好。</p>

          <el-form
            ref="loginForm"
            class="login-form"
            :model="loginForm"
            :rules="loginRules"
            @submit.native.prevent
          >
            <div class="field">
              <label>商家账号</label>
              <el-form-item prop="username">
                <el-input
                  v-model="loginForm.username"
                  type="text"
                  auto-complete="off"
                  placeholder="请输入商家账号"
                  prefix-icon="el-icon-user"
                />
              </el-form-item>
            </div>
            <div class="field">
              <label>登录密码</label>
              <el-form-item prop="password">
                <el-input
                  v-model="loginForm.password"
                  type="password"
                  placeholder="请输入登录密码"
                  prefix-icon="el-icon-lock"
                  @keyup.enter.native="handleLogin"
                />
              </el-form-item>
            </div>
            <el-form-item class="submit-item">
              <el-button
                :loading="loading"
                class="login-btn"
                type="primary"
                native-type="submit"
                @click.native.prevent="handleLogin"
              >
                <span v-if="!loading">进入经营台</span>
                <span v-else>正在登录...</span>
                <i v-if="!loading" class="el-icon-right" />
              </el-button>
            </el-form-item>
          </el-form>

          <div class="login-footer">
            <span class="security-dot" />
            <span>商家专属入口</span>
            <i />
            <span>安全加密登录</span>
          </div>
        </div>
      </section>
    </main>
  </div>
</template>

<script lang="ts">
import { Component, Vue, Watch } from 'vue-property-decorator'
import { Route } from 'vue-router'
import { Form as ElForm } from 'element-ui'
import { UserModule } from '@/store/modules/user'

@Component({
  name: 'Login',
})
export default class extends Vue {
  private validateUsername = (rule: any, value: string, callback: Function) => {
    if (!value) {
      callback(new Error('请输入商家账号'))
    } else {
      callback()
    }
  }
  private validatePassword = (rule: any, value: string, callback: Function) => {
    if (value.length < 6) {
      callback(new Error('密码必须在6位以上'))
    } else {
      callback()
    }
  }
  private loginForm = {
    username: 'admin',
    password: '123456',
  } as {
    username: String
    password: String
  }

  loginRules = {
    username: [{ validator: this.validateUsername, trigger: 'blur' }],
    password: [{ validator: this.validatePassword, trigger: 'blur' }],
  }
  private loading = false
  private redirect?: string

  @Watch('$route', { immediate: true })
  private onRouteChange(route: Route) {}

  // 登录
  private handleLogin() {
    (this.$refs.loginForm as ElForm).validate(async (valid: boolean) => {
      if (valid) {
        this.loading = true
        await UserModule.Login(this.loginForm as any)
          .then((res: any) => {
            if (String(res.code) === '1') {
              //登录成功，跳转到系统首页
              this.$router.push('/')
            } else {
              // this.$message.error(res.msg)
              this.loading = false
            }
          })
          .catch(() => {
            // this.$message.error('用户名或密码错误！')
            this.loading = false
          })
      } else {
        return false
      }
    })
  }
}
</script>

<style lang="scss" scoped>
.login-page {
  position: relative;
  display: flex;
  justify-content: center;
  align-items: center;
  min-height: 100vh;
  padding: 36px;
  overflow: hidden;
  background:
    radial-gradient(circle at 12% 18%, rgba(244, 199, 93, 0.13), transparent 28%),
    radial-gradient(circle at 88% 82%, rgba(240, 106, 68, 0.12), transparent 24%),
    #102d28;
}

.login-page::before {
  position: absolute;
  inset: 0;
  content: '';
  opacity: 0.24;
  background-image: radial-gradient(rgba(255, 248, 236, 0.45) 1px, transparent 1px);
  background-size: 30px 30px;
  mask-image: linear-gradient(to bottom, #000, transparent 70%);
  pointer-events: none;
}

.ambient {
  position: absolute;
  border: 1px solid rgba(255, 248, 236, 0.08);
  border-radius: 50%;
  pointer-events: none;

  &::after {
    position: absolute;
    inset: 20%;
    content: '';
    border: inherit;
    border-radius: inherit;
  }
}

.ambient-one {
  top: -240px;
  left: -190px;
  width: 560px;
  height: 560px;
}

.ambient-two {
  right: -150px;
  bottom: -260px;
  width: 620px;
  height: 620px;
}

.login-shell {
  position: relative;
  z-index: 1;
  display: grid;
  grid-template-columns: minmax(0, 1.38fr) minmax(410px, 0.82fr);
  width: min(1120px, 100%);
  height: min(650px, calc(100vh - 72px));
  min-height: 570px;
  overflow: hidden;
  background: #fffaf1;
  border: 1px solid rgba(255, 255, 255, 0.12);
  border-radius: 32px;
  box-shadow: 0 34px 90px rgba(2, 18, 15, 0.42);
}

.brand-stage {
  position: relative;
  padding: 38px 44px;
  overflow: hidden;
  background:
    radial-gradient(circle at 84% 16%, rgba(102, 164, 136, 0.28), transparent 32%),
    linear-gradient(145deg, #1d5146 0%, #153f37 52%, #0f302a 100%);

  &::before {
    position: absolute;
    top: 82px;
    right: -104px;
    width: 390px;
    height: 390px;
    content: '';
    border: 1px solid rgba(255, 248, 236, 0.09);
    border-radius: 50%;
    box-shadow:
      0 0 0 48px rgba(255, 248, 236, 0.025),
      0 0 0 102px rgba(255, 248, 236, 0.018);
  }

  &::after {
    position: absolute;
    bottom: -90px;
    left: -60px;
    width: 310px;
    height: 310px;
    content: '';
    background: #f4c75d;
    border-radius: 50%;
    filter: blur(1px);
    opacity: 0.08;
  }
}

.brand-lockup {
  position: relative;
  z-index: 3;
  display: block;
  width: 166px;
  height: auto;
}

.stage-copy {
  position: relative;
  z-index: 2;
  width: 430px;
  margin-top: 46px;
}

.stage-eyebrow {
  display: flex;
  align-items: center;
  margin: 0 0 18px;
  color: #a9c7bb;
  font-family: Arial, sans-serif;
  font-size: 10px;
  font-weight: 700;
  letter-spacing: 3px;

  span {
    display: inline-block;
    width: 26px;
    height: 2px;
    margin-right: 12px;
    background: #f06a44;
    border-radius: 2px;
  }
}

.stage-copy h1 {
  margin: 0;
  color: #fff8ec;
  font-family: 'Microsoft YaHei', 'PingFang SC', sans-serif;
  font-size: 46px;
  font-weight: 700;
  line-height: 1.34;
  letter-spacing: 1px;

  em {
    color: #f4c75d;
    font-style: normal;
  }
}

.stage-description {
  margin: 18px 0 0;
  color: #bcd2c8;
  font-size: 15px;
  line-height: 1.8;
  letter-spacing: 0.5px;
}

.merchant-scene {
  position: absolute;
  z-index: 1;
  bottom: -30px;
  left: 12px;
  width: 103%;
  height: auto;
  pointer-events: none;
  user-select: none;
}

.login-panel {
  position: relative;
  display: flex;
  align-items: center;
  padding: 56px 54px;
  background:
    linear-gradient(180deg, rgba(255, 255, 255, 0.35), transparent 40%),
    #fffaf1;

  &::before {
    position: absolute;
    top: 30px;
    right: 30px;
    width: 42px;
    height: 42px;
    content: '';
    border-top: 1px solid rgba(22, 58, 52, 0.12);
    border-right: 1px solid rgba(22, 58, 52, 0.12);
    border-radius: 0 12px 0 0;
  }
}

.login-form-wrap {
  width: 100%;
}

.form-eyebrow {
  margin: 0 0 14px;
  color: #e2633e;
  font-family: Arial, sans-serif;
  font-size: 10px;
  font-weight: 700;
  letter-spacing: 3.2px;
}

.login-panel h2 {
  margin: 0;
  color: #163a34;
  font-family: 'Microsoft YaHei', 'PingFang SC', sans-serif;
  font-size: 28px;
  font-weight: 700;
  line-height: 1.4;
  letter-spacing: 0.5px;
}

.form-subtitle {
  margin: 10px 0 38px;
  color: #6f827a;
  font-size: 13px;
  line-height: 1.7;
}

.login-form {
  width: 100%;
}

.field {
  margin-bottom: 20px;

  > label {
    display: block;
    margin: 0 0 9px 2px;
    color: #3f5751;
    font-size: 12px;
    font-weight: 600;
    letter-spacing: 0.3px;
  }
}

.login-form ::v-deep .el-form-item {
  margin-bottom: 18px;
}

.login-form ::v-deep .field .el-form-item {
  margin-bottom: 0;
}

.login-form ::v-deep .el-input__inner {
  height: 52px;
  padding-left: 44px;
  color: #173c35;
  font-size: 13px;
  line-height: 52px;
  background: #fff;
  border: 1px solid #dbe3dd;
  border-radius: 13px;
  box-shadow: 0 4px 12px rgba(22, 58, 52, 0.025);
  transition:
    border-color 0.2s ease,
    box-shadow 0.2s ease,
    background 0.2s ease;

  &::placeholder {
    color: #abb8b2;
  }

  &:hover,
  &:focus {
    background: #fffefb;
    border-color: #87a99c;
    box-shadow: 0 0 0 3px rgba(36, 89, 78, 0.08);
  }
}

.login-form ::v-deep .el-input__prefix {
  left: 16px;
  color: #819c91;
}

.login-form ::v-deep .el-input__icon {
  line-height: 52px;
}

.login-form ::v-deep .el-form-item.is-error .el-input__inner {
  border-color: #ef7159;
  background: #fffafa;
}

.login-form ::v-deep .el-form-item__error {
  top: calc(100% + 4px);
  left: 14px;
  color: #d65d47;
  font-size: 11px;
}

.submit-item {
  margin-top: 28px !important;
}

.login-form ::v-deep .login-btn {
  position: relative;
  display: flex;
  align-items: center;
  justify-content: center;
  width: 100%;
  height: 52px;
  padding: 0 22px;
  color: #fffaf1;
  font-size: 14px;
  font-weight: 600;
  letter-spacing: 0.5px;
  background: linear-gradient(135deg, #d95738 0%, #c2472c 100%);
  border: 0;
  border-radius: 13px;
  box-shadow: 0 10px 24px rgba(217, 79, 49, 0.26);
  transition:
    transform 0.2s ease,
    box-shadow 0.2s ease,
    filter 0.2s ease;

  i {
    position: absolute;
    right: 19px;
    font-size: 13px;
    transition: transform 0.2s ease;
  }

  &:hover,
  &:focus {
    color: #fffaf1;
    background: linear-gradient(135deg, #e2603f 0%, #cd4c30 100%);
    box-shadow: 0 13px 28px rgba(217, 79, 49, 0.32);
    transform: translateY(-1px);

    i {
      transform: translateX(3px);
    }
  }

  &:active {
    transform: translateY(0);
  }
}

.login-footer {
  display: flex;
  align-items: center;
  margin-top: 24px;
  color: #9aa8a2;
  font-size: 10px;
  letter-spacing: 0.4px;

  .security-dot {
    width: 6px;
    height: 6px;
    margin-right: 7px;
    background: #62b58d;
    border-radius: 50%;
    box-shadow: 0 0 0 4px rgba(98, 181, 141, 0.1);
  }

  i {
    width: 1px;
    height: 10px;
    margin: 0 9px;
    background: #d8dfda;
  }
}

@media (max-width: 1180px) {
  .login-page {
    padding: 24px;
  }

  .login-shell {
    grid-template-columns: minmax(0, 1.2fr) 405px;
    height: min(620px, calc(100vh - 48px));
  }

  .brand-stage {
    padding: 34px 38px;
  }

  .stage-copy {
    margin-top: 38px;
  }

  .stage-copy h1 {
    font-size: 40px;
  }

  .merchant-scene {
    bottom: -16px;
    left: -12px;
    width: 106%;
  }

  .login-panel {
    padding: 46px 42px;
  }
}

@media (max-height: 700px) {
  .login-page {
    padding: 20px;
  }

  .login-shell {
    height: calc(100vh - 40px);
    min-height: 540px;
  }

  .brand-stage {
    padding-top: 30px;
  }

  .stage-copy {
    margin-top: 30px;
  }

  .form-subtitle {
    margin-bottom: 28px;
  }

  .login-panel {
    padding-top: 40px;
    padding-bottom: 40px;
  }
}
</style>
