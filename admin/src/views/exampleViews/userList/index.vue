<template>
    <div class="user-page">
        <div class="nf-page-hero user-hero">
            <span class="hero-badge">系统管理</span>
            <h2 class="hero-title">管理员管理</h2>
            <p class="hero-desc">维护后台管理员账号，支持账号增删改查与状态管理</p>
        </div>

        <div v-show="dataContainer.showSearch" class="nf-filter-card user-filter">
            <div class="filter-head">筛选与操作</div>
            <el-form
                :model="dataContainer.form"
                ref="QueryFormRef"
                :inline="true"
                class="user-filter-form"
            >
                <div class="user-filter-item">
                    <span class="user-filter-label">用户名称：</span>
                    <el-input
                        v-model="dataContainer.userName"
                        placeholder="请输入"
                        clearable
                        class="user-filter-input"
                        @clear="handleQuery"
                        @keyup.enter="handleQuery"
                    />
                </div>
                <div class="user-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleQuery">查询</el-button>
                    <el-button size="small" @click="resetQuery">重置</el-button>
                    <el-button size="small" type="primary" @click="handleAdd">新增</el-button>
                    <el-button
                        size="small"
                        type="danger"
                        plain
                        v-if="dataContainer.currDataList.length > 0"
                        @click="handleDelete()"
                    >
                        批量删除
                    </el-button>
                </div>
            </el-form>
        </div>

        <div class="nf-table-card user-table-card">
            <div class="user-table-wrap">
                <el-table
                    v-loading="dataContainer.loading"
                    :data="dataContainer.list.list"
                    border
                    @cell-dblclick="handleCopyVale"
                    @sort-change="handleSortChange"
                    height="100%"
                    style="width: 100%"
                >
                    <el-table-column prop="userId" align="center" label="ID" width="60" />
                    <el-table-column label="用户名" show-overflow-tooltip align="center" prop="username" />
                    <el-table-column label="邮箱" show-overflow-tooltip align="center" prop="email" />
                    <el-table-column label="手机号" show-overflow-tooltip align="center" prop="mobile" />
                    <el-table-column label="用户状态" show-overflow-tooltip align="center" prop="status">
                        <template #default="scope">
                            <el-tag v-if="scope.row.status == 1"> 启用 </el-tag>
                            <el-tag v-else type="info"> 禁用 </el-tag>
                        </template>
                    </el-table-column>
                    <el-table-column label="创建时间" show-overflow-tooltip align="center" prop="createTime" />
                    <el-table-column label="操作" width="200" fixed="right" class-name="small-padding fixed-width">
                        <template #default="scope">
                            <el-button
                                size="small"
                                type="primary"
                                @click="handleEdit(scope.row, { isShow: false, afterTitle: ' - 编辑' })"
                            >
                                编辑
                            </el-button>
                            <el-button size="small" type="danger" @click="handleDelete(scope.row.userId)">
                                删除
                            </el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
            <div class="user-pagination">
                <el-pagination
                    v-show="true"
                    :total="dataContainer.list.totalCount"
                    :background="true"
                    :current-page="dataContainer.params.pageNum"
                    :page-size="dataContainer.params.pageSize"
                    layout="total, sizes, prev, pager, next, jumper"
                    :page-sizes="[10, 20, 30, 50]"
                    :pager-count="7"
                    @size-change="sizeChangeHandle"
                    @current-change="currentChangeHandle"
                />
            </div>
        </div>

        <EditDataDialog @closeEditDialog="closeEditDialog" ref="EditDataDialogRef" :callback="getDataList"></EditDataDialog>
    </div>
</template>

<script>
/**
 * 页面例子
 */
