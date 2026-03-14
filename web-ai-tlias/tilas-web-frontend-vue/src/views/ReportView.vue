<template>
  <el-row :gutter="12">
    <el-col :span="12">
      <el-card shadow="never">
        <div class="title">员工性别统计</div>
        <el-table :data="empGender" size="small" border>
          <el-table-column prop="name" label="分类" />
          <el-table-column prop="value" label="人数" width="120" />
        </el-table>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card shadow="never">
        <div class="title">员工职位人数统计</div>
        <el-table :data="empJobRows" size="small" border>
          <el-table-column prop="name" label="职位" />
          <el-table-column prop="value" label="人数" width="120" />
        </el-table>
      </el-card>
    </el-col>
  </el-row>

  <el-row :gutter="12" style="margin-top: 12px">
    <el-col :span="12">
      <el-card shadow="never">
        <div class="title">学员学历统计</div>
        <el-table :data="stuDegree" size="small" border>
          <el-table-column prop="name" label="学历" />
          <el-table-column prop="value" label="人数" width="120" />
        </el-table>
      </el-card>
    </el-col>
    <el-col :span="12">
      <el-card shadow="never">
        <div class="title">班级人数统计</div>
        <el-table :data="stuCountRows" size="small" border>
          <el-table-column prop="name" label="班级" />
          <el-table-column prop="value" label="人数" width="120" />
        </el-table>
      </el-card>
    </el-col>
  </el-row>
</template>

<script setup lang="ts">
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { api, type NameValue } from '../api'

const empGender = ref<NameValue[]>([])
const empJobRows = ref<NameValue[]>([])
const stuDegree = ref<NameValue[]>([])
const stuCountRows = ref<NameValue[]>([])

async function load() {
  const [a, b, c, d] = await Promise.all([
    api.empGenderData(),
    api.empJobData(),
    api.studentDegreeData(),
    api.studentCountData(),
  ])
  if (a.code === 1) empGender.value = a.data
  else ElMessage.error(a.msg || '加载失败')

  if (b.code === 1) {
    empJobRows.value = b.data.jobList.map((name, idx) => ({ name, value: b.data.dataList[idx] || 0 }))
  }

  if (c.code === 1) stuDegree.value = c.data
  if (d.code === 1) {
    stuCountRows.value = d.data.clazzList.map((name, idx) => ({ name, value: d.data.dataList[idx] || 0 }))
  }
}

onMounted(load)
</script>

<style scoped>
.title {
  font-weight: 700;
  margin-bottom: 10px;
}
</style>

