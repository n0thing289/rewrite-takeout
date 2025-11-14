<template>
  <div class="AddSetmealViewLayout">
    <el-form ref="setmealFormRef" :model="form" label-width="auto" size="large" :rules="formRules" class="form">
      <div class="row1">
        <el-form-item label="套餐名称:" prop="name" class="item">
          <el-input v-model="form.name" placeholder="请输入套餐名称" clearable />
        </el-form-item>
        <el-form-item label="套餐分类:" prop="classify" class="item">
          <el-select v-model="form.classify" placeholder="请选择分类">
            <el-option v-for="item in options" :key="item.value" :label="item.label" :value="item.value" />
          </el-select>
        </el-form-item>
      </div>
      <!--  -->
      <div class="row2">
        <el-form-item label="套餐价格:" prop="price" class="item" clearable>
          <el-input v-model.number="form.price" placeholder="请输入套餐价格" />
        </el-form-item>
        <div class="item"></div>
        <el-form-item label="套餐菜品:" prop="dishes" class="item">
          <MyButtonComponent yellow>
            <el-button type='warning' @click="addDishDialogVisible = true">+添加菜品</el-button>
          </MyButtonComponent>

        </el-form-item>
        <div class="item"></div>
        <el-form-item label="套餐图片:" prop="img" class="item">
          <el-upload class="avatar-uploader upload"
            action="https://run.mocky.io/v3/9d059bf9-4660-45f2-925d-ce80ad6c4d15" :show-file-list="false"
            :on-success="handleAvatarSuccess" :before-upload="beforeAvatarUpload">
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
        <el-form-item label="套餐描述:" prop="description" class="item">
          <el-input type="textarea" :autosize="{ minRows: 4, maxRows: 5 }" v-model="form.description" maxlength="100"
            show-word-limit word-limit-position>
            套餐描述
          </el-input>
        </el-form-item>
      </div>
    </el-form>

    <div>
      <el-button-group>
        <el-button type="primary">取消</el-button>
        <el-button type="primary">保存</el-button>
        <el-button type="primary" @click="() => {
          console.log(form);
        }">保存并继续添加</el-button>
      </el-button-group>
    </div>

    <!-- 添加菜品的对话框 -->
    <el-dialog v-model="addDishDialogVisible" width="1000" align-center>
      <!-- 头部 -->
      <template #header>
        <!--  -->
        <div style="display: flex;justify-content: space-between;">
          <h4>添加菜品</h4>
          <el-input v-model="input" placeholder="请输入菜品名称进行搜索" prefix-icon="Search" />
        </div>
      </template>
      <!-- 内容 -->
      <el-row :gutter="0">
        <el-col :span="4">
          <el-menu mode="vertical">
            <el-menu-item v-for="item in dishArr" :key="item.classify" :index="item.classify" @click="onClickMenuItem">
              {{ item.classify }}
            </el-menu-item>
          </el-menu>
        </el-col>
        <el-col :span="10">
          {{ currentDishes }}
        </el-col>
        <el-col :span="10">C</el-col>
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

const addDishDialogVisible = ref(false);
const dishArr = ref([
  {
    classify: '蜀味烤鱼',
    dishes: ['水煮鱼', '蒜香烤鱼', '万州烤鱼']
  },
  {
    classify: '蜀味牛蛙',
    dishes: ['干锅牛蛙', '牛蛙火锅']
  },
  {
    classify: '特色蒸菜',
    dishes: ['蒸茄子']
  },
  {
    classify: '新鲜时蔬',
    dishes: ['炒包菜', '小白菜', '萝卜']
  },
  {
    classify: '传统主食',
    dishes: ['米饭', '面条', '馒头']
  },
  {
    classify: '酒水饮料',
    dishes: ['百威啤酒', '七喜', '冰红茶']
  },
  {
    classify: '汤类',
    dishes: ['紫菜蛋花汤', '客家瘦肉汤', '鸡汤来咯']
  },
]);
const activeClassify = ref('');
const currentDishes = computed(() => {
  let arr = dishArr.value.filter((i) => i.classify == activeClassify.value);
  if (arr.length != 0) return arr[0].dishes;
  return [];
})
const onClickMenuItem = (e) => {
  activeClassify.value = e.index;
}
</script>

<style lang="scss" scoped>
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
          background-color: rgb(229, 229, 229);
          border: 1px grey dashed;

          :deep(.el-upload) {
            width: 100%;
            height: 100%;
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
    }
  }
}
</style>
