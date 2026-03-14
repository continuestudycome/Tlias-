<template>
  <el-card shadow="never">
    <div class="toolbar">
      <div class="title">班级管理</div>
      <el-button type="primary" @click="openAdd">新增班级</el-button>
    </div>

    <el-form inline class="filters" @submit.prevent>
      <el-form-item label="班级名称">
        <el-input v-model="query.name" clearable @change="doQuery" />
      </el-form-item>
      <el-form-item label="时间范围">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          value-format="YYYY-MM-DD"
          start-placeholder="开始"
          end-placeholder="结束"
          @change="onDateChange"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table :data="rows" v-loading="loading" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="班级名称" min-width="160" />
      <el-table-column prop="room" label="教室" width="120" />
      <el-table-column prop="beginDate" label="开班日期" width="120" />
      <el-table-column prop="endDate" label="结班日期" width="120" />
      <el-table-column prop="masterName" label="班主任" width="120" />
      <el-table-column prop="status" label="状态" width="100" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row.id)">编辑</el-button>
          <el-popconfirm title="确定删除该班级吗？" @confirm="onDelete(row.id)">
            <template #reference>
              <el-button size="small" type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>

    <div class="pager">
      <el-pagination
        background
        layout="total, prev, pager, next, sizes"
        :total="total"
        v-model:current-page="query.page"
        v-model:page-size="query.pageSize"
        @current-change="fetchPage"
        @size-change="fetchPage"
      />
    </div>
  </el-card>

  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="640px">
    <el-form :model="form" ref="formRef" label-width="90px">
      <el-form-item label="班级名称" prop="name" :rules="[{ required: true, message: '必填', trigger: 'blur' }]">
        <el-input v-model="form.name" />
      </el-form-item>
      <el-form-item label="教室">
        <el-input v-model="form.room" />
      </el-form-item>
      <el-form-item label="时间">
        <el-date-picker
          v-model="formRange"
          type="daterange"
          value-format="YYYY-MM-DD"
          start-placeholder="开班"
          end-placeholder="结班"
          style="width: 100%"
          @change="onFormDateChange"
        />
      </el-form-item>
      <el-form-item label="班主任">
        <el-select v-model="form.masterId" clearable style="width: 100%">
          <el-option v-for="e in emps" :key="e.id" :value="e.id" :label="e.name" />
        </el-select>
      </el-form-item>
      <el-form-item label="学科">
        <el-input-number v-model="form.subject" :min="1" style="width: 100%" />
      </el-form-item>
    </el-form>
    <template #footer>
      <el-button @click="dialogVisible = false">取消</el-button>
      <el-button type="primary" :loading="saving" @click="onSave">保存</el-button>
    </template>
  </el-dialog>
</template>

<script setup lang="ts">
import { onMounted, reactive, ref } from 'vue'
import type { FormInstance } from 'element-plus'
import { ElMessage } from 'element-plus'
import { api, type ClazzRow } from '../api'

const loading = ref(false)
const saving = ref(false)
const rows = ref<ClazzRow[]>([])
const total = ref(0)

const query = reactive<any>({ name: '', begin: undefined, end: undefined, page: 1, pageSize: 10 })
const dateRange = ref<[string, string] | null>(null)

const emps = ref<any[]>([])

const dialogVisible = ref(false)
const dialogTitle = ref('新增班级')
const formRef = ref<FormInstance>()
const form = reactive<any>({
  id: undefined,
  name: '',
  room: '',
  beginDate: '',
  endDate: '',
  masterId: undefined,
  subject: undefined,
})
const formRange = ref<[string, string] | null>(null)

async function fetchPage() {
  loading.value = true
  try {
    const res = await api.pageClazzs(query)
    if (res.code !== 1) return ElMessage.error(res.msg || '加载失败')
    rows.value = res.data.rows
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

function doQuery() {
  query.page = 1
  fetchPage()
}

function onDateChange(val: any) {
  if (!val) {
    query.begin = undefined
    query.end = undefined
  } else {
    query.begin = val[0]
    query.end = val[1]
  }
  doQuery()
}

function reset() {
  query.name = ''
  query.begin = undefined
  query.end = undefined
  dateRange.value = null
  doQuery()
}

async function fetchEmps() {
  const res = await api.listAllEmps()
  if (res.code === 1) emps.value = res.data
}

function openAdd() {
  dialogTitle.value = '新增班级'
  Object.assign(form, {
    id: undefined,
    name: '',
    room: '',
    beginDate: '',
    endDate: '',
    masterId: undefined,
    subject: undefined,
  })
  formRange.value = null
  dialogVisible.value = true
}

async function openEdit(id: number) {
  dialogTitle.value = '编辑班级'
  const res = await api.getClazz(id)
  if (res.code !== 1) return ElMessage.error(res.msg || '加载失败')
  Object.assign(form, res.data)
  formRange.value = form.beginDate && form.endDate ? [form.beginDate, form.endDate] : null
  dialogVisible.value = true
}

function onFormDateChange(val: any) {
  if (!val) {
    form.beginDate = ''
    form.endDate = ''
  } else {
    form.beginDate = val[0]
    form.endDate = val[1]
  }
}

async function onSave() {
  await formRef.value?.validate()
  saving.value = true
  try {
    const payload = { ...form }
    const res = form.id ? await api.updateClazz(payload) : await api.addClazz(payload)
    if (res.code !== 1) return ElMessage.error(res.msg || '保存失败')
    ElMessage.success('保存成功')
    dialogVisible.value = false
    fetchPage()
  } finally {
    saving.value = false
  }
}

async function onDelete(id: number) {
  const res = await api.deleteClazz(id)
  if (res.code !== 1) return ElMessage.error(res.msg || '删除失败')
  ElMessage.success('删除成功')
  fetchPage()
}

onMounted(() => {
  fetchEmps()
  fetchPage()
})
</script>

<style scoped>
.toolbar {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 12px;
}
.title {
  font-weight: 700;
}
.filters {
  margin-bottom: 10px;
}
.pager {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
}
</style>

