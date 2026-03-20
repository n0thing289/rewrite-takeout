<template>
  <div class="dashboard-container">
    <div class="container">
      <div class="tableBar">
        <label style="margin-right: 5px;">员工姓名: </label>
        <el-input v-model="name" placeholder="请输入员工姓名" style="width: 15%;" clearable></el-input>
        <el-button type="primary" style="margin-left: 15px;" @click="pageQuery()">查询</el-button>
        <el-button type="primary" style="float: right;" @click="handleAddEmp()"> + 添加员工</el-button>
      </div>
      <el-table :data="records" border stripe>
        <el-table-column prop="name" label="员工姓名" />
        <el-table-column prop="username" label="账号" />
        <el-table-column prop="phone" label="手机号" />
        <el-table-column prop="status" label="账号状态">
          <template slot-scope="scope">{{ scope.row.status === 0 ? "禁用" : "启用" }}</template>
        </el-table-column>
        <el-table-column prop="updateTime" label="最后操作时间" />
        <el-table-column label="操作">
          <template slot-scope="scope">
            <el-button type="primary" @click="handleEditEmp(scope.row)">修改</el-button>
            <el-button type="primary" @click="handleStartOrStop(scope.row)">{{ scope.row.status === 1 ? "禁用" : "启用"
              }}</el-button>
          </template>
        </el-table-column>
      </el-table>
    </div>
    <el-pagination @size-change="sizeChange" @current-change="currentChange" :current-page="page"
      :page-sizes="[10, 20, 30, 40]" :page-size="pageSize" layout="total, sizes, prev, pager, next, jumper"
      :total="total" background>
      :pager-count="7"
      class="pageList">
    </el-pagination>

  </div>
</template>
<script lang="ts">
import { getEmployeeList, startOrStop } from "@/api/employee";
export default {
  data() {
    return {
      name: '',
      page: 1,
      pageSize: 10,
      total: 10,
      records: []
    }
  },

  methods: {
    pageQuery() {
      let dto = { name: this.name, page: this.page, pageSize: this.pageSize }
      getEmployeeList(dto).then(res => {
        if (res.data.code === 1) {
          this.total = res.data.data.totals
          this.records = res.data.data.records
        }
      }).catch(err => {
        this.$message.error('请求出错了：' + err.message)
      })
    },
    //pageSize变化触发
    sizeChange(pageSize) {
      this.pageSize = pageSize
      this.pageQuery()
    },
    //page发生变化时触发
    currentChange(page) {
      this.page = page
      this.pageQuery()
    },
    //启用禁用员工账号
    handleStartOrStop(row) {
      if (row.username === 'admin') {
        this.$message.error('admin为系统管理员账号, 无法修改!')
        return
      }
      //弹出确认提示框
      this.$confirm('确认要修改当前员工账号的状态吗', '提示', {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning'
      }).then(
        startOrStop(row).then(res => {
          if (res.data.code === 1) {
            this.$message.success('员工账号状态修改成功!')
            this.pageQuery()
          }
        }).catch(err => {
          this.$message.error('请求出错了：' + err.message)
        })
      )
    },
    //添加员工页面
    handleAddEmp() {
      this.$router.push("/employee/add")
    },
    //编辑员工页面
    handleEditEmp(row) {
      if (row.username === 'admin') {
        this.$message.error('admin为系统管理员账号, 无法修改!')
        return
      }
      this.$router.push({ path: "/employee/add", query: { id: row.id } })
    }
  },
  created() {
    this.pageQuery()
  }
}
</script>

<style lang="scss" scoped>
.disabled-text {
  color: #bac0cd !important;
}
</style>
