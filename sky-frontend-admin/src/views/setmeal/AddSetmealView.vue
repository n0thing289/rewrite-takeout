<template>
  <div class="AddSetmealViewLayout">
    <el-form ref="setmealFormRef" :model="form" label-width="auto" size="large" :rules="formRules" class="form">
      <div class="row1">
        <el-form-item label="套餐名称:" prop="name" class="name item">
          <el-input v-model="form.name" placeholder="请输入套餐名称" clearable />
        </el-form-item>
        <el-form-item label="套餐分类:" prop="classify" class="classify item">
          <el-select v-model="form.classify" placeholder="请选择分类">
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
      </div>
      <!--  -->
      <div class="row2">
        <el-form-item label="套餐价格:" prop="price" class="price item" clearable>
          <el-input v-model.number="form.price" placeholder="请输入套餐价格" />
        </el-form-item>
        <div class="item"></div>
        <el-form-item label="套餐菜品:" prop="dishes" class="item addDishRow">
          <div class="content" :class="checkDishList.length ? 'contentBackground' : ''">
            <MyButtonComponent yellow>
              <el-button type='warning' @click="addDishDialogVisible = true" class="btn">+添加菜品</el-button>
            </MyButtonComponent>
            <el-table :data="checkDishList" v-if="checkDishList.length" class="addDishTable">
              <el-table-column prop="name" label="名称" align="center" />
              <el-table-column prop="price" label="原价" align="center" />
              <el-table-column label="份数" align="center">
                <template #default="scope">
                  <el-button-group>
                    <el-button type="primary" @click="deletePortion(scope.$index, scope.row)" size="small">-</el-button>
                    <el-button plain size="small">
                      {{ scope.row['portion'] }}
                    </el-button>
                    <el-button type="primary" @click="addPortion(scope.$index, scope.row)" size="small">+</el-button>
                  </el-button-group>
                </template>
              </el-table-column>
              <el-table-column label="操作" align="center">
                <template #default="scope">
                  <el-button size="small" type="danger" @click="onClickDeleteCheckDishItem(scope.$index, scope.row)">
                    删除
                  </el-button>
                </template>
              </el-table-column>
            </el-table>
          </div>

        </el-form-item>
        <div class="item"></div>
        <el-form-item label="套餐图片:" prop="img" class="imge item">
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
        <el-form-item label="套餐描述:" prop="description" class="description item">
          <el-input type="textarea" :autosize="{ minRows: 4, maxRows: 5 }" v-model="form.description" maxlength="100"
            show-word-limit word-limit-position>
            套餐描述
          </el-input>
        </el-form-item>
      </div>
    </el-form>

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

    <!-- 添加菜品的对话框 -->
    <el-dialog v-model="addDishDialogVisible" width="800" align-center class="addDishDialog"
      footer-class="addDishDialog-footer">
      <!-- 头部 -->
      <template #header>
        <!--  -->
        <div class="addDishDialog-header">
          <h2>添加菜品</h2>
          <el-input v-model="input" placeholder="请输入菜品名称进行搜索" prefix-icon="Search" />
        </div>
      </template>
      <!-- 内容 -->
      <el-row :gutter="0" class="addDishDialog-body">
        <el-col :span="4" class="body-left">
          <el-menu mode="vertical" class="menu">
            <el-scrollbar>
              <el-menu-item v-for="item in dishData" :key="item.classify" :index="item.classify"
                @click="onClickMenuItem">
                {{ item.classify }}
              </el-menu-item>
            </el-scrollbar>
          </el-menu>
        </el-col>
        <el-col :span="10" class="body-center">
          <!-- {{ currentDishes }} -->
          <el-checkbox-group v-model="checkDishList" @change="onChangeCheckDishList" class="checkbox-group">
            <el-scrollbar height="400">
              <el-checkbox :value="item" v-for="item in currentDishes" :key="item.name" class="checkbox">
                <span>{{ item.name }}</span>
                <span>{{ item.status }}</span>
                <span>${{ item.price }}</span>
              </el-checkbox>
            </el-scrollbar>
          </el-checkbox-group>
        </el-col>
        <el-col :span="10" class="body-right">
          <div class="title">已选菜品 ({{ checkDishList.length }})</div>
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
      <!-- 脚部 -->
      <template #footer>
        <div class="dialog-footer">
          <el-button @click="centerDialogVisible = false">Cancel</el-button>
          <el-button type="primary" @click="centerDialogVisible = false">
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
    { required: true, message: '请输入套餐名称', trigger: 'blur' },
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
    { required: true, message: '请选择套餐类的菜品', trigger: 'blur' },
  ],
});
//对话框
const addDishDialogVisible = ref(false);
const dishData = ref([
  {
    classify: '蜀味烤鱼',
    dishes: [
      { name: '水煮鱼', status: '在售', price: 40 },
      { name: '蒜香烤鱼', status: '在售', price: 41 },
      { name: '万州烤鱼', status: '在售', price: 42 },]
  },
  {
    classify: '蜀味牛蛙',
    dishes: [
      { name: '干锅牛蛙', status: '在售', price: 51 },
      { name: '牛蛙火锅', status: '在售', price: 52 },]

  },
  {
    classify: '特色蒸菜',
    dishes: [
      { name: '蒸茄子', status: '在售', price: 61 },]
  },
  {
    classify: '新鲜时蔬',
    dishes: [
      { name: '炒包菜', status: '在售', price: 71 },
      { name: '小白菜', status: '在售', price: 72 },
      { name: '萝卜', status: '在售', price: 73 },]
  },
  {
    classify: '传统主食',
    dishes: [
      { name: '米饭', status: '在售', price: 90 },
      { name: '面条', status: '在售', price: 91 },
      { name: '馒头', status: '在售', price: 92 },]
  },
  {
    classify: '酒水饮料',
    dishes: [
      { name: '百威啤酒', status: '在售', price: 5 },
      { name: '七喜', status: '在售', price: 3 },
      { name: '冰红茶', status: '在售', price: 3 },]
  },
  {
    classify: '汤类',
    dishes: [
      { name: '紫菜蛋花汤', status: '在售', price: 41 },
      { name: '客家瘦肉汤', status: '在售', price: 41 },
      { name: '鸡汤来咯', status: '在售', price: 41 },]
  },
]);
const activeClassify = ref('');
const currentDishes = computed(() => {
  let arr = dishData.value.filter((i) => i.classify == activeClassify.value);
  if (arr.length != 0) return arr[0].dishes;
  return [];
})
const onClickMenuItem = (e) => {
  activeClassify.value = e.index;
}
const checkDishList = ref([]);
const onChangeCheckDishList = (e) => {
  e[e.length - 1].portion = 1;
  console.log("onChangeCheckDishList", e);
}
const onClickDeleteCheckDishItem = (index, row) => {
  checkDishList.value = checkDishList.value.filter((dish, dishIndex) => dishIndex != index);
}
const addPortion = (index, row) => {
  row['portion']++;
}
const deletePortion = (index, row) => {
  if (row['portion'] == 1) {//份数不能小于零
    //不减减, 且删除
    onClickDeleteCheckDishItem(index, row);
  }
  row['portion']--;
}
</script>

