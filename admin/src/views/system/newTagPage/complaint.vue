<template>
    <div class="complaint-page">
        <div class="nf-page-hero complaint-hero">
            <span class="hero-badge">投诉中心</span>
            <h2 class="hero-title">投诉管理</h2>
            <p class="hero-desc">查看与处理用户投诉、群组投诉，支持按用户与状态筛选，可审核或删除记录</p>
        </div>

        <div class="nf-filter-card complaint-filter">
            <div class="filter-head">筛选条件</div>
            <div class="complaint-filter-form">
                <div class="complaint-filter-item">
                    <span class="complaint-filter-label">投诉用户：</span>
                    <el-input
                        v-model="dataContainer.userNameT"
                        placeholder="请输入投诉用户"
                        @keydown.enter.native="handleSearch"
                        class="complaint-filter-input"
                    />
                </div>
                <div class="complaint-filter-item">
                    <span class="complaint-filter-label">被投诉用户：</span>
                    <el-input
                        v-model="dataContainer.contentT"
                        placeholder="请输入被投诉用户"
                        @keydown.enter.native="handleSearch"
                        class="complaint-filter-input"
                    />
                </div>
                <div class="complaint-filter-item">
                    <span class="complaint-filter-label">状态：</span>
                    <el-select
                        v-model="dataContainer.typeT"
                        class="complaint-filter-input"
                        placeholder="请选择状态"
                        @change="handleSearch"
                    >
                        <el-option
                            v-for="(item, index) in dataContainer.inviteVerifyData"
                            :key="index"
                            :label="item.label"
                            :value="item.value"
                        />
                    </el-select>
                </div>
                <div class="complaint-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="complaint-tabs" @tab-click="handleClick">
            <el-tab-pane label="用户投诉" name="first">
                <div class="nf-table-card complaint-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                        <el-table-column prop="userName" label="投诉用户" width="150" fixed="left">
                            <template #default="scope">
                                <span
                                    class="complaint-user-link"
                                    @click="updates(scope.row.userId)"
                                >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="targetName" label="被投诉用户" width="150" fixed="left">
                            <template #default="scope">
                                <span
                                    class="complaint-user-link"
                                    @click="updates(scope.row.targetId)"
                                >{{ scope.row.targetName ? scope.row.targetName : '未绑定' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="reason" label="标题"></el-table-column>
                        <el-table-column prop="imgUrl" label="截图">
                            <template #default="scope">
                                <div v-if="scope.row.imgUrl == null || scope.row.imgUrl == ''">
                                    暂无图片
                                </div>
                                <div v-else-if="scope.row.imgUrl.includes(',')" class="complaint-img-list">
                                    <div v-for="item in scope.row.imgUrl.split(',')" :key="item" class="complaint-img-item">
                                        <el-popover placement="top-start" title="" trigger="hover">
                                            <img class="complaint-media-thumb" :src="item" alt="" slot="reference">
                                            <img class="complaint-media-preview" :src="item" alt="">
                                        </el-popover>
                                    </div>
                                </div>
                                <div v-else>
                                    <el-popover placement="top-start" title="" trigger="hover">
                                        <img class="complaint-media-thumb" :src="scope.row.picture" alt="" slot="reference">
                                        <img class="complaint-media-preview" :src="scope.row.picture" alt="">
                                    </el-popover>
                                </div>
                            </template>
                        </el-table-column>
                        <el-table-column prop="instruction" label="投诉内容" width="200"></el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
                        <el-table-column prop="feedback" label="处理说明" width="100"></el-table-column>
                        <el-table-column prop="status" label="状态" width="100" fixed="right">
                            <template #default="scope">
                                <span v-if="scope.row.status==1">等待处理</span>
                                <span v-if="scope.row.status==2">封禁账号</span>
                                <span v-if="scope.row.status==3">已驳回</span>
                                <span v-if="scope.row.status==4">通过但不做处理</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                        <el-table-column label="操作" width="100" fixed="right">
                            <template #default="scope">
                                <el-button
                                    size="small"
                                    type="primary"
                                    v-if="scope.row.status==1"
                                    @click="addChangeU(scope.row)"
                                >审核</el-button>
                                <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="complaint-pagination">
                        <el-pagination
                            @size-change="handleSizeChange"
                            @current-change="handleCurrentChange"
                            :page-sizes="[10, 20, 30, 50, 100]"
                            :page-size="dataContainer.limit"
                            :current-page="dataContainer.page"
                            layout="total, sizes, prev, pager, next, jumper"
                            :total="dataContainer.tableData.total"
                        />
                    </div>
                </div>
            </el-tab-pane>
            <el-tab-pane label="群组投诉" name="second">
                <div class="nf-table-card complaint-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column fixed="left" prop="id" label="编号" width="100"></el-table-column>
                        <el-table-column prop="userName" label="用户昵称" width="150" fixed="left">
                            <template #default="scope">
                                <span
                                    class="complaint-user-link"
                                    @click="updates(scope.row.userId)"
                                >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="targetName" label="被投诉群组" width="150" fixed="left">
                            <template #default="scope">
                                <span
                                    class="complaint-user-link"
                                    @click="updates(scope.row.targetId)"
                                >{{ scope.row.targetName ? scope.row.targetName : '未绑定' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="reason" label="标题"></el-table-column>
                        <el-table-column prop="imgUrl" label="截图">
                            <template #default="scope">
                                <div v-if="scope.row.imgUrl == null || scope.row.imgUrl == ''">
                                    暂无图片
                                </div>
                                <div v-else-if="scope.row.imgUrl.includes(',')" class="complaint-img-list">
                                    <div v-for="item in scope.row.imgUrl.split(',')" :key="item" class="complaint-img-item">
                                        <el-popover placement="top-start" title="" trigger="hover">
                                            <img class="complaint-media-thumb" :src="item" alt="" slot="reference">
                                            <img class="complaint-media-preview" :src="item" alt="">
                                        </el-popover>
                                    </div>
                                </div>
                                <div v-else>
                                    <el-popover placement="top-start" title="" trigger="hover">
                                        <img class="complaint-media-thumb" :src="scope.row.picture" alt="" slot="reference">
                                        <img class="complaint-media-preview" :src="scope.row.picture" alt="">
                                    </el-popover>
                                </div>
                            </template>
                        </el-table-column>
                        <el-table-column prop="instruction" label="投诉内容" width="200"></el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="160"></el-table-column>
                        <el-table-column prop="feedback" label="处理说明" width="100"></el-table-column>
                        <el-table-column prop="status" label="状态" width="100">
                            <template #default="scope">
                                <span v-if="scope.row.status==1">等待处理</span>
                                <span v-if="scope.row.status==2">封禁账号</span>
                                <span v-if="scope.row.status==3">已驳回</span>
                                <span v-if="scope.row.status==4">通过但不做处理</span>
                            </template>
                        </el-table-column>
                        <el-table-column label="操作" width="100">
                            <template #default="scope">
                                <el-button size="small" type="primary" @click="addChangeU(scope.row)">修改</el-button>
                                <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="complaint-pagination">
                        <el-pagination
                            @size-change="handleSizeChange"
                            @current-change="handleCurrentChange"
                            :page-sizes="[10, 20, 30, 50, 100]"
                            :page-size="dataContainer.limit"
                            :current-page="dataContainer.page"
                            layout="total, sizes, prev, pager, next, jumper"
                            :total="dataContainer.tableData.total"
                        />
                    </div>
                </div>
            </el-tab-pane>
        </el-tabs>

        <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
            <div class="complaint-form-row">
                <span class="complaint-form-label">审核结果：</span>
                <el-radio-group v-model="dataContainer.state" class="ml-4">
                    <el-radio :label="2">封禁账号</el-radio>
                    <el-radio :label="3">驳回</el-radio>
                    <el-radio :label="4">4通过但不做处理</el-radio>
                </el-radio-group>
            </div>
            <div class="complaint-form-row">
                <span class="complaint-form-label">审核说明：</span>
                <el-input
                    class="complaint-form-textarea"
                    v-model="dataContainer.description"
                    type="textarea"
                    rows="4"
                    placeholder="请输入审核说明"
                />
            </div>
            <template #footer>
                <span class="dialog-footer">
                    <el-button @click="dataContainer.dialogFormVisibleU = false">取消</el-button>
                    <el-button type="primary" @click="StairNoticeToU">确认</el-button>
                </span>
            </template>
        </el-dialog>
    </div>
</template>
<script>
/**
 * 页面例子
 */
import { defineComponent, reactive, toRef } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import http from '@/http/request.js';
import { userDataStore } from '@/store/user';
export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        let userData = userDataStore();
        const dataContainer = reactive({
            userInfo: toRef(userData, 'userInfo'),
            loading: false,
            activeName: 'first',
            tableData: {},
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            id: 0,
            name: "",
            imageUrl: "",
            url: "",
            targetId: '',
            description: "",
            state: 0,
            routeUrl: '',
            active: 1,
            inactive: 2,
            userNameT:'',
            contentT:'',
            typeT:'',
            inviteVerifyData: [ 
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '等待处理',
                    value: 1
                },
                {
                    label: '封禁账号',
                    value: 2
                },
                {
                    label: '已驳回',
                    value: 3
                },
                {
                    label: '通过但不做处理',
                    value: 4
                }
            ]


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            dataContainer.userNameT = ''
            dataContainer.contentT = ''
            dataContainer.typeT = ''
            if (event.srcElement.innerText == '用户投诉') {
                dataContainer.classify = 1
                dataSelect();
            }
            if (event.srcElement.innerText == '群组投诉') {
                dataContainer.classify = 2
                dataSelect();
            }
        }
        /**
         * 搜索
         */
        function handleSearch() {
            dataContainer.page = 1
            dataSelect();
        }
        function clearSearch() {
            dataContainer.page = 1
            dataContainer.userNameT = ''
            dataContainer.contentT = ''
            dataContainer.typeT = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('admin/complaint/page', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    userName: dataContainer.userNameT,
                    targetType: dataContainer.classify,
                    targetUserName: dataContainer.contentT,
                    targetChatRoomsName: '',
                    status: dataContainer.typeT,
                }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData = {}
                let returnData = res.data
                dataContainer.tableData = returnData
            })
        }
        dataSelect()
        /**  分页事件*/
        function handleSizeChange(val) {
            dataContainer.limit = val
            dataSelect()
        }
        function handleCurrentChange(val) {
            dataContainer.page = val
            dataSelect()
        }
        function changeBtn(row) {
            http.post('admin/base/banner/updateState', {

                id: row.id,
                state: row.state,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '修改成功',
                        type: 'success',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                }
            })
        }
        /**
         * 添加、修改弹框
         */
        function addChangeU(row) {
                dataContainer.titles = '审核'
                dataContainer.id = row.id
                dataContainer.targetId = row.targetId
                dataContainer.description = ''
                dataContainer.state = ''
            
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data
        }
         console.log()
        function StairNoticeToU() {
            
            http.post('admin/complaint/updateComplaint', {
                id: dataContainer.id,
                targetId: dataContainer.targetId,
                feedback: dataContainer.description,
                status: dataContainer.state,
                handlerId: dataContainer.userInfo.userId,
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    ElMessage({
                        message: '操作成功',
                        type: 'success',
                        onClose: () => {
                            dataContainer.dialogFormVisibleU = false
                            dataSelect()
                        }
                    })
                } else {
                    ElMessage({
                        message: res.msg,
                        type: 'warning',
                        onClose: () => {
                            dataSelect()
                        }
                    })
                }
            })
        }
        /** 删除 */
        function handleDelete(data) {
            http.post('admin/base/banner/delete', {
                id: data.id
            }, {}).then((res) => {
                console.log(res)
                if (res.code == 0) {
                    messageSuccess('删除成功');
                    dataSelect();
                } else {
                    messageError(res.msg);
                }
            })
        }
         /** 跳转用户 */
        function updates(userId,querys) {
            router.push({
                name: 'userDetail',
                query:{
                    userId:userId,
                },
                params: {
                    sign: userId || new Date().getTime(),
                    querys,
                },
            });
        }
        return {
            dataContainer,
            addChangeU,
            handleClick,
            handleSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            clearSearch,
            updates,

        };
    },
});
</script>

