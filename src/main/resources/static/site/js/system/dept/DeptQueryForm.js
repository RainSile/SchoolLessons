const { reactive } = Vue;

export default {
    template: `
        <el-form :inline="true" :model="form" class="query-form">
            <el-form-item label="部门名称">
                <el-input v-model="form.name" placeholder="请输入部门名称" clearable></el-input>
            </el-form-item>
            <el-form-item label="部门经理">
                <el-input v-model="form.manager" placeholder="请输入部门经理" clearable></el-input>
            </el-form-item>
            <el-form-item>
                <el-button type="primary" @click="onSubmit">查询</el-button>
                <el-button @click="onReset">重置</el-button>
                <el-button type="success" @click="onAdd">新增</el-button>
            </el-form-item>
        </el-form>
    `,
    emits: ['search', 'add'],
    setup(props, { emit }) {
        const form = reactive({
            name: '',
            manager: ''
        });

        const onSubmit = () => {
            emit('search', { ...form });
        };

        const onReset = () => {
            form.name = '';
            form.manager = '';
            onSubmit();
        };

        const onAdd = () => {
            emit('add');
        };

        return {
            form,
            onSubmit,
            onReset,
            onAdd
        };
    }
}