<template>
  <div class="notice-receiver">
    <el-radio-group v-model="receiveScope" @change="handleScopeChange">
      <el-radio-button
        v-for="dict in sys_receive_scope"
        :key="dict.value"
        :value="dict.value"
      >{{ dict.label }}</el-radio-button>
    </el-radio-group>

    <!-- 按角色：多选下拉，全部平铺 -->
    <div v-if="receiveScope === 'ROLE'" class="receiver-panel">
      <el-select
        v-model="receiveIds"
        multiple
        filterable
        placeholder="请选择角色"
        style="width: 100%"
      >
        <el-option
          v-for="r in roleList"
          :key="r.roleId"
          :label="r.roleName"
          :value="r.roleId"
        />
      </el-select>
    </div>

    <!-- 按部门：树形多选，级联勾选 -->
    <div v-if="receiveScope === 'DEPT'" class="receiver-panel">
      <el-tree-select
        ref="deptSelectRef"
        v-model="receiveIds"
        :data="deptOptions"
        node-key="id"
        multiple
        filterable
        show-checkbox
        default-expand-all
        placeholder="请选择部门"
        popper-class="notice-receiver-dept-popper"
        style="width: 100%"
        @check="handleDeptCheck"
        @remove-tag="removeDeptTag"
      />
    </div>

    <!-- 按用户：多选下拉，按部门分组，全部平铺 -->
    <div v-if="receiveScope === 'USER'" class="receiver-panel">
      <el-select
        v-model="receiveIds"
        multiple
        filterable
        placeholder="请选择用户"
        style="width: 100%"
      >
        <el-option-group
          v-for="group in userGroups"
          :key="group.label"
          :label="group.label"
        >
          <el-option
            v-for="u in group.users"
            :key="u.userId"
            :label="u.nickName"
            :value="u.userId"
          />
        </el-option-group>
      </el-select>
    </div>
  </div>
</template>

<script setup name="NoticeReceiver">
import { listRole } from "@/api/system/role"
import { deptTreeSelect, listUser } from "@/api/system/user"

const receiveScope = defineModel('receiveScope', { type: String, default: 'ALL' })
const receiveIds = defineModel('receiveIds', { type: Array, default: () => [] })

const { sys_receive_scope } = useDict("sys_receive_scope")

const roleList = ref([])
const deptOptions = ref([])
const deptSelectRef = ref(null)
const allUsers = ref([])

// 扁平化部门树：id -> 部门名
function collectDeptNameMap(nodes, map) {
  ;(nodes || []).forEach(n => {
    map[n.id] = n.label
    if (n.children && n.children.length) {
      collectDeptNameMap(n.children, map)
    }
  })
  return map
}

// 收集部门树所有节点 id（按树顺序）
function collectDeptIds(nodes) {
  const ids = []
  ;(nodes || []).forEach(n => {
    ids.push(n.id)
    if (n.children && n.children.length) {
      ids.push(...collectDeptIds(n.children))
    }
  })
  return ids
}

// 用户按部门分组（按部门树顺序展示）
const userGroups = computed(() => {
  const nameMap = collectDeptNameMap(deptOptions.value, {})
  const idOrder = collectDeptIds(deptOptions.value)
  const byDept = {}
  const noDept = []

  allUsers.value.forEach(u => {
    if (u.deptId != null && nameMap[u.deptId] != null) {
      if (!byDept[u.deptId]) byDept[u.deptId] = []
      byDept[u.deptId].push(u)
    } else {
      noDept.push(u)
    }
  })

  const groups = idOrder
    .filter(id => byDept[id] && byDept[id].length)
    .map(id => ({ label: nameMap[id], users: byDept[id] }))

  if (noDept.length) {
    groups.push({ label: '未分配部门', users: noDept })
  }
  return groups
})

// 树形选择器默认只提交叶子节点；接收范围需要包含完全勾选的父部门。
function handleDeptCheck(_node, { checkedKeys }) {
  if (receiveScope.value === 'DEPT') {
    receiveIds.value = checkedKeys
  }
}

// 删除标签时同步级联取消勾选，保留其他分支的选中状态。
function removeDeptTag(id) {
  const tree = deptSelectRef.value?.treeRef
  if (!tree?.getNode(id)) return
  tree.setChecked(id, false, true)
  receiveIds.value = tree.getCheckedKeys()
}

// 切换接收范围时清空已选
function handleScopeChange() {
  receiveIds.value = []
}

onMounted(() => {
  listRole({ pageNum: 1, pageSize: 1000 }).then(res => {
    roleList.value = (res.rows || []).filter(r => r.status === '0')
  })
  deptTreeSelect().then(res => {
    deptOptions.value = res.data || res || []
  })
  listUser({ pageNum: 1, pageSize: 1000 }).then(res => {
    allUsers.value = res.rows || []
  })
})
</script>

<style lang="scss" scoped>
.notice-receiver {
  width: 100%;

  .receiver-panel {
    margin-top: 10px;
  }
}

:global(.notice-receiver-dept-popper .el-tree) {
  // 对齐角色、用户下拉选项的行高。
  --el-tree-node-content-height: 34px;
}
</style>
