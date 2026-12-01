<template>
    <div class="showlist-page">
        <div class="nf-page-hero showlist-hero">
            <span class="hero-badge">用户管理</span>
            <h2 class="hero-title">用户列表</h2>
            <p class="hero-desc">查看与管理平台注册用户，支持筛选、状态切换、详情查看与删除</p>
        </div>

        <div v-show="dataContainer.showSearch" class="nf-filter-card showlist-filter">
            <div class="filter-head">筛选条件</div>
            <el-form
                :model="dataContainer.form"
                ref="QueryFormRef"
                :inline="true"
                class="showlist-filter-form"
            >
                <div class="showlist-filter-item">
                    <span class="showlist-filter-label">用户名称：</span>
                    <el-input
                        v-model="dataContainer.form.username"
                        placeholder="请输入"
                        clearable
                        class="showlist-filter-input"
                        @clear="handleQuery"
                        @keyup.enter="handleQuery"
                    />
                </div>
                <div class="showlist-filter-item">
                    <span class="showlist-filter-label">手机号码：</span>
                    <el-input
                        v-model="dataContainer.form.phone"
                        placeholder="请输入"
                        clearable
                        class="showlist-filter-input"
                        @clear="handleQuery"
                        @keyup.enter="handleQuery"
                    />
                </div>
                <div class="showlist-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleQuery">查询</el-button>
                    <el-button size="small" @click="resetQuery">重置</el-button>
                </div>
            </el-form>
        </div>

        <div class="nf-table-card showlist-table-card">
            <div class="showlist-table-wrap">
                <el-table
                    v-loading="dataContainer.loading"
                    :data="dataContainer.list"
                    border
                    @cell-dblclick="handleCopyVale"
                    @sort-change="handleSortChange"
                    height="100%"
                    style="width: 100%"
                >
                    <el-table-column prop="userId" align="center" label="编号" width="60" fixed="left" />
                    <el-table-column label="用户名称" align="center" min-width="170" prop="userName" fixed="left" />
                    <el-table-column prop="sex" label="性别">
                        <template #default="scope">
                            <span v-if="scope.row.sex == 1">男</span>
                            <span v-else-if="scope.row.sex == 2">女</span>
                            <span v-else>未设置</span>
                        </template>
                    </el-table-column>
                    <el-table-column label="图像">
                        <template #default="scope">
                            <img
                                v-if="scope.row.avatar == null"
                                src="../../../assets/logo.png"
                                alt=""
                                width="40"
                                height="40"
                            />
                            <img v-else :src="scope.row.avatar" alt="" width="40" height="40" />
                        </template>
                    </el-table-column>
                    <el-table-column prop="phone" label="手机号"></el-table-column>
                    <el-table-column prop="balance" label="当前余额" width="80"></el-table-column>
                    <el-table-column prop="platform" label="渠道来源"></el-table-column>
                    <el-table-column prop="invitationCode" label="邀请码"></el-table-column>
                    <el-table-column label="邀请人邀请码"></el-table-column>
                    <el-table-column prop="zhiFuBao" label="支付宝账号"></el-table-column>
                    <el-table-column prop="wxImg" label="收款二维码" width="150">
                        <template #default="scope">
                            <div v-if="scope.row.wxImg == null || scope.row.wxImg == ''">暂无收款二维码</div>
                            <div v-else style="display: flex; flex-wrap: wrap">
                                <div style="margin: 2px">
                                    <el-popover placement="top-start" title="" trigger="hover">
                                        <img
                                            style="width: 50px; height: 50px"
                                            :src="scope.row.wxImg"
                                            alt=""
                                            slot="reference"
                                        />
                                        <img style="width: 300px; height: 300px" :src="scope.row.wxImg" alt="" />
                                    </el-popover>
                                </div>
                            </div>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
                    <el-table-column prop="status" label="状态" fixed="right">
                        <template #default="scope">
                            <el-switch
                                v-model="scope.row.status"
                                class="ml-2"
                                style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                                @change="changeBtn(scope.row)"
                                :active-value="1"
                                :inactive-value="2"
                            />
                        </template>
                    </el-table-column>
                    <el-table-column label="操作" width="200" fixed="right" class-name="small-padding fixed-width">
                        <template #default="scope">
                            <el-button link type="default" @click="handleDetails(scope.row)">用户详情</el-button>
                            <el-button link type="danger" @click="handleDelete(scope.row)">删除</el-button>
                        </template>
                    </el-table-column>
                </el-table>
            </div>
            <div class="showlist-pagination">
                <el-pagination
                    v-show="true"
                    :total="dataContainer.config.total"
                    :background="true"
                    :current-page="dataContainer.form.page"
                    :page-size="dataContainer.form.limit"
                    layout="total, sizes, prev, pager, next, jumper"
                    :page-sizes="[10, 20, 30, 50]"
                    @size-change="handleSizeChange"
                    @current-change="handleCurrentChange"
                />
            </div>
        </div>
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
import { hasPermi } from '@/action/powerTools';
import http from '@/http/request.js';
// import { saveAs } from 'file-saver';

