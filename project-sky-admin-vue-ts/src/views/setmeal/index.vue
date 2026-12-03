<template>
  <div class="dashboard-container">
    <div class="container">
      <div class="tableBar">
        <label style="margin-right: 5px;">套餐名称: </label>
        <el-input v-model="name" placeholder="请输入套餐名称" style="width: 15%;" clearable></el-input>
        <label style="margin-right: 5px;  margin-left: 20px">套餐分类: </label>
        <el-select v-model="categoryId" placeholder="请选择套餐分类" style="width: 15%;" clearable>
          <el-option v-for="item in categoryOptions" :key="item.id" :label="item.name" :value="item.id"></el-option>
        </el-select>
        <label style="margin-right: 5px;  margin-left: 20px">售卖状态: </label>
        <el-select v-model="status" placeholder="请选择" style="width: 15%;" clearable>
          <el-option v-for="item in saleStatusOptions" :key="item.value" :label="item.label" :value="item.value" />
        </el-select>
        <el-button class="normal-btn" style="margin-left: 15px;" @click="pageQuery()">搜索</el-button>
        <div style="float: right;">
          <el-button type="text"
                     class="delBut non" @click="deleteHandle('批量', null)">批量删除</el-button>
          <el-button type="primary" style="margin-left: 30px" @click="handleAddEmp()"> + 新建套餐</el-button>
        </div>
      </div>
      <el-table :data="records" stripe @selection-change="handleSelectionChange">
        <el-table-column type="selection" align="left" style="padding-left: 0px;"></el-table-column>
        <el-table-column prop="name" label="套餐名称"></el-table-column>
        <el-table-column prop="image" label="套餐图片">
          <template slot-scope="scope">
            <el-image :src="scope.row.image" fit="fill" />
          </template>
        </el-table-column>
        <el-table-column prop="categoryId" label="套餐分类"></el-table-column>
        <el-table-column prop="price" label="套餐价"></el-table-column>
        <el-table-column prop="status" label="售卖状态">
          <template slot-scope="scope">
            <div class="tableColumn-status" :class="{ 'stop-use': String(scope.row.status) === '0' }">
              {{ String(scope.row.status) === '0' ? '停售' : '启售' }}
            </div>
          </template>
        </el-table-column>
        <el-table-column prop="updateTime" label="最后操作时间"></el-table-column>
        <el-table-column label="操作" align="center" width="250">
          <template slot-scope="scope">
            <div class="operation-actions">
              <el-button type="text" size="small" class="blueBug" 
                @click="handleEditEmp(scope.row)">
                修改
              </el-button>
              <el-button type="text" size="small" class="delBut"
                @click="deleteHandle('单删', scope.row.id)">
                删除
              </el-button>
              <el-button type="text" size="small" class="non" 
                :class="{
                  blueBug: scope.row.status == '0',
                  delBut: scope.row.status != '0'
                }" 
                @click="handleStartOrStop(scope.row)">
                  {{ scope.row.status !== 1 ? "起售": "停售"}}
              </el-button>
            </div>
          </template>
        </el-table-column>
      </el-table>
      <el-pagination @size-change="sizeChange" @current-change="currentChange" :current-page="page"
        :page-sizes="[10, 20, 30, 40]" :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper"
        :total="total" background>
        :pager-count="7"
        class="pageList">
      </el-pagination>
    </div>
  </div>
</template>

<script lang="ts">
import { getCategoryByType } from '@/api/category'
import { getSetmealPage, enableOrDisableSetmeal, deleteSetmeal } from '../../api/setMeal';
import { log } from 'console';
export default {
  data() {
    return {
      name: '',
      categoryId: '',
      status: '',
      page: 1,
      pageSize: 10,
      total: 10,
      records: [],
      saleStatusOptions: [
        { value: '0', label: '停售' },
        { value: '1', label: '起售' }
      ],
      categoryOptions: [],
      checkList: []
    }
  },
  methods: {
    //初始化页面
    init() {
      getCategoryByType({ type: 2 }).then(res => {
        if (res.data.code === 1) {
          this.categoryOptions = res.data.data
        }
      })
      this.pageQuery()
    },
    //分页查询
    pageQuery() {
      const query = { page: this.page, pageSize: this.pageSize, name: this.name, categoryId: this.categoryId, status: this.status }
      getSetmealPage(query).then((result) => {
        if (result.data.code === 1) {
          this.total = result.data.data.total
          this.records = result.data.data.records
        }
      })
    },
    sizeChange(pageSize) {
      this.pageSize = pageSize
      this.pageQuery()
    },
    currentChange(page) {
      this.page = page
      this.pageQuery()
    },
    //启用禁用员工账号
    handleStartOrStop(row) {
      const dto = { status: !row.status ? 1 : 0, id: row.id }
      enableOrDisableSetmeal(dto).then(res => {
        if (res.data.code === 1) {
          this.$message.success('套餐售卖状态修改成功!')
          this.pageQuery()
        }
      }).catch(err => {
        this.$message.error('请求出错了：' + err.message)
      })
    },
    //新建套餐按钮，跳转至新增修改套餐页面
    handleAddEmp() {
      this.$router.push("/setmeal/add")
    },
    //编辑套餐
    handleEditEmp(row) {
      this.$router.push("/setmeal/add?id=" + row.id)
    },
    //表格选中时
    handleSelectionChange(row) {
      let checkArr = []
      row.forEach(element => {
        checkArr.push(element.id)
      });
      this.checkList = checkArr
    },
    //批量删除
    deleteHandle(type: string, id: any) {
      if (type === '批量' && id === null) {
        if (this.checkList.length === 0) {
          return this.$message.error('请选择删除对象')
        }
      }
      this.$confirm('确认删除该菜品, 是否继续?', '确定删除', {
        confirmButtonText: '删除',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(() => {
        deleteSetmeal(type === '批量' ? this.checkList.join(',') : id)
          .then(res => {
            if (res && res.data && res.data.code === 1) {
              this.$message.success('删除成功！')
              this.init()
            } else {
              this.$message.error(res.data.msg)
            }
          })
          .catch(err => {
            this.$message.error('请求出错了：' + err.message)
          })
      })
    }
  },
  created() {
    this.init();
  }
}
</script>
<style lang="scss">
.el-table-column--selection .cell {
  padding-left: 10px;
}
</style>
<style lang="scss" scoped>
.dashboard {
  &-container {
    margin: 30px;

    .container {
      background: #fff;
      position: relative;
      z-index: 1;
      padding: 30px 28px;
      border-radius: 4px;

      .tableBar {
        margin-bottom: 20px;

        .tableLab {
          float: right;

          span {
            cursor: pointer;
            display: inline-block;
            font-size: 14px;
            padding: 0 20px;
            color: $gray-2;
          }
        }
      }

      .tableBox {
        width: 100%;
        border: 1px solid $gray-5;
        border-bottom: 0;
      }

      .pageList {
        text-align: center;
        margin-top: 30px;
      }

      //查询黑色按钮样式
      .normal-btn {
        background: #333333;
        color: white;
        margin-left: 20px;
      }
    }
  }
}
</style>
