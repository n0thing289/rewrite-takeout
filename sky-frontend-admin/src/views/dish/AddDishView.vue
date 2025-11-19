<template>
  <!-- 复制于新增菜品 -->
  <div class="AddDishViewLayout">
    <el-form ref="addDishFormRef" :model="form" label-width="auto" size="large" :rules="formRules" class="form">
      <div class="row1">

        <el-form-item label="菜品名称:" prop="name" class="name item">
          <el-input v-model="form.name" placeholder="请输入菜品名称" clearable />
        </el-form-item>

        <el-form-item label="菜品分类:" prop="classify" class="classify item">
          <el-select v-model="form.classify" placeholder="请选择分类">
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
      </div>
      <!--  -->
      <div class="row2">

        <el-form-item label="菜品价格:" prop="price" class="price item" clearable>
          <el-input v-model.number="form.price" placeholder="请输入菜品价格" />
        </el-form-item>

        <div class="item"></div>

        <!-- TODO:  -->
        <el-form-item label="口味做法配置:" prop="dishFavor" class="item addDishFavorRow">
          <div class="content" :class="currentDishFavors.length?'contentBackground':''">
            <el-button @click="addFavorDialogVisible = true">+添加口味</el-button>
            <el-row :gutter="0" class="row" v-for="item in favor" :key="item">
              <div class="wrapper" v-if="item.value.length > 0" style="width:100%; height: 100%;">
                <el-col :span="4" style="background-color: antiquewhite;">{{ item.name }}</el-col>
                <el-col :span="18">
                  <el-button-group>
                    <el-button size="small" type="primary" v-for="value in item.value"
                      :key="value">{{ value }}</el-button>
                  </el-button-group>
                </el-col>
                <el-col :span="2">
                  <MyButtonComponent red>
                    <el-button type="small">删除</el-button>
                  </MyButtonComponent>
                </el-col>
              </div>
            </el-row>

          </div>
        </el-form-item>

        <div class="item"></div>

        <el-form-item label="菜品图片:" prop="img" class="imge item">
          <el-upload drag class="upload" action="https://run.mocky.io/v3/9d059bf9-4660-45f2-925d-ce80ad6c4d15"
            :show-file-list="false" :on-success="handleAvatarSuccess" :before-upload="beforeAvatarUpload">
            <img v-if="imageUrl" :src="imageUrl" class="avatar" />
            <el-icon v-else class="avatar-uploader-icon">
              <Plus />
            </el-icon>
            上传图片
          </el-upload>
          <div class="upload-description">
            <span>图片大小不超过2m</span>
            <span>仅能上传png jpeg jpg类型图片</span>
            <span>建议上传200*200或300*300尺寸的图片</span>
          </div>
        </el-form-item>

        <div class="item"></div>

        <el-form-item label="菜品描述:" prop="description" class="description item">
          <el-input type="textarea" :autosize="{ minRows: 4, maxRows: 5 }" v-model="form.description" maxlength="100"
            show-word-limit word-limit-position>
            菜品描述
          </el-input>
        </el-form-item>
      </div>
    </el-form>

    <!-- 脚部按钮组 -->
    <div>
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

    <!-- 添加口味对话框 -->
    <el-dialog v-model="addFavorDialogVisible" title="添加口味" width="800" :before-close="handleClose"
      class="addDishFavorDialog">
      <!-- TODO：到时候根据字段设计 -->
      <el-row :gutter="0" class="addDishFavorDialog-body">
        <el-col :span="4" class="body-left">
          <el-menu mode="vertical" class="menu">
            <el-scrollbar>
              <el-menu-item v-for="item in dishFavorData" :key="item.name" :index="item.name" @click="onClickMenuItem">
                {{ item.name }}
              </el-menu-item>
            </el-scrollbar>
          </el-menu>
        </el-col>
        <el-col :span="10" class="body-center">
          <!-- {{ currentDishes }} -->
          <el-checkbox-group v-model="checkCurrentFavorList" @change="onChangeCheckDishFavorList"
            class="checkbox-group">
            <el-scrollbar height="400">
              <el-checkbox :value="{ name: activeName, value: item }" v-for="item in currentDishFavors" :key="item.name"
                class="checkbox">
                <span>{{ item }}</span>
              </el-checkbox>
            </el-scrollbar>
          </el-checkbox-group>
        </el-col>
        <el-col :span="10" class="body-right">
          <div class="title">已选口味 ({{ favor }})</div>
          <div class="content">
            <el-scrollbar>
              <div v-for="item, index in checkDishList" :key="item.name" class="item">
                <span>{{ item.name }}</span>
                <span>${{ item.price }}</span>
                <span>
                  <el-button type="danger" :icon="Delete" circle size="small"
                    @click="onClickDeleteCheckDishItem(index)" />
                </span>
              </div>
            </el-scrollbar>
          </div>
        </el-col>
      </el-row>
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="dialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="dialogVisible = false">
            Confirm
          </el-button>
        </div>
      </template>
    </el-dialog>
  </div>