<style lang="scss" scoped>
.complaint-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.complaint-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.complaint-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.complaint-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.complaint-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.complaint-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.complaint-filter-input {
    width: 150px;
}

.complaint-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.complaint-tabs {
    :deep(.el-tabs__header) {
        margin-bottom: 0;
        background: var(--nf-card-bg, #fff);
        border: 1px solid var(--nf-border, #e8eaed);
        border-bottom: none;
        border-radius: var(--nf-radius-md, 8px) var(--nf-radius-md, 8px) 0 0;
        padding: 0 var(--nf-space-md, 16px);
        box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
    }

    :deep(.el-tabs__item) {
        color: var(--nf-text-regular, #303133);
        font-size: 14px;
        height: 44px;
        line-height: 44px;

        &.is-active {
            color: var(--nf-brand, #4286fa);
            font-weight: 600;
        }
    }

    :deep(.el-tabs__active-bar) {
        background-color: var(--nf-brand, #4286fa);
    }

    :deep(.el-tabs__nav-wrap::after) {
        background-color: var(--nf-border, #e8eaed);
    }
}

.complaint-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.complaint-user-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.complaint-img-list {
    display: flex;
    flex-wrap: wrap;
}

.complaint-img-item {
    margin: 2px;
}

.complaint-media-thumb {
    width: 50px;
    height: 50px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.complaint-media-preview {
    width: 200px;
    height: 200px;
    object-fit: cover;
    display: block;
}

.complaint-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.complaint-form-row {
    display: flex;
    align-items: flex-start;
    margin-bottom: var(--nf-space-sm, 12px);
}

.complaint-form-label {
    width: 200px;
    flex-shrink: 0;
    text-align: right;
    padding-right: var(--nf-space-sm, 12px);
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    line-height: 32px;
}

.complaint-form-textarea {
    width: 50%;
}
</style>
