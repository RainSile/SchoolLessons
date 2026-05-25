const { reactive, ref, watch } = Vue;

export default {
    template: `
        <el-dialog :title="isEdit ? '编辑部门' : '新增部门'" v-model="visible" width="50%" @close="handleClose">
            <el-form :model="form" :rules="rules" ref="formRef" label-width="120px">
                <el-form-item label="部门名称" prop="name">
                    <el-input v-model="form.name" placeholder="请输入部门名称"></el-input>
                </el-form-item>
                <el-form-item label="部门经理" prop="manager">
                    <el-input v-model="form.manager" placeholder="请输入部门经理"></el-input>
                </el-form-item>
            </el-form>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="visible = false">取 消</el-button>
                    <el-button type="primary" @click="submitForm">确 定</el-button>
                </span>
            </template>
        </el-dialog>
    `,
    props: {
        modelValue: Boolean,
        editData: Object
    },
    emits: ['update:modelValue', 'save-success'],
    setup(props, { emit }) {
        const visible = ref(props.modelValue);
        const isEdit = ref(false);
        const formRef = ref(null);
        const form = reactive({
            id: null,
            name: '',
            manager: ''
        });

        const rules = reactive({
            name: [{ required: true, message: '请输入部门名称', trigger: 'blur' }],
            manager: [{ required: true, message: '请输入部门经理', trigger: 'blur' }]
        });

        watch(() => props.modelValue, (val) => {
            visible.value = val;
            if (val) {
                if (props.editData) {
                    isEdit.value = true;
                    Object.assign(form, props.editData);
                } else {
                    isEdit.value = false;
                    Object.assign(form, { id: null, name: '', manager: '' });
                }
            }
        });

        watch(visible, (val) => {
            emit('update:modelValue', val);
        });

        const handleClose = () => {
            if (formRef.value) {
                formRef.value.resetFields();
            }
        };

        const submitForm = () => {
            if (!formRef.value) return;
            formRef.value.validate((valid) => {
                if (valid) {
                    const url = isEdit.value ? '/api/dept' : '/api/dept';
                    const method = isEdit.value ? 'put' : 'post';
                    axios[method](url, form).then(res => {
                        if (res.data.code === 200) {
                            ElementPlus.ElMessage.success(isEdit.value ? '更新成功' : '新增成功');
                            visible.value = false;
                            emit('save-success');
                        } else {
                            ElementPlus.ElMessage.error(res.data.msg || '操作失败');
                        }
                    });
                }
            });
        };

        return {
            visible,
            isEdit,
            form,
            rules,
            formRef,
            handleClose,
            submitForm
        };
    }
}