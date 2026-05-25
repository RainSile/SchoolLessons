import DeptQueryForm from './DeptQueryForm.js';
import DeptTable from './DeptTable.js';
import DeptForm from './DeptForm.js';

const { ref, reactive, onMounted } = Vue;

export default {
    template: `
        <div class="dept-manager">
            <dept-query-form @search="handleSearch" @add="handleAdd" />
            <dept-table ref="tableRef" :query-dto="queryDto" @edit="handleEdit" />
            <dept-form v-model="formVisible" :edit-data="editData" @save-success="handleSaveSuccess" />
        </div>
    `,
    components: {
        DeptQueryForm,
        DeptTable,
        DeptForm
    },
    setup() {
        const queryDto = reactive({});
        const formVisible = ref(false);
        const editData = ref(null);
        const tableRef = ref(null);

        const handleSearch = (searchData) => {
            Object.assign(queryDto, searchData);
        };

        const handleAdd = () => {
            editData.value = null;
            formVisible.value = true;
        };

        const handleEdit = (row) => {
            editData.value = Object.assign({}, row);
            formVisible.value = true;
        };

        const handleSaveSuccess = () => {
            if (tableRef.value) {
                tableRef.value.fetchData();
            }
        };

        onMounted(() => {
            if (tableRef.value) {
                tableRef.value.fetchData();
            }
        });

        return {
            queryDto,
            formVisible,
            editData,
            tableRef,
            handleSearch,
            handleAdd,
            handleEdit,
            handleSaveSuccess
        };
    }
}