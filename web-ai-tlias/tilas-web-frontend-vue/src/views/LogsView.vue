<template>
  <el-card shadow="never">
    <div class="toolbar">
      <div class="title">操作日志</div>
    </div>

    <el-table :data="rows" v-loading="loading" border>
      <el-table-column prop="id" label="ID" width="80" />
      <el-table-column prop="operateEmpName" label="操作人" width="120" />
      <el-table-column prop="operateTime" label="时间" width="180" />
      <el-table-column prop="className" label="类名" min-width="220" />
      <el-table-column prop="methodName" label="方法" width="140" />
      <el-table-column prop="costTime" label="耗时(ms)" width="100" />
    </el-table>

    <div class="pager">
      <el-pagination
        background
        layout="total, prev, pager, next, sizes"
        :total="total"
        v-model:current-page="page"
        v-model:page-size="pageSize"
        @current-change="fetchPage"
        @size-change="fetchPage"
      />
    </div>
  </el-card>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { api, type OperateLog } from '../api'

const loading = ref(false)
const rows = ref<OperateLog[]>([])
const total = ref(0)
const page = ref(1)
const pageSize = ref(10)

async function fetchPage() {
  loading.value = true
  try {
    const res = await api.pageLogs({ page: page.value, pageSize: pageSize.value })
    if (res.code !== 1) return ElMessage.error(res.msg || '加载失败')
    rows.value = res.data.rows
    total.value = res.data.total
  } finally {
    loading.value = false
  }
}

onMounted(fetchPage)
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
.pager {
  margin-top: 12px;
  display: flex;
  justify-content: flex-end;
}
</style>