export default defineComponent({
    components: {
        DictTags,
    },
    setup() {
        const router = useRouter();
        const dataContainer = reactive({
            loading: false,
            showSearch: true,
            checked__: false, //是否全选
            form: {
                page: 1,
                limit: 10,
                // isVip:'',
                username: '',
                phone: '',
                // platformT:'',
                userType: '',
                // inviterCode:'',
                status: '',
            },
            params: {
                //基础参数
                pageNum: 1,
                pageSize: 10,
            },
            config: {
                total: 0,
            },
            list: [], //当前展示的数据列表
            currentRows: [], //当前多选的数据列表
            optionList: [
                { value: true, label: '不可选择', elTagType: 'danger' },
                { value: false, label: '可选择', elTagType: 'primary' },
            ],
        });
        /** 获取数据列表 */
        const getDataList = debounceFn(function () {
            if (dataContainer.loading) return;
            dataContainer.loading = true;
            setTimeout(() => {
                http
                    .post(
                        'admin/base/user/list',
                        {
                            page: dataContainer.form.page,
                            limit: dataContainer.form.limit,
                            username: dataContainer.form.username,
                            phone: dataContainer.form.phone,
                            status: '',
                        },
                        {
                            // headers: {
                            //     'Content-Type': 'application/json'
                            // }
                        },
                    )
                    .then((res) => {
                        console.log(res);
                        dataContainer.loading = false;
                        if (res.code == 0) {
                            dataContainer.list = res.data.records;
                            dataContainer.config.total = res.data.total;
                        } else {
                        }
                    });
            }, 800);
        }, 70);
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
            dataContainer.form = {};
            handleQuery();
        }
        /** 导出数据 */
        function handleExport() {
            let str = '保存字符串的例子！！';
            let strData = new Blob([str], { type: 'text/plain;charset=utf-8' });
            // saveAs(strData, '测试文件下载.txt');
            messageSuccess('导出成功！');
        }
        /** 新增按钮操作 */
        function handleAdd() {
            router.push({
                name: 'show-list-add',
            });
        }
        /** 详情按钮操作 */
        function handleDetails(row, querys) {
            console.log(row, 'router---', router.replace, '----------querys', querys);
            router.push({
                name: 'userDetail',
                query: {
                    userId: row.userId,
                },
                params: {
                    userId: row.userId,
                    sign: row.userId || new Date().getTime(),
                    querys,
                },
            });
        }
        /** 编辑按钮操作 */
        function handleEdit(row, querys) {
            router.push({
                name: 'show-list-update',
                params: {
                    sign: row.id || new Date().getTime(),
                },
                querys,
            });
        }
        /** 删除 */
        function handleDelete(rows) {
            confirm('确认删除所选用户？', '提示！')
                .then(() => {
                    http
                        .get(
                            'admin/base/user/delete',
                            {
                                params: {
                                    userId: rows.userId,
                                },
                            },
                            {
                                // headers: {
                                //     'Content-Type': 'application/json'
                                // }
                            },
                        )
                        .then((res) => {
                            if (res.code == 0) {
                                messageSuccess('删除成功');
                                getDataList();
                            } else {
                            }
                        });

                    // messageSuccess('删除成功');
                })
                .catch(() => {});
        }
        /** 批次确认多选操作 */
        function changeAllCheck(value) {
            if (!value) {
                dataContainer.list.forEach((item) => {
                    item.checked__ = false;
                });
            } else {
                dataContainer.list.forEach((item) => {
                    if (isDisabled(item)) {
                        item.checked__ = false;
                        return;
                    }
                    item.checked__ = true;
                });
            }
        }
        /** 计算批量操作按钮的显示隐藏 */
        function isDisabled(row) {
            /** 如果该条数据是不可选择的话可以设置 */
            return row.disabled;
        }
        // 多选框选中数据
        function handleSelectionChange(selection) {
            dataContainer.currentRows = selection || [];
        }
        function changeBtn(val) {
            var datas = {
                userId: val.userId,
                status: val.status,
            };
            http
                .post('admin/base/user/update', datas, {
                    // headers: {
                    //     'Content-Type': 'application/json'
                    // }
                })
                .then((res) => {
                    console.log(res);
                    if (res.code == 0) {
                        messageSuccess('操作成功');
                        getDataList();
                    } else {
                        messageError(res.msg);
                        getDataList();
                    }
                });
        }
        function handleSizeChange(val) {
            dataContainer.form.limit = val;
            getDataList();
        }
        function handleCurrentChange(val) {
            dataContainer.form.page = val;
            getDataList();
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
            hasPermi,
            changeAllCheck,
            isDisabled,
            handleSelectionChange,
            changeBtn,
            handleSizeChange,
            handleCurrentChange,
        };
    },
});
</script>

<style lang="scss" scoped>
.showlist-page {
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

.showlist-hero {
    flex-shrink: 0;
    margin-bottom: var(--nf-space-sm, 12px);
}

.showlist-filter {
    flex-shrink: 0;
    margin-bottom: var(--nf-space-sm, 12px);
}

.showlist-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
    margin: 0;
}

.showlist-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.showlist-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.showlist-filter-input {
    width: 200px;
}

.showlist-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.showlist-table-card {
    flex: 1;
    display: flex;
    flex-direction: column;
    min-height: 0;
    margin-bottom: 0;
}

.showlist-table-wrap {
    flex: 1;
    min-height: 0;
    overflow: auto;
}

.showlist-table-wrap :deep(.el-table) {
    --el-table-header-bg-color: var(--nf-sidebar-bg-alt, #f7f8fa);
}

.showlist-table-wrap :deep(.el-table th.el-table__cell) {
    background: var(--nf-sidebar-bg-alt, #f7f8fa) !important;
    color: var(--nf-text-regular, #303133);
    font-weight: 600;
}

.showlist-pagination {
    display: flex;
    justify-content: flex-end;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}
</style>
