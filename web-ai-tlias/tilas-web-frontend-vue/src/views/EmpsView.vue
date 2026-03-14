<template>
  <el-card shadow="never">
    <div class="toolbar">
      <div class="title">员工管理</div>
      <div class="actions">
        <el-button type="primary" @click="openAdd">新增员工</el-button>
        <el-button type="danger" :disabled="selectedIds.length === 0" @click="onBatchDelete">批量删除</el-button>
      </div>
    </div>

    <el-form inline class="filters" @submit.prevent>
      <el-form-item label="姓名">
        <el-input v-model="query.name" placeholder="模糊查询" clearable @change="doQuery" />
      </el-form-item>
      <el-form-item label="性别">
        <el-select v-model="query.gender" placeholder="全部" clearable style="width: 120px" @change="doQuery">
          <el-option :value="1" label="男" />
          <el-option :value="2" label="女" />
        </el-select>
      </el-form-item>
      <el-form-item label="入职日期">
        <el-date-picker
          v-model="dateRange"
          type="daterange"
          start-placeholder="开始"
          end-placeholder="结束"
          value-format="YYYY-MM-DD"
          @change="onDateChange"
        />
      </el-form-item>
      <el-form-item>
        <el-button @click="reset">重置</el-button>
      </el-form-item>
    </el-form>

    <el-table
      :data="rows"
      v-loading="loading"
      border
      @selection-change="onSelection"
      row-key="id"
    >
      <el-table-column type="selection" width="46" />
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="username" label="用户名" width="140" />
      <el-table-column prop="name" label="姓名" width="120" />
      <el-table-column prop="gender" label="性别" width="80">
        <template #default="{ row }">{{ row.gender === 1 ? '男' : row.gender === 2 ? '女' : '-' }}</template>
      </el-table-column>
      <el-table-column prop="deptName" label="部门" width="120" />
      <el-table-column prop="job" label="职位" width="100" />
      <el-table-column prop="salary" label="薪资" width="100" />
      <el-table-column prop="entryDate" label="入职日期" width="120" />
      <el-table-column label="操作" width="180" fixed="right">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row.id)">编辑</el-button>
          <el-popconfirm title="确定删除该员工吗？" @confirm="onDelete(row.id)">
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
          <el-form-item label="用户名" prop="username" :rules="[{ required: true, message: '必填', trigger: 'blur' }]">
            <el-input v-model="form.username" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="姓名" prop="name" :rules="[{ required: true, message: '必填', trigger: 'blur' }]">
            <el-input v-model="form.name" />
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
          <el-form-item label="部门">
            <el-select v-model="form.deptId" clearable style="width: 100%">
              <el-option v-for="d in depts" :key="d.id" :value="d.id" :label="d.name" />
            </el-select>
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="职位">
            <el-input-number v-model="form.job" :min="1" :max="6" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="薪资">
            <el-input-number v-model="form.salary" :min="0" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="入职日期">
            <el-date-picker v-model="form.entryDate" type="date" value-format="YYYY-MM-DD" style="width: 100%" />
          </el-form-item>
        </el-col>
        <el-col :span="12">
          <el-form-item label="手机号">
            <el-input v-model="form.phone" />
          </el-form-item>
        </el-col>
        <el-col :span="24">
          <el-form-item label="头像">
            <el-upload :show-file-list="false" :http-request="onUploadRequest" accept="image/*">
              <el-button>上传图片</el-button>
            </el-upload>
            <span v-if="form.image" class="upload-url">{{ form.image }}</span>
          </el-form-item>
        </el-col>
      </el-row>

      <el-divider>工作经历</el-divider>
      <el-table :data="form.exprList" border>
        <el-table-column label="公司">
          <template #default="{ row }"><el-input v-model="row.company" /></template>
        </el-table-column>
        <el-table-column label="岗位" width="140">
          <template #default="{ row }"><el-input v-model="row.job" /></template>
        </el-table-column>
        <el-table-column label="开始" width="140">
          <template #default="{ row }">
            <el-date-picker v-model="row.begin" type="date" value-format="YYYY-MM-DD" style="width: 100%" />
          </template>
        </el-table-column>
        <el-table-column label="结束" width="140">
          <template #default="{ row }">
            <el-date-picker v-model="row.end" type="date" value-format="YYYY-MM-DD" style="width: 100%" />
          </template>
        </el-table-column>
        <el-table-column label="操作" width="90">
          <template #default="{ $index }">
            <el-button type="danger" link @click="removeExpr($index)">移除</el-button>
          </template>
        </el-table-column>
      </el-table>
      <div style="margin-top: 10px">
        <el-button @click="addExpr">新增经历</el-button>
      </div>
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
import { api, type Dept, type EmpRow, type EmpExpr } from '../api'

