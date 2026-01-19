import Cookies from 'js-cookie'

const TOKEN_KEY = 'token'
const USER_KEY = 'userInfo'

export function getToken() {
  return Cookies.get(TOKEN_KEY)
}

export function setToken(token) {
  Cookies.set(TOKEN_KEY, token)
}

export function removeToken() {
  Cookies.remove(TOKEN_KEY)
}

export function getUserInfo() {
  const userInfo = localStorage.getItem(USER_KEY)
  return userInfo ? JSON.parse(userInfo) : null
}

export function setUserInfo(userInfo) {
  localStorage.setItem(USER_KEY, JSON.stringify(userInfo))
}

export function removeUserInfo() {
  localStorage.removeItem(USER_KEY)
}

export function formatDate(date, format = 'YYYY-MM-DD HH:mm:ss') {
  if (!date) return ''
  const d = new Date(date)
  const year = d.getFullYear()
  const month = String(d.getMonth() + 1).padStart(2, '0')
  const day = String(d.getDate()).padStart(2, '0')
  const hour = String(d.getHours()).padStart(2, '0')
  const minute = String(d.getMinutes()).padStart(2, '0')
  const second = String(d.getSeconds()).padStart(2, '0')

  return format
    .replace('YYYY', year)
    .replace('MM', month)
    .replace('DD', day)
    .replace('HH', hour)
    .replace('mm', minute)
    .replace('ss', second)
}

export function formatCurrency(amount) {
  if (amount === null || amount === undefined) return '0.00'
  return Number(amount).toLocaleString('zh-CN', {
    minimumFractionDigits: 2,
    maximumFractionDigits: 2
  })
}

// 客户类型
export const CUSTOMER_TYPE = {
  0: { name: '潜在客户', type: 'info' },
  1: { name: '正式客户', type: 'warning' },
  2: { name: '忠诚客户', type: 'success' }
}

// 来源渠道
export const SOURCE_CHANNEL = {
  0: { name: '线上', type: '' },
  1: { name: '线下', type: '' },
  2: { name: '转介绍', type: 'success' },
  3: { name: '投放', type: 'warning' }
}

// 跟进方式
export const FOLLOW_METHOD = {
  0: { name: '电话', icon: 'el-icon-phone' },
  1: { name: '面谈', icon: 'el-icon-user' },
  2: { name: '微信', icon: 'el-icon-chat-dot-round' },
  3: { name: '邮件', icon: 'el-icon-message' }
}

// 跟进状态
export const FOLLOW_STATUS = {
  0: { name: '待跟进', type: 'info' },
  1: { name: '跟进中', type: 'warning' },
  2: { name: '已成交', type: 'success' },
  3: { name: '已流失', type: 'danger' },
  4: { name: '暂停跟进', type: 'info' }
}

// 互动类型
export const INTERACTION_TYPE = {
  0: { name: '节日问候', icon: 'el-icon-present' },
  1: { name: '生日祝福', icon: 'el-icon-present' },
  2: { name: '活动邀请', icon: 'el-icon-tickets' },
  3: { name: '售后反馈', icon: 'el-icon-service' }
}

// 客户满意度
export const SATISFACTION = {
  0: { name: '不满意', type: 'danger' },
  1: { name: '一般', type: 'warning' },
  2: { name: '满意', type: 'success' }
}

// 行业类型
export const INDUSTRY_TYPE = [
  '互联网',
  '教育',
  '金融',
  '电商',
  '医疗',
  '制造',
  '房地产',
  '其他'
]

// 地区列表
export const REGIONS = [
  '北京市',
  '上海市',
  '广州市',
  '深圳市',
  '杭州市',
  '成都市',
  '武汉市',
  '西安市',
  '南京市',
  '其他'
]
