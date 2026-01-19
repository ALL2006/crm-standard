<template>
  <div class="page-container">
    <div class="page-header">
      <h2 class="page-title">客户管理</h2>
      <el-button type="primary" icon="el-icon-plus" @click="handleAdd">添加客户</el-button>
    </div>

    <!-- 搜索表单 -->
    <el-card class="search-card">
      <el-form :model="searchForm" inline>
        <el-form-item label="客户名称">
          <el-input v-model="searchForm.customerName" placeholder="请输入客户名称" clearable></el-input>
        </el-form-item>
        <el-form-item label="客户类型">
          <el-select v-model="searchForm.customerType" placeholder="请选择类型" clearable>
            <el-option v-for="(item, key) in CUSTOMER_TYPE" :key="key" :label="item.name" :value="parseInt(key)"></el-option>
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
        <el-table-column prop="phone" label="联系电话" width="120"></el-table-column>
        <el-table-column prop="wechat" label="微信号" width="120"></el-table-column>
        <el-table-column prop="email" label="邮箱" min-width="150"></el-table-column>
        <el-table-column prop="industry" label="行业" width="100"></el-table-column>
        <el-table-column prop="customerType" label="客户类型" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="CUSTOMER_TYPE[scope.row.customerType]?.type">
              {{ CUSTOMER_TYPE[scope.row.customerType]?.name }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="sourceChannel" label="来源渠道" width="100" align="center">
          <template slot-scope="scope">
            <el-tag :type="SOURCE_CHANNEL[scope.row.sourceChannel]?.type">
              {{ SOURCE_CHANNEL[scope.row.sourceChannel]?.name }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column prop="region" label="地区" width="100"></el-table-column>
        <el-table-column prop="createSalesmanName" label="创建人" width="100"></el-table-column>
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
    <el-dialog :title="dialogTitle" :visible.sync="dialogVisible" width="600px">
      <el-form :model="form" :rules="rules" ref="form" label-width="100px">
        <el-form-item label="客户名称" prop="customerName">
          <el-input v-model="form.customerName" placeholder="请输入客户名称"></el-input>
        </el-form-item>
        <el-form-item label="联系电话" prop="phone">
          <el-input v-model="form.phone" placeholder="请输入联系电话"></el-input>
        </el-form-item>
        <el-form-item label="微信号">
          <el-input v-model="form.wechat" placeholder="请输入微信号"></el-input>
        </el-form-item>
        <el-form-item label="邮箱">
          <el-input v-model="form.email" placeholder="请输入邮箱"></el-input>
        </el-form-item>
        <el-form-item label="行业">
          <el-select v-model="form.industry" placeholder="请选择行业" style="width: 100%">
            <el-option v-for="item in INDUSTRY_TYPE" :key="item" :label="item" :value="item"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="客户类型" prop="customerType">
          <el-select v-model="form.customerType" placeholder="请选择类型" style="width: 100%">
            <el-option v-for="(item, key) in CUSTOMER_TYPE" :key="key" :label="item.name" :value="parseInt(key)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="来源渠道" prop="sourceChannel">
          <el-select v-model="form.sourceChannel" placeholder="请选择渠道" style="width: 100%">
            <el-option v-for="(item, key) in SOURCE_CHANNEL" :key="key" :label="item.name" :value="parseInt(key)"></el-option>
          </el-select>
        </el-form-item>
        <el-form-item label="地区">
          <el-select v-model="form.region" placeholder="请选择地区" style="width: 100%" filterable>
            <el-option v-for="item in REGIONS" :key="item" :label="item" :value="item"></el-option>
          </el-select>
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
import { getCustomerPage, createCustomer, updateCustomer, deleteCustomer } from '@/api'
import { CUSTOMER_TYPE, SOURCE_CHANNEL, INDUSTRY_TYPE, REGIONS } from '@/utils'

export default {
  name: 'Customer',
  data() {
    return {
      CUSTOMER_TYPE,
      SOURCE_CHANNEL,
      INDUSTRY_TYPE,
      REGIONS,
      searchForm: {
        current: 1,
        size: 10,
        customerName: '',
        customerType: null
      },
      tableData: [],
      total: 0,
      loading: false,
      dialogVisible: false,
      dialogTitle: '添加客户',
      form: {
        customerId: null,
        customerName: '',
        phone: '',
        wechat: '',
        email: '',
        industry: '',
        customerType: 0,
        sourceChannel: 0,
        region: ''
      },
      rules: {
        customerName: [
          { required: true, message: '请输入客户名称', trigger: 'blur' }
        ],
        phone: [
          { required: true, message: '请输入联系电话', trigger: 'blur' },
          { pattern: /^1[3-9]\d{9}$/, message: '手机号格式不正确', trigger: 'blur' }
        ],
        customerType: [
          { required: true, message: '请选择客户类型', trigger: 'change' }
        ],
        sourceChannel: [
          { required: true, message: '请选择来源渠道', trigger: 'change' }
        ]
      }
    }
  },
  methods: {
    loadData() {
      this.loading = true
      getCustomerPage(this.searchForm).then(res => {
        this.tableData = res.data.records
        this.total = res.data.total
      }).finally(() => {
        this.loading = false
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
        customerName: '',
        customerType: null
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
      this.dialogTitle = '添加客户'
      this.form = {
        customerId: null,
        customerName: '',
        phone: '',
        wechat: '',
        email: '',
        industry: '',
        customerType: 0,
        sourceChannel: 0,
        region: ''
      }
      this.dialogVisible = true
    },
    handleEdit(row) {
      this.dialogTitle = '编辑客户'
      this.form = { ...row }
      this.dialogVisible = true
    },
    handleSubmit() {
      this.$refs.form.validate(valid => {
        if (valid) {
          const request = this.form.customerId ? updateCustomer(this.form) : createCustomer(this.form)
          request.then(() => {
            this.$message.success(this.form.customerId ? '编辑成功' : '添加成功')
            this.dialogVisible = false
            this.loadData()
          })
        }
      })
    },
    handleDelete(row) {
      this.$confirm('确定要删除该客户吗？', '提示', {
        type: 'warning'
      }).then(() => {
        deleteCustomer(row.customerId).then(() => {
          this.$message.success('删除成功')
          this.loadData()
        })
      })
    }
  },
  mounted() {
    this.loadData()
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
