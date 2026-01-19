<template>
  <div class="dashboard-container">
    <!-- 概览数据 -->
    <el-row :gutter="20" class="stat-row">
      <el-col :span="6">
        <div class="stat-card blue">
          <div class="stat-label">总客户数</div>
          <div class="stat-value">{{ overview.totalCustomers || 0 }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card green">
          <div class="stat-label">跟进记录</div>
          <div class="stat-value">{{ overview.totalFollows || 0 }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card orange">
          <div class="stat-label">正式客户</div>
          <div class="stat-value">{{ overview.formalCustomers || 0 }}</div>
        </div>
      </el-col>
      <el-col :span="6">
        <div class="stat-card red">
          <div class="stat-label">忠诚客户</div>
          <div class="stat-value">{{ overview.loyalCustomers || 0 }}</div>
        </div>
      </el-col>
    </el-row>

    <!-- 图表区域 -->
    <el-row :gutter="20" class="chart-row">
      <el-col :span="12">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>客户类型分布</span>
          </div>
          <div ref="customerTypeChart" style="height: 300px"></div>
        </el-card>
      </el-col>
      <el-col :span="12">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>来源渠道分布</span>
          </div>
          <div ref="sourceChart" style="height: 300px"></div>
        </el-card>
      </el-col>
    </el-row>

    <el-row :gutter="20" class="chart-row">
      <el-col :span="24">
        <el-card class="chart-card">
          <div slot="header" class="card-header">
            <span>跟进状态统计</span>
          </div>
          <div ref="followStatusChart" style="height: 350px"></div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script>
import * as echarts from 'echarts'
import { getStatisticsData } from '@/api'

export default {
  name: 'Dashboard',
  data() {
    return {
      overview: {},
      customerTypeList: [],
      sourceChannelList: [],
      followStatusList: []
    }
  },
  methods: {
    loadData() {
      getStatisticsData().then(res => {
        const data = res.data
        this.overview = data.overview
        this.customerTypeList = data.customerTypeList
        this.sourceChannelList = data.sourceChannelList
        this.followStatusList = data.followStatusList

        this.$nextTick(() => {
          this.initCustomerTypeChart()
          this.initSourceChart()
          this.initFollowStatusChart()
        })
      })
    },
    initCustomerTypeChart() {
      const chart = echarts.init(this.$refs.customerTypeChart)
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            type: 'pie',
            radius: '60%',
            data: this.customerTypeList.map(item => ({
              value: item.count,
              name: item.typeName
            })),
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      chart.setOption(option)
    },
    initSourceChart() {
      const chart = echarts.init(this.$refs.sourceChart)
      const option = {
        tooltip: {
          trigger: 'item',
          formatter: '{b}: {c} ({d}%)'
        },
        legend: {
          orient: 'vertical',
          left: 'left'
        },
        series: [
          {
            type: 'pie',
            radius: '60%',
            data: this.sourceChannelList.map(item => ({
              value: item.count,
              name: item.channelName
            })),
            emphasis: {
              itemStyle: {
                shadowBlur: 10,
                shadowOffsetX: 0,
                shadowColor: 'rgba(0, 0, 0, 0.5)'
              }
            }
          }
        ]
      }
      chart.setOption(option)
    },
    initFollowStatusChart() {
      const chart = echarts.init(this.$refs.followStatusChart)
      const option = {
        tooltip: {
          trigger: 'axis',
          axisPointer: {
            type: 'shadow'
          }
        },
        xAxis: {
          type: 'category',
          data: this.followStatusList.map(item => item.statusName)
        },
        yAxis: {
          type: 'value',
          name: '数量'
        },
        series: [
          {
            name: '跟进记录数',
            type: 'bar',
            data: this.followStatusList.map(item => item.count),
            itemStyle: {
              color: function(params) {
                const colors = ['#909399', '#e6a23c', '#67c23a', '#f56c6c', '#909399']
                return colors[params.dataIndex]
              }
            }
          }
        ]
      }
      chart.setOption(option)
    }
  },
  mounted() {
    this.loadData()
  }
}
</script>

<style scoped>
.dashboard-container {
  padding: 20px;
}

.stat-row {
  margin-bottom: 20px;
}

.chart-row {
  margin-bottom: 20px;
}

.chart-card {
  height: 100%;
}

.card-header {
  font-size: 16px;
  font-weight: 500;
  color: #333;
}
</style>
