import request from '@/utils/request'
/**
 *
 * 员工管理
 *
 **/
// 登录
export const login = (data: any) =>
  request({
    'url': '/employee/login',
    'method': 'post',
    data: data
  })

// 退出
export const userLogout = (params: any) =>
  request({
    'url': `/employee/logout`,
    'method': 'post',
    params
  })
//分页查询
export const getEmployeeList = (params: any) =>
  request({
    'url': `/employee/page`,
    'method': 'get',
    params
  })
//启用禁用
export const startOrStop = (params: any) =>
  request({
    'url': `/employee/status/${!params.status ? 1 : 0}`,
    'method': 'post',
    params: { id: params.id }
  })
//添加员工
export const addEmp = (data: any) =>
  request({
    'url': `/employee`,
    'method': 'post',
    data
  })
//根据id查员工
export const getEmp = (params: any, successCallback, errCallback) =>
  request({
    'url': `/employee/${params.id}`,
    'method': 'get',
  }).then(res => successCallback(res)).catch(err => errCallback(err))
//编辑员工
export const editEmp = (data: any, successCallback, errCallback) =>
  request({
    'url': `/employee`,
    'method': 'put',
    data
  }).then(res => successCallback(res)).catch(err => errCallback(err))