</template>

<script lang="js" setup>
import MyButtonComponent from '@/components/public-components/MyButtonComponent.vue';
import { computed, ref } from 'vue';
import { Delete } from '@element-plus/icons-vue'
const form = ref({});
const formRules = ref({
  name: [
    { required: true, message: '请输入菜品名称', trigger: 'blur' },
    { min: 2, max: 9, message: 'Length should be 3 to 5', trigger: 'blur' },
  ],
  classify: [
    { required: true, message: '请选择分类', trigger: 'blur' },
  ],
  price: [
    { required: true, message: '请输入价格', trigger: 'blur' },
    { type: 'number', message: 'age must be a number' },
  ],
  dishes: [
    { required: true, message: '请选择菜品类的菜品', trigger: 'blur' },
  ],
});
//添加口味
const addFavorDialogVisible = ref(false);
let favor = ref({
  tiandu: {
    name: '甜度',
    value: []
  },
  ladu: {
    name: '辣度',
    value: []
  },
  xiangcai: {
    name: '香菜',
    value: []
  },
})
const dishFavorData = ref([
  {
    name: '甜度',
    value: ['正常甜', '七分甜', '五分甜', '三分甜', '不加糖'],
  },
  {
    name: '辣度',
    value: ['不辣', '微辣', '中辣', '重辣'],
  },
  {
    name: '香菜',
    value: ['不要香菜', '要香菜']
  }
]);
const activeName = ref('');
const onClickMenuItem = (e) => {
  activeName.value = e.index;
}
const currentDishFavors = computed(() => {
  let arr = dishFavorData.value.filter((i) => i.name == activeName.value);
  if (arr.length != 0) return arr[0].value;
  return [];
})
const checkCurrentFavorList = ref([]);//当前选的口味的列表
const checkDishFavlorList = ref([]);//这个才是经过处理是以对象存储菜品口味信息的
const onChangeCheckDishFavorList = (e) => {
  console.log(e.filter(ele => ele.name == '甜度'));

  let tianduArr = e.filter(ele => ele.name == '甜度');
  favor.value.tiandu.value = []
  tianduArr.forEach(ele => {
    favor.value.tiandu.value.push(ele.value);
  })

  let laduArr = e.filter(ele => ele.name == '辣度');
  favor.value.ladu.value = []
  laduArr.forEach(ele => {
    favor.value.ladu.value.push(ele.value);
  })

  let xiangcaiArr = e.filter(ele => ele.name == '香菜');
  favor.value.xiangcai.value = []
  xiangcaiArr.forEach(ele => {
    favor.value.xiangcai.value.push(ele.value);
  })

}
</script>

<style lang="scss" scoped>
@import '../../assets/mystyle/PublicAddViewStyle.scss';
@import '../../assets/mystyle/AddDishViewStyle.scss';
.AddDishViewLayout{
  @extend %Layout;

  .form{
    @extend %form;
    .row2{
      @extend %addDishFavorRow;
    }
  }

  .footer{
    @extend %footer;
  }

  @extend %addDishFavorDialog;
}