<style lang="scss" scoped>
@import '../../assets/mystyle/PublicAddViewStyle.scss';
@import '../../assets/mystyle/AddSetmealViewStyle';

.AddSetmealViewLayout {
  @extend %Layout;

  .form {
    @extend %form;

    .row2 {
      @extend %addDishRow;
    }
  }

  .footer {
    @extend %footer;
  }

  @extend %addDishDialog;
}

/*
.AddSetmealViewLayout {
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

      //套餐名称
      .item:first-child {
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

      //套餐价格
      .item:first-child {
        flex-basis: calc(100% / 2);
        padding-right: 100px;
      }

      //图片上传的样式
      .item {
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
      }

      //图片上传哪一行
      .item:nth-child(5) {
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

      //套餐描述
      .item:last-child {
        padding-right: 300px;
      }

      //添加菜品表格的样式
      .content.contentBackground {
        background-color: rgba(245, 245, 245, 1);
        box-shadow: 0px 0px 1px 1px rgba(74, 86, 116, 0.75);
      }

      //添加菜品那一行
      .addDishRow {
        :deep(.el-form-item__content) {

          .content {
            width: 600px;
            // width: fit-content;
            display: flex;
            flex-direction: column;
            align-items: flex-start;
            padding: 20px;

            .btn {}

            .addDishTable {
              margin-top: 20px;
            }
          }
        }
      }
    }
  }

  //底部那一行
  .footer {
    display: flex;
    justify-content: center;
    align-items: center;
    column-gap: 10px;
  }

  //对话框样式
  .addDishDialog {

    //对话框头部样式
    .addDishDialog-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      height: 50px;

      h2 {
        padding-left: 15px;
      }

      .el-input {
        flex-basis: 200px;
      }
    }

    //对话框主体内容样式
    .addDishDialog-body {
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
}
*/
</style>
