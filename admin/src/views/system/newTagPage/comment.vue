<template>
    <div class="comment-page">
        <div class="nf-page-hero comment-hero">
            <span class="hero-badge">聊天会话</span>
            <h2 class="hero-title">会话列表管理</h2>
            <p class="hero-desc">查看用户私聊会话汇总，支持按昵称与内容筛选，可查看完整聊天记录</p>
        </div>

        <div class="nf-filter-card comment-filter">
            <div class="filter-head">筛选条件</div>
            <div class="comment-filter-form">
                <div class="comment-filter-item">
                    <span class="comment-filter-label">用户昵称：</span>
                    <el-input
                        v-model="dataContainer.userNameT"
                        placeholder="请输入用户昵称"
                        @keydown.enter.native="handleSearch"
                        class="comment-filter-input"
                    />
                </div>
                <div class="comment-filter-item">
                    <span class="comment-filter-label">内容：</span>
                    <el-input
                        v-model="dataContainer.contentT"
                        placeholder="请输入内容"
                        @keydown.enter.native="handleSearch"
                        class="comment-filter-input"
                    />
                </div>
                <div class="comment-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="comment-tabs" @tab-click="handleClick">
            <el-tab-pane label="聊天会话" name="first">
                <div class="nf-table-card comment-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100">
                            <template #default="scope">
                                {{ scope.$index + 1 }}
                            </template>
                        </el-table-column>
                        <el-table-column prop="senderUserName" label="用户昵称">
                            <template #default="scope">
                                <div
                                    v-if="scope.row.senderUserName"
                                    class="comment-user-link"
                                    @click="updates(scope.row.senderUserId)"
                                >
                                    {{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}
                                </div>
                                <div
                                    v-if="scope.row.receiverUserName"
                                    class="comment-user-link"
                                    @click="updates(scope.row.receiverUserId)"
                                >
                                    {{ scope.row.receiverUserName ? scope.row.receiverUserName : '未绑定' }}
                                </div>
                            </template>
                        </el-table-column>
                        <el-table-column prop="senderAvatar" label="用户图头">
                            <template #default="scope">
                                <img
                                    v-if="scope.row.senderAvatar"
                                    :src="scope.row.senderAvatar"
                                    class="comment-avatar"
                                />
                                <img
                                    v-if="scope.row.receiverAvatar"
                                    :src="scope.row.receiverAvatar"
                                    class="comment-avatar"
                                />
                            </template>
                        </el-table-column>
                        <el-table-column prop="messageCount" label="信息数量" width="180"></el-table-column>
                        <el-table-column prop="lastMessageTime" label="创建时间" width="180"></el-table-column>
                        <el-table-column label="操作" width="100">
                            <template #default="scope">
                                <el-button size="small" type="primary" @click="ltChange(scope.row)">
                                    聊天记录
                                </el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="comment-pagination">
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

        <el-dialog v-model="dataContainer.dialogFormVisibleLt" title="聊天记录" width="80%" center>
                <div class="comment-dialog-filter">
                    <div class="comment-filter-item">
                        <span class="comment-filter-label">用户昵称：</span>
                        <el-input
                            v-model="dataContainer.userNameC"
                            placeholder="请输入用户昵称"
                            @keydown.enter.native="handleSearchLt"
                            class="comment-filter-input"
                        />
                    </div>
                    <div class="comment-filter-item">
                        <span class="comment-filter-label">聊天内容：</span>
                        <el-input
                            v-model="dataContainer.contentC"
                            placeholder="请输入聊天内容"
                            @keydown.enter.native="handleSearchLt"
                            class="comment-filter-input"
                        />
                    </div>
                    <div class="comment-filter-actions">
                        <el-button size="small" type="primary" plain @click="handleSearchLt()">查询</el-button>
                        <el-button size="small" type="primary" plain @click="clearSearchLt()">重置</el-button>
                    </div>
                </div>
                <el-table :data="dataContainer.tableDataLt.records" v-loading="dataContainer.loadingCy">
                    <el-table-column prop="id" label="编号" width="100"></el-table-column>
                    <el-table-column prop="senderUserName" label="用户昵称" width="150">
                        <template #default="scope">
                            <span
                                v-if="scope.row.senderUserName"
                                class="comment-user-link"
                                @click="updates(scope.row.senderUserId)"
                            >
                                {{ scope.row.senderUserName ? scope.row.senderUserName : '未绑定' }}
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="senderAvatar" label="用户图头" width="100">
                        <template #default="scope">
                            <img
                                v-if="scope.row.senderAvatar"
                                :src="scope.row.senderAvatar"
                                class="comment-avatar"
                            />
                        </template>
                    </el-table-column>
                    <el-table-column prop="type" label="内容类型">
                        <template #default="scope">
                            <span v-if="scope.row.type == 1">普通消息</span>
                            <span v-if="scope.row.type == 2">表情</span>
                            <span v-if="scope.row.type == 3">图片</span>
                            <span v-if="scope.row.type == 4">视频</span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="content" label="聊天内容">
                        <template #default="scope">
                            <span v-if="scope.row.type == 1">{{ scope.row.content }}</span>
                            <span v-if="scope.row.type == 2">
                                <img
                                    class="comment-emoji"
                                    :src="'https://im.xianmaxiong.com/emoji/' + scope.row.content"
                                    alt=""
                                />
                            </span>
                            <span v-if="scope.row.type == 3">
                                <el-popover placement="top-start" title="" trigger="hover" popper-style="width:420px;">
                                    <template #reference>
                                        <img class="comment-media-thumb" :src="scope.row.content" alt="" />
                                    </template>
                                    <template #default>
                                        <img class="comment-media-preview" :src="scope.row.content" alt="" />
                                    </template>
                                </el-popover>
                            </span>
                            <span v-if="scope.row.type == 4">
                                <video
                                    class="comment-video"
                                    :src="scope.row.content"
                                    type="audio/wav"
                                    controls="controls"
                                ></video>
                            </span>
                        </template>
                    </el-table-column>
                    <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                </el-table>
                <div class="comment-pagination">
                    <el-pagination
                        @size-change="handleSizeChangeLt"
                        @current-change="handleCurrentChangeLt"
                        :page-sizes="[10, 20, 30, 50, 100]"
                        :page-size="dataContainer.limit"
                        :current-page="dataContainer.page"
                        layout="total, sizes, prev, pager, next, jumper"
                        :total="dataContainer.tableDataLt.total"
                    />
                </div>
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
export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        const dataContainer = reactive({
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
            sort: 0,
            description: "",
            state: 0,
            routeUrl:'',
            active:1,
            inactive:2,
            userNameT:'',
            contentT:'',
            typeT:'',
            inviteVerifyData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '普通消息',
                    value: 1
                },
                {
                    label: '表情',
                    value: 2
                },
                {
                    label: '图片',
                    value: 3
                },
                {
                    label: '视频',
                    value: 4
                }
            ],
            pageC:1,
            limitC:10,
            userNameC:'',
            phoneC:'',
            typeC:'',
            contentC:'',
            receiverUserId:'',
            senderUserId:'',
            dialogFormVisibleLt:false,
            loadingCy:false,
            tableDataLt:{},


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '聊天会话') {
                dataContainer.classify = 1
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
            http.post('admin/history/chatHistory', {
                // params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    // targetType: dataContainer.classify,
                    userName: dataContainer.userNameT,
                    // type:dataContainer.typeT,
                    // content: dataContainer.contentT,
                // }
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
                        state:row.state,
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
                    }else{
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
            if (row) {
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.name = row.name
                dataContainer.imageUrl = row.imageUrl
                dataContainer.url = row.url
                dataContainer.sort = row.sort
                dataContainer.description = row.description
                dataContainer.state = row.state
            } else {
                dataContainer.titles = '添加'
                dataContainer.id = ''
                dataContainer.name = ''
                dataContainer.imageUrl = ''
                dataContainer.url = ''
                dataContainer.sort = ''
                dataContainer.description = ''
                dataContainer.state = ''
            }
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data
        }
        function StairNoticeToU() {
            
           if (dataContainer.titles == '添加') { 
                dataContainer.routeUrl = 'admin/base/banner/save'
            } else {
                dataContainer.routeUrl = 'admin/base/banner/update'
            }
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                name: dataContainer.name,
                imageUrl: dataContainer.imageUrl,
                classify: dataContainer.classify,
                url: dataContainer.url,
                sort: dataContainer.sort,
                description: dataContainer.description,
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
             id:data.id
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
        /** 聊天记录 弹框 */
        function ltChange(row) {
            dataContainer.receiverUserId = row.receiverUserId
            dataContainer.senderUserId = row.senderUserId
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataContainer.pageC = 1
           
            dataSelectLt();
             dataContainer.dialogFormVisibleLt = true
        }
        /** 聊天记录 数据 */
        function dataSelectLt() {
            dataContainer.loadingCy = true
            http.post('admin/history/userChatHistory', {
                // params: {
                    page: dataContainer.pageC,
                    limit: dataContainer.limitC,
                    receiverUserId: dataContainer.receiverUserId,
                    senderUserId: dataContainer.senderUserId,
                    userName: dataContainer.userNameC,
                    // phone: dataContainer.phoneC,
                    // targetType:2,
                    // type:dataContainer.typeC,
                    content:dataContainer.contentC,
                // }
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loadingCy = false;
                dataContainer.tableDataLt = {}
                let returnData = res.data
                dataContainer.tableDataLt = returnData
            })
        }
        function handleSearchLt() {
            dataSelectLt();
        }
        function clearSearchLt(){
            dataContainer.pageC = 1
            dataContainer.userNameC = ''
            dataContainer.phoneC = ''
            dataContainer.typeC = ''
            dataContainer.contentC = ''
            dataSelectLt();
        }
         function handleSizeChangeLt(val) {
            dataContainer.limitC = val
            dataSelectLt()
        }
        function handleCurrentChangeLt(val) {
            dataContainer.pageC = val
            dataSelectLt()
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
            clearSearch,
            dataSelect,
            handleSizeChange,
            handleCurrentChange,
            changeBtn,
            handleAvatarSuccess1,
            StairNoticeToU,
            handleDelete,
            ltChange,
            dataSelectLt,
            handleSearchLt,
            clearSearchLt,
            handleSizeChangeLt,
            handleCurrentChangeLt,
            updates,

        };
    },
});
</script>

<style lang="scss" scoped>
.comment-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.comment-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.comment-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.comment-filter-form,
.comment-dialog-filter {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.comment-dialog-filter {
    margin-bottom: var(--nf-space-md, 16px);
    padding-bottom: var(--nf-space-md, 16px);
    border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.comment-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.comment-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.comment-filter-input {
    width: 150px;
}

.comment-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.comment-tabs {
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

.comment-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.comment-user-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.comment-avatar {
    width: 60px;
    height: 60px;
    margin: 3px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.comment-emoji {
    width: 20px;
    height: 20px;
    margin: 3px;
}

.comment-media-thumb {
    width: 50px;
    height: 50px;
    margin: 3px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.comment-media-preview {
    width: 400px;
    height: auto;
    max-width: 100%;
    display: block;
}

.comment-video {
    width: 180px;
    height: 100px;
    border-radius: var(--nf-radius-sm, 6px);
}

.comment-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}
</style>