/*
.AddDishViewLayout {
  display: flex;
  flex-direction: column;
  justify-content: flex-start;
  align-items: center;
  row-gap: 30px;
  height: 100%;
  width: 100%;

  .form {
    width: 1000px;
    padding-top: 50px;

    .row1 {
      display: flex;
      justify-content: space-between;
      align-items: center;

      .item {
        flex-basis: calc(100% / 2);
        padding-right: 200px;
      }

      //菜品名称
      .name {
        padding-right: 100px;
      }
    }

    .row2 {
      display: flex;
      flex-wrap: wrap;
      justify-content: space-between;
      align-items: center;

      .item {
        flex-basis: 100%;
      }

      //菜品价格
      .price {
        flex-basis: calc(100% / 2);
        padding-right: 100px;
      }

      //图片上传的样式
      .imge {
        .upload {
          width: 150px;
          height: 150px;
          background-color: rgb(240, 240, 240);
          border: 1px grey dashed;

          :deep(.el-upload) {
            width: 100%;
            height: 100%;

            .el-upload-dragger {
              width: 100%;
              height: 100%;
              display: flex;
              flex-direction: column;
              justify-content: center;
              align-items: center;
              background-color: rgba(0, 0, 0, 0);
            }
          }
        }

        .upload:hover {
          border-color: rgba(64, 158, 255, 1);
          color: rgba(64, 158, 255, 1);
        }

        .upload-description {
          display: flex;
          flex-wrap: wrap;
          justify-content: flex-start;
          align-content: center;
          padding-left: 40px;

          span {
            flex-basis: 100%;
            font-size: 14px;
            line-height: 18px;
          }
        }
      }

      //菜品描述
      .description {
        padding-right: 300px;
      }

      //添加菜品表格的样式
      .content.contentBackground {
        background-color: rgba(245, 245, 245, 1);
        box-shadow: 0px 0px 1px 1px rgba(74, 86, 116, 0.75);
      }

      //添加菜品那一行
      .addDishFavorRow {
        .content {
          width: 700px;
          // width: fit-content;
          display: flex;
          flex-direction: column;
          align-items: flex-start;
          padding: 20px;

          .row {
            width: 100%;

            .wrapper {
              display: flex;
              justify-content: flex-start;
              align-items: center;
              background-color: white;
              .el-col{
                display: flex;
                justify-content: center;
                align-items: center;
              }
            }
          }
        }
      }
    }
  }

  //底部那一行按钮
  .footer {
    display: flex;
    justify-content: center;
    align-items: center;
    column-gap: 10px;
  }

  //添加菜品口味对话框
  .addDishFavorDialog {

    //对话框主体内容样式
    .addDishFavorDialog-body {
      height: 400px;

      .body-left {
        // border: 1px blue solid;
        height: 100%;

        .menu {
          height: 100%;

          .el-menu-item {
            height: 40px;
            display: flex;
            justify-content: center;
            align-items: center;
            font-weight: bold;
          }

          .el-menu-item.is-active {
            color: rgb(202, 183, 8);
            border-right: 2px rgb(202, 183, 8) solid;
          }

          .el-menu-item:hover {
            background-color: rgb(255, 230, 0);
            color: white;
          }
        }
      }

      .body-center {
        border-right: 1px rgba(220, 223, 230) solid;
        height: 100%;

        .checkbox-group {
          height: 100%;

          .checkbox {
            // width: 100%;
            margin: 0 15px 0 15px;
            border: 1px rgb(236, 236, 236) solid;
            border-radius: 5px;
            border-top: 0;
            height: 40px;
            display: flex;
            justify-content: space-between;
            align-items: center;

            :deep(.el-checkbox__input) {
              padding-left: 10px;
            }

            :deep(.el-checkbox__label) {
              width: 100%;
              height: 100%;
              display: flex;
              justify-content: space-between;
              align-items: center;

              span {
                flex-basis: calc(100% / 3);
              }

              span:first-child {
                text-align: left;
              }

              span:nth-child(2) {
                text-align: center;
              }

              span:last-child {
                text-align: right;
                padding-right: 10px;
              }
            }
          }

          .checkbox:first-child {
            border-top: 2px rgb(234, 234, 234) solid;
          }

          .checkbox:last-child {
            border-bottom: 2px rgb(234, 234, 234) solid;
          }
        }
      }

      .body-right {
        // border: 1px red solid;
        height: 100%;

        .title {
          font-size: larger;
          font-weight: bold;
          padding: 10px 0 10px 10px;
        }

        .content {
          height: 350px;

          .item {
            display: flex;
            justify-content: space-between;
            align-items: center;
            height: 40px;
            margin: 15px;
            border-radius: 10px;
            box-shadow: 0px 0px 1px 1px rgba(74, 86, 116, 0.75);

            span {
              flex-basis: calc(100% / 3);
            }

            span:first-child {
              text-align: left;
              padding-left: 10px;
            }

            span:nth-child(2) {
              text-align: center;
            }

            span:last-child {
              text-align: right;
              padding-right: 10px;
            }
          }
        }
      }
    }

    //对话框脚部样式
    .addDishDialog-footer {}
  }
}*/
</style>
