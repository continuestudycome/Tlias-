<template>
  <el-card shadow="never">
    <div class="toolbar">
      <div class="title">学员管理</div>
      <div class="actions">
        <el-button type="primary" @click="openAdd">新增学员</el-button>
        <el-button type="danger" :disabled="selectedIds.length === 0" @click="onBatchDelete">批量删除</el-button>
      </div>
    </div>

    <el-form inline class="filters" @submit.prevent>
      <el-form-item label="姓名">
        <el-input v-model="query.name" clearable @change="doQuery" />
      </el-form-item>
      <el-form-item label="学历">
        <el-select v-model="query.degree" clearable placeholder="全部" style="width: 120px" @change="doQuery">
          <el-option :value="1" label="初中" />
          <el-option :value="2" label="高中" />
          <el-option :value="3" label="大专" />
          <el-option :value="4" label="本科" />
          <el-option :value="5" label="硕士" />
        </el-select>
      </el-form-item>
      <el-form-item label="班级">
        <el-select v-model="query.clazzId" clearable placeholder="全部" style="width: 180px" @change="doQuery">
          <el-option v-for="c in clazzs" :key="c.id" :value="c.id" :label="c.name" />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table :data="rows" v-loading="loading" border @selection-change="onSelection" row-key="id">
      <el-table-column type="selection" width="46" />
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="姓名" width="120" />
      <el-table-column prop="no" label="学号" width="140" />
      <el-table-column prop="gender" label="性别" width="80">
        <template #default="{ row }">{{ row.gender === 1 ? '男' : row.gender === 2 ? '女' : '-' }}</template>
      </el-table-column>
      <el-table-column prop="phone" label="手机号" width="140" />
      <el-table-column prop="degree" label="学历" width="100">
        <template #default="{ row }">{{ degreeName(row.degree) }}</template>
      </el-table-column>
      <el-table-column prop="clazzName" label="班级" min-width="140" />
      <el-table-column prop="violationCount" label="违纪次数" width="100" />
      <el-table-column prop="violationScore" label="违纪扣分" width="100" />
      <el-table-column label="操作" width="240" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row.id)">编辑</el-button>
          <el-button size="small" type="warning" @click="openViolation(row.id)">违纪</el-button>
          <el-popconfirm title="确定删除该学员吗？" @confirm="onDelete(row.id)">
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

  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="720px">
    <el-form :model="form" ref="formRef" label-width="90px">
      <el-row :gutter="12">
        <el-col :span="12">
          <el-form-item label="姓名" prop="name" :rules="[{ required: true, message: '必填', trigger: 'blur' }]">
            <el-input v-model="form.name" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学号" prop="no" :rules="[{ required: true, message: '必填', trigger: 'blur' }]">
            <el-input v-model="form.no" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="性别" prop="gender" :rules="[{ required: true, message: '必填', trigger: 'change' }]">
            <el-select v-model="form.gender" style="width: 100%">
              <el-option :value="1" label="男" />
              <el-option :value="2" label="女" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号">
            <el-input v-model="form.phone" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="学历">
            <el-select v-model="form.degree" clearable style="width: 100%">
              <el-option :value="1" label="初中" />
              <el-option :value="2" label="高中" />
              <el-option :value="3" label="大专" />
              <el-option :value="4" label="本科" />
              <el-option :value="5" label="硕士" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="班级">
            <el-select v-model="form.clazzId" clearable style="width: 100%">
              <el-option v-for="c in clazzs" :key="c.id" :value="c.id" :label="c.name" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="地址">
            <el-input v-model="form.address" />
          </el-form-item>
        </el-col>
      </el-row>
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
import { ElMessage, ElMessageBox } from 'element-plus'
import { api, type StudentRow } from '../api'

const loading = ref(false)
const saving = ref(false)
const rows = ref<StudentRow[]>([])
const total = ref(0)
const selectedIds = ref<number[]>([])

const clazzs = ref<any[]>([])

const query = reactive<any>({ name: '', degree: undefined, clazzId: undefined, page: 1, pageSize: 10 })

const dialogVisible = ref(false)
const dialogTitle = ref('新增学员')
const formRef = ref<FormInstance>()
const form = reactive<any>({
  id: undefined,
  name: '',
  no: '',
  gender: undefined,
  phone: '',
  degree: undefined,
  clazzId: undefined,
  address: '',
})

function degreeName(v: number) {
  return { 1: '初中', 2: '高中', 3: '大专', 4: '本科', 5: '硕士' }[v] || '-'
}

async function fetchClazzs() {
  const res = await api.listAllClazzs()
  if (res.code === 1) clazzs.value = res.data
}

async function fetchPage() {
  loading.value = true
  try {
    const res = await api.pageStudents(query)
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

function reset() {
  query.name = ''
  query.degree = undefined
  query.clazzId = undefined
  doQuery()
}

function onSelection(list: StudentRow[]) {
  selectedIds.value = list.map((i) => i.id)
}

function openAdd() {
  dialogTitle.value = '新增学员'
  Object.assign(form, { id: undefined, name: '', no: '', gender: undefined, phone: '', degree: undefined, clazzId: undefined, address: '' })
  dialogVisible.value = true
}

async function openEdit(id: number) {
  dialogTitle.value = '编辑学员'
  const res = await api.getStudent(id)
  if (res.code !== 1) return ElMessage.error(res.msg || '加载失败')
  Object.assign(form, res.data)
  dialogVisible.value = true
}

async function onSave() {
  await formRef.value?.validate()
  saving.value = true
  try {
    const payload = { ...form }
    const res = form.id ? await api.updateStudent(payload) : await api.addStudent(payload)
    if (res.code !== 1) return ElMessage.error(res.msg || '保存失败')
    ElMessage.success('保存成功')
    dialogVisible.value = false
    fetchPage()
  } finally {
    saving.value = false
  }
}

async function onDelete(id: number) {
  const res = await api.deleteStudents([id])
  if (res.code !== 1) return ElMessage.error(res.msg || '删除失败')
  ElMessage.success('删除成功')
  fetchPage()
}

async function onBatchDelete() {
  await ElMessageBox.confirm(`确定删除选中的 ${selectedIds.value.length} 条学员吗？`, '提示', { type: 'warning' })
  const res = await api.deleteStudents(selectedIds.value)
  if (res.code !== 1) return ElMessage.error(res.msg || '删除失败')
  ElMessage.success('删除成功')
  selectedIds.value = []
  fetchPage()
}

async function openViolation(id: number) {
  const { value } = await ElMessageBox.prompt('请输入扣分（score）', '违纪处理', {
    inputType: 'number',
    inputValue: '1',
    confirmButtonText: '提交',
    cancelButtonText: '取消',
  })
  const score = Number(value)
  if (!Number.isFinite(score)) return
  const res = await api.violation(id, score)
  if (res.code !== 1) return ElMessage.error(res.msg || '操作失败')
  ElMessage.success('处理成功')
  fetchPage()
}

onMounted(() => {
  fetchClazzs()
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
.actions {
  display: flex;
  gap: 8px;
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

