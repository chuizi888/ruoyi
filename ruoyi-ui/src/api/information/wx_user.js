import request from '@/utils/request'

// 查询小程序用户列表
export function listWx_user(query) {
  return request({
    url: '/information/wx_user/list',
    method: 'get',
    params: query
  })
}

// 查询小程序用户详细
export function getWx_user(id) {
  return request({
    url: '/information/wx_user/' + id,
    method: 'get'
  })
}

// 新增小程序用户
export function addWx_user(data) {
  return request({
    url: '/information/wx_user',
    method: 'post',
    data: data
  })
}

// 修改小程序用户
export function updateWx_user(data) {
  return request({
    url: '/information/wx_user',
    method: 'put',
    data: data
  })
}

// 删除小程序用户
export function delWx_user(id) {
  return request({
    url: '/information/wx_user/' + id,
    method: 'delete'
  })
}
