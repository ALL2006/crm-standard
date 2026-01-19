import Vue from 'vue'
import Vuex from 'vuex'
import { getToken, setToken, removeToken, getUserInfo, setUserInfo, removeUserInfo } from '@/utils'

Vue.use(Vuex)

export default new Vuex.Store({
  state: {
    token: getToken(),
    userInfo: getUserInfo()
  },

  mutations: {
    SET_TOKEN(state, token) {
      state.token = token
      setToken(token)
    },
    REMOVE_TOKEN(state) {
      state.token = null
      removeToken()
    },
    SET_USER_INFO(state, userInfo) {
      state.userInfo = userInfo
      setUserInfo(userInfo)
    },
    REMOVE_USER_INFO(state) {
      state.userInfo = null
      removeUserInfo()
    }
  },

  actions: {
    login({ commit }, { token, userInfo }) {
      commit('SET_TOKEN', token)
      commit('SET_USER_INFO', userInfo)
    },
    logout({ commit }) {
      commit('REMOVE_TOKEN')
      commit('REMOVE_USER_INFO')
    }
  },

  getters: {
    isLogin: state => !!state.token,
    isAdmin: state => state.userInfo && state.userInfo.role === 'ADMIN'
  }
})
