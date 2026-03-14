<template>
  <el-card shadow="never">
    <div class="toolbar">
      <div class="title">部门管理</div>
      <el-button type="primary" @click="openAdd">新增部门</el-button>
    </div>

    <el-table :data="rows" v-loading="loading" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="name" label="部门名称" />
      <el-table-column prop="createTime" label="创建时间" width="180" />
      <el-table-column prop="updateTime" label="更新时间" width="180" />
      <el-table-column label="操作" width="160">
        <template #default="{ row }">
          <el-button size="small" @click="openEdit(row)">编辑</el-button>
          <el-popconfirm title="确定删除该部门吗？" @confirm="onDelete(row.id)">
            <template #reference>
              <el-button size="small" type="danger">删除</el-button>
            </template>
          </el-popconfirm>
        </template>
      </el-table-column>
    </el-table>
  </el-card>

  <el-dialog v-model="dialogVisible" :title="dialogTitle" width="420px">
    <el-form :model="form" :rules="rules" ref="formRef" label-position="top">
      <el-form-item label="部门名称" prop="name">
        <el-input v-model="form.name" placeholder="请输入部门名称" />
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
import type { FormInstance, FormRules } from 'element-plus'
import { ElMessage } from 'element-plus'
import { api, type Dept } from '../api'

const loading = ref(false)
const saving = ref(false)
const rows = ref<Dept[]>([])

const dialogVisible = ref(false)
const dialogTitle = ref('新增部门')
const formRef = ref<FormInstance>()
const form = reactive<{ id?: number; name: string }>({ name: '' })
const rules: FormRules = { name: [{ required: true, message: '请输入部门名称', trigger: 'blur' }] }

async function fetchList() {
  loading.value = true
  try {
    const res = await api.listDepts()
    if (res.code !== 1) return ElMessage.error(res.msg || '加载失败')
    rows.value = res.data
  } finally {
    loading.value = false
  }
}

function openAdd() {
  dialogTitle.value = '新增部门'
  form.id = undefined
  form.name = ''
  dialogVisible.value = true
}

function openEdit(row: Dept) {
  dialogTitle.value = '编辑部门'
  form.id = row.id
  form.name = row.name
  dialogVisible.value = true
}

async function onSave() {
  await formRef.value?.validate()
  saving.value = true
  try {
    const res =
      form.id == null ? await api.addDept({ name: form.name }) : await api.updateDept({ id: form.id, name: form.name })
    if (res.code !== 1) return ElMessage.error(res.msg || '保存失败')
    ElMessage.success('保存成功')
    dialogVisible.value = false
    fetchList()
  } finally {
    saving.value = false
  }
}

async function onDelete(id: number) {
  const res = await api.deleteDept(id)
  if (res.code !== 1) return ElMessage.error(res.msg || '删除失败')
  ElMessage.success('删除成功')
  fetchList()
}

onMounted(fetchList)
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
</style>