import {
    defineComponent,
    onBeforeUnmount,
    ref,
    reactive,
    getCurrentInstance,
    onActivated,
} from 'vue';
import { useRouter } from 'vue-router';
import { copyValue } from '@/common/otherTools';
import DictTags from '@/components/dictTags.vue';
import { debounceFn } from '@/common/debounceAndThrottle';
import { responseData } from './common/data.js';
import { messageSuccess, confirm } from '@/action/messagePrompt.js';
import EditDataDialog from './components/editDataDialog.vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import { hasPermi } from '@/action/powerTools';
import http from '@/http/request.js';
export default defineComponent({
    components: {
        DictTags,
        EditDataDialog,
        SvgIcon,
    },
    setup() {
        const EditDataDialogRef = ref(null); //组件实例
        const router = useRouter();
         const closeEditDialog = () =>{
            getDataList()
        };
        const dataContainer = reactive({
            loading: false,
            showSearch: true,
            form: {},
            params: {
                //基础参数
                pageNum: 1,
                pageSize: 10,
            },
            config: {
                total: 0,
            },
            list: [],
            currDataList: [],
            userName: '',
        });
        /** 获取数据列表 */
        const getDataList = debounceFn(function () {
            console.log('=========',)
            dataContainer.loading = true;
            http.get('sys/user/list', {
                params: {
                    page: dataContainer.params.pageNum,
                    limit: dataContainer.params.pageSize,
                    username: dataContainer.userName
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                if (res.code == 0) {

                    dataContainer.list = res.data.page
                }
            })
        }, 300);
        getDataList();
        /** 双击单元格，复制单元格内容 */
        function handleCopyVale(_, __, ___, event) {
            copyValue(event.target.innerText);
            messageSuccess('复制成功，内容为：' + event.target.innerText);
        }
        /** 排序触发事件 */
        function handleSortChange(column, prop, order) {
            dataContainer.form.orderByColumn = column.prop;
            dataContainer.form.isAsc = column.order;
            getDataList();
        }
        /** 搜索按钮操作 */
        function handleQuery() {
            dataContainer.params.pageNum = 1;
            getDataList();
        }
        /** 重置按钮操作 */
        function resetQuery() {
            dataContainer.userName = '';
            handleQuery();
        }
        /** 导出数据 */
        function handleExport() { }
        /** 新增按钮操作 */
        function handleAdd() {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {},
                    {
                        afterTitle: ' - 添加',
                    },
                )
                .then(() => { })
                .catch(() => { });
        }
        /** 详情按钮操作 */
        function handleDetails(row, querys) {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {
                        ...row,
                    },
                    {
                        ...querys,
                    },
                )
                .then(() => { })
                .catch(() => { });
        }
        /** 编辑按钮操作 */
        function handleEdit(row, querys) {
            if (!EditDataDialogRef.value) return;
            EditDataDialogRef.value
                .initData(
                    true,
                    {
                        ...row,
                    },
                    {
                        ...querys,
                    },
                )
                .then(() => { })
                .catch(() => { });
        }
        /** 删除 */
        function handleDelete(id) {
            var userIds = id ? [id] : this.dataListSelections.map(item => {
                return item.userId
            })
            confirm('确认删除该数据？').then(() => {
                http.post('sys/user/delete', userIds, {
                    headers: {
                        'Content-Type': 'application/json'
                    }
                }).then((res) => {
                    console.log(res)
                    if (res.code == 0) {
                        messageSuccess('删除成功');
                        getDataList();
                    } else {
                        messageError(res.msg);
                    }
                })



                // dataContainer.loading = true;
                // deleteSalesLeadApi(rows.map(item=>item.id).join(',')).then(() => {
                //     getDataList();
                // }).catch(()=>{
                //     return;
                // }).finally(()=>{
                //     dataContainer.loading = false;
                // });
                // messageSuccess('删除成功');
            }).catch(() => { });
        }
        /**  每页数*/
        function sizeChangeHandle(val) {
            dataContainer.params.pageSize = val
            dataContainer.params.pageNum = 1
            getDataList()
        }
        /** 当前页*/
        function currentChangeHandle(val) {
            dataContainer.params.pageNum = val
            getDataList()
        }

        return {
            dataContainer,
            getDataList,
            handleCopyVale,
            handleSortChange,
            handleQuery,
            resetQuery,
            handleExport,
            handleAdd,
            handleDetails,
            handleEdit,
            handleDelete,
            EditDataDialogRef,
            hasPermi,
            sizeChangeHandle,
            currentChangeHandle,
            closeEditDialog,
        };
    },
});
</script>

<style lang="scss" scoped>
.user-page {
    display: flex;
    flex-direction: column;
    width: 100%;
    min-height: 100%;
    height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.user-hero {
    flex-shrink: 0;
    margin-bottom: var(--nf-space-sm, 12px);
}

.user-filter {
    flex-shrink: 0;
    margin-bottom: var(--nf-space-sm, 12px);
}

.user-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
    margin: 0;
}

.user-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.user-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.user-filter-input {
    width: 200px;
}

.user-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.user-table-card {
    flex: 1;
    display: flex;
    flex-direction: column;
    min-height: 0;
    margin-bottom: 0;
}

.user-table-wrap {
    flex: 1;
    min-height: 0;
    overflow: auto;
}

.user-table-wrap :deep(.el-table) {
    --el-table-header-bg-color: var(--nf-sidebar-bg-alt, #f7f8fa);
}

.user-table-wrap :deep(.el-table th.el-table__cell) {
    background: var(--nf-sidebar-bg-alt, #f7f8fa) !important;
    color: var(--nf-text-regular, #303133);
    font-weight: 600;
}

.user-pagination {
    display: flex;
    justify-content: flex-end;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}
</style>
