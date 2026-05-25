const { ref, watch } = Vue;

export default {
    template: `
        <div>
            <el-table :data="tableData" style="width: 100%" v-loading="loading" border>
                <el-table-column prop="id" label="ID" width="80"></el-table-column>
                <el-table-column prop="name" label="部门名称"></el-table-column>
                <el-table-column prop="manager" label="部门经理"></el-table-column>
                <el-table-column label="操作" width="200" fixed="right">
                    <template #default="scope">
                        <el-button size="small" type="primary" @click="handleEdit(scope.row)">编辑</el-button>
                        <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
                    </template>
                </el-table-column>
            </el-table>
        </div>
    `,
    props: {
        queryDto: Object
    },
    emits: ['edit'],
    setup(props, { emit, expose }) {
        const tableData = ref([]);
        const loading = ref(false);

        const fetchData = () => {
            loading.value = true;
            axios.post('/api/dept/search', props.queryDto || {}).then(res => {
                if (res.data.code === 200) {
                    tableData.value = res.data.data;
                } else {
                    ElementPlus.ElMessage.error(res.data.msg || '查询失败');
                }
            }).finally(() => {
                loading.value = false;
            });
        };

        watch(() => props.queryDto, () => {
            fetchData();
        }, { deep: true });

        const handleEdit = (row) => {
            emit('edit', Object.assign({}, row));
        };

        const handleDelete = (row) => {
            ElementPlus.ElMessageBox.confirm('确认删除该部门吗?', '提示', {
                confirmButtonText: '确定',
                cancelButtonText: '取消',
                type: 'warning'
            }).then(() => {
                axios.delete('/api/dept/' + row.id).then(res => {
                    if (res.data.code === 200) {
                        ElementPlus.ElMessage.success('删除成功');
                        fetchData();
                    } else {
                        ElementPlus.ElMessage.error(res.data.msg || '删除失败');
                    }
                });
            }).catch(() => {});
        };
        
        expose({
            fetchData
        });

        return {
            tableData,
            loading,
            fetchData,
            handleEdit,
            handleDelete
        };
    }
}