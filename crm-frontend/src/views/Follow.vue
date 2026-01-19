<template>
  <div class="page-container">
    <div class="page-header">
      <h2 class="page-title">跟进记录</h2>
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加跟进</el-button>
    </div>

    <!-- 搜索表单 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="客户">
          <el-select v-model="searchForm.customerId" placeholder="请选择客户" clearable filterable>
            <el-option v-for="item in customerList" :key="item.customerId" :label="item.customerName" :value="item.customerId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="el-icon-search" @click="handleSearch">搜索</el-button>
          <el-button icon="el-icon-refresh" @click="handleReset">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <!-- 数据表格 -->
    <el-card class="table-card">
      <el-table :data="tableData" border stripe v-loading="loading">
        <el-table-column type="index" label="序号" width="60" align="center"></el-table-column>
        <el-table-column prop="customerName" label="客户名称" min-width="120"></el-table-column>
        <el-table-column prop="followMethod" label="跟进方式" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="getFollowMethodTag(scope.row.followMethod)">
              <i :class="FOLLOW_METHOD[scope.row.followMethod]?.icon"></i>
              {{ FOLLOW_METHOD[scope.row.followMethod]?.name }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="followContent" label="跟进内容" min-width="200" show-overflow-tooltip></el-table-column>
        <el-table-column prop="customerDemand" label="客户需求" width="150" show-overflow-tooltip></el-table-column>
        <el-table-column prop="followPlan" label="后续计划" width="150" show-overflow-tooltip></el-table-column>
        <el-table-column prop="followStatus" label="跟进状态" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="FOLLOW_STATUS[scope.row.followStatus]?.type">
              {{ FOLLOW_STATUS[scope.row.followStatus]?.name }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="reminderTime" label="提醒时间" width="160">
          <template slot-scope="scope">
            {{ formatDate(scope.row.reminderTime, 'YYYY-MM-DD HH:mm') }}
          </template>
        </el-table-column>
        <el-table-column prop="followSalesmanName" label="跟进人" width="100"></el-table-column>
        <el-table-column prop="followTime" label="跟进时间" width="160">
          <template slot-scope="scope">
            {{ formatDate(scope.row.followTime) }}
          </template>
        </el-table-column>
        <el-table-column label="操作" width="150" align="center" fixed="right">
          <template slot-scope="scope">
            <el-button type="text" icon="el-icon-edit" @click="handleEdit(scope.row)">编辑</el-button>
            <el-button type="text" icon="el-icon-delete" style="color: #f56c6c" @click="handleDelete(scope.row)">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-pagination
        @size-change="handleSizeChange"
        @current-change="handleCurrentChange"
        :current-page="searchForm.current"
        :page-sizes="[10, 20, 50, 100]"
        :page-size="searchForm.size"
        layout="total, sizes, prev, pager, next, jumper"
        :total="total"
        style="margin-top: 20px; text-align: right"
      >
      </el-pagination>
    </el-card>

    <!-- 添加/编辑对话框 -->
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="650px">
      <el-form :model="form" :rules="rules" ref="form" label-width="110px">
        <el-form-item label="客户" prop="customerId">
          <el-select v-model="form.customerId" placeholder="请选择客户" filterable style="width: 100%">
            <el-option v-for="item in customerList" :key="item.customerId" :label="item.customerName" :value="item.customerId"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="跟进方式" prop="followMethod">
          <el-select v-model="form.followMethod" placeholder="请选择跟进方式" style="width: 100%">
            <el-option v-for="(item, key) in FOLLOW_METHOD" :key="key" :label="item.name" :value="parseInt(key)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="跟进时间" prop="followTime">
          <el-date-picker
            v-model="form.followTime"
            type="datetime"
            placeholder="选择跟进时间"
            style="width: 100%"
            value-format="yyyy-MM-dd HH:mm:ss"
          >
          </el-date-picker>
        </el-form-item>
        <el-form-item label="跟进内容" prop="followContent">
          <el-input v-model="form.followContent" type="textarea" :rows="3" placeholder="请输入跟进内容"></el-input>
        </el-form-item>
        <el-form-item label="客户需求">
          <el-input v-model="form.customerDemand" placeholder="请输入客户需求"></el-input>
        </el-form-item>
        <el-form-item label="后续计划">
          <el-input v-model="form.followPlan" placeholder="请输入后续计划"></el-input>
        </el-form-item>
        <el-form-item label="跟进状态" prop="followStatus">
          <el-select v-model="form.followStatus" placeholder="请选择跟进状态" style="width: 100%">
            <el-option v-for="(item, key) in FOLLOW_STATUS" :key="key" :label="item.name" :value="parseInt(key)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="流失原因" v-if="form.followStatus === 3">
          <el-input v-model="form.lossReason" placeholder="请输入流失原因"></el-input>
        </el-form-item>
        <el-form-item label="提醒时间">
          <el-date-picker
            v-model="form.reminderTime"
            type="datetime"
            placeholder="选择提醒时间"
            style="width: 100%"
            value-format="yyyy-MM-dd HH:mm:ss"
          >
          </el-date-picker>
        </el-form-item>
      </el-form>
      <div slot="footer">
        <el-button @click="dialogVisible = false">取消</el-button>
        <el-button type="primary" @click="handleSubmit">确定</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import { getFollowRecordPage, createFollowRecord, updateFollowRecord, deleteFollowRecord } from '@/api'
import { getAllCustomers } from '@/api'
import { formatDate, FOLLOW_METHOD, FOLLOW_STATUS } from '@/utils'

export default {
  name: 'Follow',
  data() {
    return {
      FOLLOW_METHOD,
      FOLLOW_STATUS,
      searchForm: {
        current: 1,
        size: 10,
        customerId: null
      },
      tableData: [],
      total: 0,
      loading: false,
      dialogVisible: false,
      dialogTitle: '添加跟进',
      customerList: [],
      form: {
        followId: null,
        customerId: null,
        followMethod: 0,
        followTime: null,
        followContent: '',
        customerDemand: '',
        followPlan: '',
        followStatus: 0,
        lossReason: '',
        reminderTime: null
      },
      rules: {
        customerId: [
          { required: true, message: '请选择客户', trigger: 'change' }
        ],
        followMethod: [
          { required: true, message: '请选择跟进方式', trigger: 'change' }
        ],
        followTime: [
          { required: true, message: '请选择跟进时间', trigger: 'change' }
        ],
        followContent: [
          { required: true, message: '请输入跟进内容', trigger: 'blur' }
        ],
        followStatus: [
          { required: true, message: '请选择跟进状态', trigger: 'change' }
        ]
      }
    }
  },
  methods: {
    formatDate,
    getFollowMethodTag(method) {
      const tags = { 0: '', 1: 'warning', 2: 'success', 3: 'info' }
      return tags[method] || ''
    },
    loadData() {
      this.loading = true
      getFollowRecordPage(this.searchForm).then(res => {
        this.tableData = res.data.records
        this.total = res.data.total
      }).finally(() => {
        this.loading = false
      })
    },
    loadCustomers() {
      getAllCustomers().then(res => {
        this.customerList = res.data
      })
    },
    handleSearch() {
      this.searchForm.current = 1
      this.loadData()
    },
    handleReset() {
      this.searchForm = {
        current: 1,
        size: 10,
        customerId: null
      }
      this.loadData()
    },
    handleSizeChange(val) {
      this.searchForm.size = val
      this.loadData()
    },
    handleCurrentChange(val) {
      this.searchForm.current = val
      this.loadData()
    },
    handleAdd() {
      this.dialogTitle = '添加跟进'
      this.form = {
        followId: null,
        customerId: null,
        followMethod: 0,
        followTime: null,
        followContent: '',
        customerDemand: '',
        followPlan: '',
        followStatus: 0,
        lossReason: '',
        reminderTime: null
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑跟进'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleSubmit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const request = this.form.followId ? updateFollowRecord(this.form) : createFollowRecord(this.form)
          request.then(() => {
            this.$message.success(this.form.followId ? '编辑成功' : '添加成功')
            this.dialogVisible = false
            this.loadData()
          })
        }
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该跟进记录吗？', '提示', {
        type: 'warning'
      }).then(() => {
        deleteFollowRecord(row.followId).then(() => {
          this.$message.success('删除成功')
          this.loadData()
        })
      })
    }
  },
  mounted() {
    this.loadData()
    this.loadCustomers()
  }
}
</script>

<style scoped>
.search-card {
  margin-bottom: 20px;
}

.table-card {
  min-height: 400px;
}
</style>