const loading = ref(false)
const saving = ref(false)
const rows = ref<EmpRow[]>([])
const total = ref(0)
const selectedIds = ref<number[]>([])

const query = reactive<any>({
  name: '',
  gender: undefined,
  begin: undefined,
  end: undefined,
  page: 1,
  pageSize: 10,
})
const dateRange = ref<[string, string] | null>(null)

const depts = ref<Dept[]>([])

const dialogVisible = ref(false)
const dialogTitle = ref('新增员工')
const formRef = ref<FormInstance>()
const form = reactive<any>({
  id: undefined,
  username: '',
  password: '',
  name: '',
  gender: undefined,
  image: '',
  deptId: undefined,
  entryDate: '',
  job: undefined,
  phone: '',
  salary: undefined,
  exprList: [] as EmpExpr[],
})

async function fetchDeps() {
  const res = await api.listDepts()
  if (res.code === 1) depts.value = res.data
}

async function fetchPage() {
  loading.value = true
  try {
    const res = await api.pageEmps(query)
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
  query.gender = undefined
  query.begin = undefined
  query.end = undefined
  dateRange.value = null
  doQuery()
}

function onSelection(list: EmpRow[]) {
  selectedIds.value = list.map((i) => i.id)
}

function openAdd() {
  dialogTitle.value = '新增员工'
  Object.assign(form, {
    id: undefined,
    username: '',
    password: '',
    name: '',
    gender: undefined,
    image: '',
    deptId: undefined,
    entryDate: '',
    job: undefined,
    phone: '',
    salary: undefined,
    exprList: [],
  })
  dialogVisible.value = true
}

async function openEdit(id: number) {
  dialogTitle.value = '编辑员工'
  const res = await api.getEmp(id)
  if (res.code !== 1) return ElMessage.error(res.msg || '加载失败')
  Object.assign(form, res.data)
  dialogVisible.value = true
}

function addExpr() {
  form.exprList.push({ company: '', job: '', begin: '', end: '' })
}

function removeExpr(idx: number) {
  form.exprList.splice(idx, 1)
}

async function onSave() {
  await formRef.value?.validate()
  saving.value = true
  try {
    const payload = { ...form }
    const res = form.id ? await api.updateEmp(payload) : await api.addEmp(payload)
    if (res.code !== 1) return ElMessage.error(res.msg || '保存失败')
    ElMessage.success('保存成功')
    dialogVisible.value = false
    fetchPage()
  } finally {
    saving.value = false
  }
}

async function onDelete(id: number) {
  const res = await api.deleteEmps([id])
  if (res.code !== 1) return ElMessage.error(res.msg || '删除失败')
  ElMessage.success('删除成功')
  fetchPage()
}

async function onBatchDelete() {
  await ElMessageBox.confirm(`确定删除选中的 ${selectedIds.value.length} 条员工吗？`, '提示', { type: 'warning' })
  const res = await api.deleteEmps(selectedIds.value)
  if (res.code !== 1) return ElMessage.error(res.msg || '删除失败')
  ElMessage.success('删除成功')
  selectedIds.value = []
  fetchPage()
}

async function onUploadRequest(option: any) {
  const res = await api.upload(option.file as File)
  if (res.code !== 1) return ElMessage.error(res.msg || '上传失败')
  form.image = res.data
  ElMessage.success('上传成功')
}

onMounted(() => {
  fetchDeps()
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
.upload-url {
  margin-left: 10px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}
</style>

