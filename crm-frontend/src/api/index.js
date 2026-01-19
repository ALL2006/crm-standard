import request from '@/utils/request'

// 用户认证
export function login(data) {
  return request({
    url: '/auth/login',
    method: 'post',
    data
  })
}

export function getCurrentSalesman() {
  return request({
    url: '/salesman/current',
    method: 'get'
  })
}

// 客户管理
export function getCustomerPage(params) {
  return request({
    url: '/customer/page',
    method: 'get',
    params
  })
}

export function getCustomerById(id) {
  return request({
    url: '/customer/' + id,
    method: 'get'
  })
}

export function createCustomer(data) {
  return request({
    url: '/customer',
    method: 'post',
    data
  })
}

export function updateCustomer(data) {
  return request({
    url: '/customer',
    method: 'put',
    data
  })
}

export function deleteCustomer(id) {
  return request({
    url: '/customer/' + id,
    method: 'delete'
  })
}

export function getAllCustomers() {
  return request({
    url: '/customer/all',
    method: 'get'
  })
}

// 跟进记录
export function getFollowRecordPage(params) {
  return request({
    url: '/follow/page',
    method: 'get',
    params
  })
}

export function getFollowRecordsByCustomerId(customerId) {
  return request({
    url: '/follow/customer/' + customerId,
    method: 'get'
  })
}

export function createFollowRecord(data) {
  return request({
    url: '/follow',
    method: 'post',
    data
  })
}

export function updateFollowRecord(data) {
  return request({
    url: '/follow',
    method: 'put',
    data
  })
}

export function deleteFollowRecord(id) {
  return request({
    url: '/follow/' + id,
    method: 'delete'
  })
}

// 客户标签
export function getTagsByCustomerId(customerId) {
  return request({
    url: '/customer-tag/customer/' + customerId,
    method: 'get'
  })
}

export function addTag(data) {
  return request({
    url: '/customer-tag',
    method: 'post',
    data
  })
}

export function removeTag(tagId) {
  return request({
    url: '/customer-tag/' + tagId,
    method: 'delete'
  })
}

// 互动记录
export function getInteractionsByCustomerId(customerId) {
  return request({
    url: '/interaction/customer/' + customerId,
    method: 'get'
  })
}

export function createInteraction(data) {
  return request({
    url: '/interaction',
    method: 'post',
    data
  })
}

// 数据统计
export function getStatisticsData() {
  return request({
    url: '/statistics/overview',
    method: 'get'
  })
}
