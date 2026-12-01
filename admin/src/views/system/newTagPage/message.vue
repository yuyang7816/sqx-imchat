<template>
    <div class="message-page">
        <div class="nf-page-hero message-hero">
            <span class="hero-badge">消息中心</span>
            <h2 class="hero-title">消息管理</h2>
            <p class="hero-desc">查看用户消息与系统公告，支持按类型切换 Tab 并刷新列表</p>
        </div>

        <div class="nf-filter-card message-filter">
            <div class="filter-head">操作</div>
            <div class="message-filter-form">
                <div class="message-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                </div>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="message-tabs" @tab-click="handleClick">
            <el-tab-pane label="用户消息" name="first">
                <div class="nf-table-card message-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100"></el-table-column>
                        <el-table-column prop="sort" label="用户" width="100">
                            <template #default="scope">
                                <span
                                    class="message-user-link"
                                    @click="updates(scope.row.userId)"
                                >{{ scope.row.userName ? scope.row.userName : '-' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="title" label="标题"></el-table-column>
                        <el-table-column prop="content" label="内容"></el-table-column>
                        <el-table-column prop="isSee" label="状态" width="100">
                            <template #default="scope">
                                <span v-if="scope.row.isSee == 1">已查看</span>
                                <span v-if="scope.row.isSee == 2">未查看</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    </el-table>
                    <div class="message-pagination">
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
            <el-tab-pane label="系统公告" name="second">
                <div class="nf-table-card message-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100"></el-table-column>
                        <el-table-column prop="sort" label="用户" width="100">
                            <template #default="scope">
                                <span
                                    class="message-user-link"
                                    @click="updates(scope.row.userId)"
                                >{{ scope.row.userName ? scope.row.userName : '-' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="title" label="标题"></el-table-column>
                        <el-table-column prop="content" label="内容"></el-table-column>
                        <el-table-column prop="isSee" label="状态" width="100">
                            <template #default="scope">
                                <span v-if="scope.row.isSee == 1">已查看</span>
                                <span v-if="scope.row.isSee == 2">未查看</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                    </el-table>
                    <div class="message-pagination">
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
            <div class="message-form-row">
                <span class="message-form-label">名称：</span>
                <el-input
                    class="message-form-input"
                    v-model="dataContainer.name"
                    type="text"
                    placeholder="请输入名称"
                />
            </div>
            <div class="message-form-row">
                <span class="message-form-label">链接：</span>
                <el-input
                    class="message-form-input"
                    v-model="dataContainer.url"
                    type="text"
                    placeholder="请输入链接"
                />
            </div>
            <div class="message-form-row">
                <span class="message-form-label">描述：</span>
                <el-input
                    class="message-form-input"
                    v-model="dataContainer.description"
                    type="text"
                    placeholder="请输入描述"
                />
            </div>
            <div class="message-form-row">
                <span class="message-form-label">排序：</span>
                <el-input
                    class="message-form-input"
                    v-model="dataContainer.sort"
                    type="text"
                    placeholder="请输入排序"
                />
            </div>
            <div class="message-form-row">
                <span class="message-form-label">图像：</span>
                <div class="message-upload-wrap">
                    <el-upload
                        class="avatar-uploader message-uploader"
                        v-model="dataContainer.imageUrl"
                        action="https://tcxxadmin.xianmaxiong.com/sqx_fast/alioss/upload"
                        :show-file-list="false"
                        :on-success="handleAvatarSuccess1"
                    >
                        <img
                            v-if="dataContainer.imageUrl"
                            :src="dataContainer.imageUrl"
                            class="message-upload-img"
                        />
                        <SvgIcon v-else class="message-upload-icon" name="svg:plus.svg" />
                    </el-upload>
                </div>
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
            classify: 2,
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


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '用户消息') {
                dataContainer.classify = 2
                dataSelect();
            }
            if (event.srcElement.innerText == '系统公告') {
                dataContainer.classify = 1
                dataSelect();
            }
        }
        /**
         * 搜索
         */
        function handleSearch() {
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.post('admin/messageInfo/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                // name: '',
                type: dataContainer.classify,
                // state: '',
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
        /** 跳转用户详情 */
        function updates(userId, querys) {
            if(userId){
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
            updates,

        };
    },
});
</script>

<style lang="scss" scoped>
.message-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.message-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.message-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.message-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.message-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.message-tabs {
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

.message-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.message-user-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.message-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.message-form-row {
    display: flex;
    align-items: flex-start;
    margin-bottom: var(--nf-space-sm, 12px);
}

.message-form-label {
    width: 200px;
    flex-shrink: 0;
    text-align: right;
    padding-right: var(--nf-space-sm, 12px);
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    line-height: 32px;
}

.message-form-input {
    width: 50%;
}

.message-upload-wrap {
    display: inline-block;
}

.message-uploader {
    width: 148px;
    height: 148px;
    border: 1px dashed var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
    text-align: center;
    line-height: 148px;
    color: var(--nf-border, #e8eaed);
    overflow: hidden;
}

.message-upload-img {
    width: 148px;
    height: 148px;
    object-fit: cover;
    display: block;
}

.message-upload-icon {
    width: 23px;
    height: 23px;
    color: var(--nf-border, #e8eaed);
}
</style>
