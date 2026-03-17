import type { Result, PageResult } from './types'
import { http } from './http'

export type Dept = { id: number; name: string; createTime: string; updateTime: string }

export type EmpRow = {
  id: number
  username: string
  name: string
  gender: number
  image?: string
  job?: number
  salary?: number
  entryDate?: string
  deptId?: number
  deptName?: string
  createTime: string
  updateTime: string
}

export type EmpExpr = { id?: number; begin?: string; end?: string; company?: string; job?: string }

export type EmpDetail = {
  id: number
  username: string
  password?: string
  name: string
  gender: number
  image?: string
  job?: number
  salary?: number
  entryDate?: string
  deptId?: number
  phone?: string
  createTime: string
  updateTime: string
  exprList: EmpExpr[]
}

export type ClazzRow = {
  id: number
  name: string
  room?: string
  beginDate?: string
  endDate?: string
  masterId?: number
  masterName?: string
  status?: string
  subject?: number
  createTime: string
  updateTime: string
}

export type StudentRow = {
  id: number
  name: string
  no: string
  gender: number
  phone?: string
  degree?: number
  idCard?: string
  isCollege?: number
  address?: string
  graduationDate?: string
  violationCount: number
  violationScore: number
  clazzId?: number
  clazzName?: string
  createTime: string
  updateTime: string
}

export type LoginResp = { id: number; username: string; name: string; token: string }

export type NameValue = { name: string; value: number }
export type ReportList = { clazzList: string[]; dataList: number[] }

export type OperateLog = {
  id: number
  operateEmpId?: number
  operateEmpName?: string
  operateTime: string
  className: string
  methodName: string
  methodParams?: string
  returnValue?: string
  costTime: number
}

export const api = {
  // auth
  login: (payload: { username: string; password: string }) =>
    http.post<Result<LoginResp>>('/login', payload).then((r) => r.data),

  // depts
  listDepts: () => http.get<Result<Dept[]>>('/depts').then((r) => r.data),
  addDept: (payload: { name: string }) => http.post<Result<null>>('/depts', payload).then((r) => r.data),
  updateDept: (payload: { id: number; name: string }) =>
    http.put<Result<null>>('/depts', payload).then((r) => r.data),
  deleteDept: (id: number) => http.delete<Result<null>>('/depts', { params: { id } }).then((r) => r.data),
  getDept: (id: number) => http.get<Result<Dept>>(`/depts/${id}`).then((r) => r.data),

  // emps
  pageEmps: (params: any) => http.get<Result<PageResult<EmpRow>>>('/emps', { params }).then((r) => r.data),
  deleteEmps: (ids: number[]) =>
    http.delete<Result<null>>('/emps', { params: { ids: ids.join(',') } }).then((r) => r.data),
  addEmp: (payload: any) => http.post<Result<null>>('/emps', payload).then((r) => r.data),
  updateEmp: (payload: any) => http.put<Result<null>>('/emps', payload).then((r) => r.data),
  getEmp: (id: number) => http.get<Result<EmpDetail>>(`/emps/${id}`).then((r) => r.data),
  listAllEmps: () => http.get<Result<any[]>>('/emps/list').then((r) => r.data),

  // clazzs
  pageClazzs: (params: any) => http.get<Result<PageResult<ClazzRow>>>('/clazzs', { params }).then((r) => r.data),
  addClazz: (payload: any) => http.post<Result<null>>('/clazzs', payload).then((r) => r.data),
  updateClazz: (payload: any) => http.put<Result<null>>('/clazzs', payload).then((r) => r.data),
  getClazz: (id: number) => http.get<Result<any>>(`/clazzs/${id}`).then((r) => r.data),
  deleteClazz: (id: number) => http.delete<Result<null>>(`/clazzs/${id}`).then((r) => r.data),
  listAllClazzs: () => http.get<Result<any[]>>('/clazzs/list').then((r) => r.data),

  // students
  pageStudents: (params: any) =>
    http.get<Result<PageResult<StudentRow>>>('/students', { params }).then((r) => r.data),
  addStudent: (payload: any) => http.post<Result<null>>('/students', payload).then((r) => r.data),
  updateStudent: (payload: any) => http.put<Result<null>>('/students', payload).then((r) => r.data),
  getStudent: (id: number) => http.get<Result<any>>(`/students/${id}`).then((r) => r.data),
  deleteStudents: (ids: number[]) => http.delete<Result<null>>(`/students/${ids.join(',')}`).then((r) => r.data),
  violation: (id: number, score: number) =>
    http.put<Result<null>>(`/students/violation/${id}/${score}`).then((r) => r.data),

  // report
  empGenderData: () => http.get<Result<NameValue[]>>('/report/empGenderData').then((r) => r.data),
  empJobData: () => http.get<Result<{ jobList: string[]; dataList: number[] }>>('/report/empJobData').then((r) => r.data),
  studentDegreeData: () => http.get<Result<NameValue[]>>('/report/studentDegreeData').then((r) => r.data),
  studentCountData: () => http.get<Result<ReportList>>('/report/studentCountData').then((r) => r.data),

  // logs
  pageLogs: (params: { page: number; pageSize: number }) =>
    http.get<Result<PageResult<OperateLog>>>('/log/page', { params }).then((r) => r.data),

  // upload
  upload: (file: File) => {
    const fd = new FormData()
    fd.append('file', file)
    return http.post<Result<string>>('/upload', fd, { headers: { 'Content-Type': 'multipart/form-data' } }).then((r) => r.data)
  },
}

