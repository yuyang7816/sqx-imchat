<template>
    <div class="shop-manage-page">
        <div class="nf-page-hero shop-manage-hero">
            <span class="hero-badge">动态管理</span>
            <h2 class="hero-title">动态列表</h2>
            <p class="hero-desc">查看与管理用户发布的动态内容，支持按发布用户与权限筛选，可查看点赞/评论或删除</p>
        </div>

        <div class="nf-filter-card shop-manage-filter">
            <div class="filter-head">筛选条件</div>
            <div class="shop-manage-filter-form">
                <div class="shop-manage-filter-item">
                    <span class="shop-manage-filter-label">发布用户</span>
                    <el-input
                        v-model="dataContainer.userNameT"
                        placeholder="请输入发布用户"
                        @keydown.enter.native="handleSearch"
                        class="shop-manage-filter-input"
                    />
                </div>
                <div class="shop-manage-filter-item">
                    <span class="shop-manage-filter-label">权限设置</span>
                    <el-select
                        v-model="dataContainer.privacyT"
                        class="shop-manage-filter-input"
                        placeholder="请选择权限设置"
                        @change="handleSearch"
                    >
                        <el-option
                            v-for="(item, index) in dataContainer.statusData"
                            :key="index"
                            :label="item.label"
                            :value="item.value"
                        />
                    </el-select>
                </div>
                <div class="shop-manage-filter-actions">
                    <el-button size="small" type="primary" plain @click="handleSearch()">查询</el-button>
                    <el-button size="small" type="warning" plain @click="clearSearch()">重置</el-button>
                </div>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="shop-manage-tabs" @tab-click="handleClick">
            <el-tab-pane label="动态列表" name="first">
                <div class="nf-table-card shop-manage-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100" fixed="left"></el-table-column>
                        <el-table-column prop="userName" label="发布用户" fixed="left">
                            <template #default="scope">
                                <span
                                    v-if="scope.row.userName"
                                    class="shop-manage-user-link"
                                    @click="updates(scope.row.userId)"
                                >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="avatar" label="头像" width="100">
                            <template #default="scope">
                                <img :src="scope.row.avatar" class="shop-manage-avatar" />
                            </template>
                        </el-table-column>
                        <el-table-column prop="imgUrlList" label="图片" width="300">
                            <template #default="scope">
                                <el-popover
                                    placement="top-start"
                                    title=""
                                    trigger="hover"
                                    popper-style="width:420px;"
                                    v-for="(item, index) in scope.row.imgUrlList"
                                    :key="index"
                                >
                                    <template #reference>
                                        <img class="shop-manage-media-thumb" :src="item" alt="">
                                    </template>
                                    <template #default>
                                        <img class="shop-manage-media-preview" :src="item" alt="">
                                    </template>
                                </el-popover>
                            </template>
                        </el-table-column>
                        <el-table-column prop="content" label="文字描述" width="300"></el-table-column>
                        <el-table-column prop="privacy" label="权限设置" width="100" fixed="right">
                            <template #default="scope">
                                <span v-if="scope.row.privacy == 0">仅自己可见</span>
                                <span v-if="scope.row.privacy == 1">仅好友</span>
                                <span v-if="scope.row.privacy == 2">公开</span>
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                        <el-table-column label="操作" width="100" fixed="right">
                            <template #default="scope">
                                <el-button size="small" type="primary" @click="dianzanChange(scope.row)">点赞列表</el-button>
                                <el-button size="small" type="primary" @click="pinglunChange(scope.row)">评论列表</el-button>
                                <el-button size="small" type="danger" @click="handleDelete(scope.row)">删除</el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="shop-manage-pagination">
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

        <!-- 添加/修改弹框 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleU" :title="dataContainer.titles" width="80%" center>
            <div class="shop-manage-form-row">
                <span class="shop-manage-form-label">名称：</span>
                <el-input class="shop-manage-form-input" v-model="dataContainer.name" type="text" placeholder="请输入名称" />
            </div>
            <div class="shop-manage-form-row">
                <span class="shop-manage-form-label">链接：</span>
                <el-input class="shop-manage-form-input" v-model="dataContainer.url" type="text" placeholder="请输入链接" />
            </div>
            <div class="shop-manage-form-row">
                <span class="shop-manage-form-label">描述：</span>
                <el-input class="shop-manage-form-input" v-model="dataContainer.description" type="text" placeholder="请输入描述" />
            </div>
            <div class="shop-manage-form-row">
                <span class="shop-manage-form-label">排序：</span>
                <el-input class="shop-manage-form-input" v-model="dataContainer.sort" type="text" placeholder="请输入排序" />
            </div>
            <div class="shop-manage-form-row">
                <span class="shop-manage-form-label">图像：</span>
                <div class="shop-manage-upload-wrap">
                    <el-upload
                        class="avatar-uploader shop-manage-uploader"
                        v-model="dataContainer.imageUrl"
                        action="https://tcxxadmin.xianmaxiong.com/sqx_fast/alioss/upload"
                        :show-file-list="false"
                        :on-success="handleAvatarSuccess1"
                    >
                        <img v-if="dataContainer.imageUrl" :src="dataContainer.imageUrl" class="shop-manage-upload-img" />
                        <SvgIcon v-else class="shop-manage-upload-icon" name="svg:plus.svg" />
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

        <!-- 点赞列表 -->
        <el-dialog v-model="dataContainer.dialogFormVisibleDz" title="点赞列表" width="80%" center>
            <el-table :data="dataContainer.tableDataDz" v-loading="dataContainer.loading" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100"></el-table-column>
                <el-table-column prop="userName" label="点赞用户">
                    <template #default="scope">
                        <span
                            v-if="scope.row.userName"
                            class="shop-manage-user-link"
                            @click="updates(scope.row.userId)"
                        >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头">
                    <template #default="scope">
                        <img :src="scope.row.avatar" class="shop-manage-avatar" />
                    </template>
                </el-table-column>
                <el-table-column prop="createTime" label="点赞时间" width="180"></el-table-column>
            </el-table>
        </el-dialog>

        <!-- 评论列表 -->
        <el-dialog v-model="dataContainer.dialogFormVisiblePl" title="评论列表" width="80%" center>
            <el-table :data="dataContainer.tableDataPl" v-loading="dataContainer.loading" style="width: 100%">
                <el-table-column prop="userId" label="编号" width="100">
                    <template #default="scope">
                        {{ scope.$index + 1 }}
                    </template>
                </el-table-column>
                <el-table-column prop="userName" label="评论用户" width="160">
                    <template #default="scope">
                        <span
                            v-if="scope.row.userName"
                            class="shop-manage-user-link"
                            @click="updates(scope.row.userId)"
                        >{{ scope.row.userName ? scope.row.userName : '未绑定' }}</span>
                    </template>
                </el-table-column>
                <el-table-column prop="avatar" label="用户图头" width="100">
                    <template #default="scope">
                        <img :src="scope.row.avatar" class="shop-manage-avatar" />
                    </template>
                </el-table-column>
                <el-table-column prop="content" label="评论内容"></el-table-column>
                <el-table-column prop="createTime" label="评论时间" width="180"></el-table-column>
            </el-table>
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
            dialogFormVisibleDz: false,
            dialogFormVisiblePl: false,
            titles: '添加',
            id: 0,
            name: "",
            imageUrl: "",
            url: "",
            sort: 0,
            description: "",
            state: 0,
            routeUrl: '',
            active: 1,
            inactive: 2,
            tableDataDz:[],
            tableDataPl:[],
            userNameT:'',
            locationT:'',
            privacyT:'',
            statusData: [
                {
                    label: '全部',
                    value: ''
                },
                {
                    label: '仅自己可见',
                    value: 0
                },
                {
                    label: '仅好友',
                    value: 1
                },
                {
                    label: '公开',
                    value: 2
                }
            ],


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '动态列表') {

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
            dataContainer.locationT = ''
            dataContainer.privacyT = ''
            dataSelect();
        }
        /** 获取列表数据 */
        function dataSelect() {
            dataContainer.loading = true
            http.get('admin/posts/page', {
                params: {
                    page: dataContainer.page,
                    limit: dataContainer.limit,
                    userName: dataContainer.userNameT,
                    location: dataContainer.locationT,
                    privacy: dataContainer.privacyT,
                }

                // classify: dataContainer.classify,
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
            http.get('admin/posts/delete', {
                params: {
                    postsId: data.id,
                    userId: data.userId,
                }
                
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
        /** 点赞用户 弹框 */
        function dianzanChange(row) {
            
            dataContainer.tableDataDz = row.imPostsLikeDataList
            dataContainer.dialogFormVisibleDz = true
            
        }
        /** 评论用户 弹框 */
        function pinglunChange(row) {
            
            dataContainer.tableDataPl = row.imPostsCommentDataList
            dataContainer.dialogFormVisiblePl = true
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
            updates,
            dianzanChange,
            pinglunChange,

        };
    },
});
</script>

<style lang="scss" scoped>
.shop-manage-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.shop-manage-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.shop-manage-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.shop-manage-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.shop-manage-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.shop-manage-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.shop-manage-filter-input {
    width: 150px;
}

.shop-manage-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.shop-manage-tabs {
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

.shop-manage-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.shop-manage-user-link {
    color: var(--nf-brand, #4286fa);
    cursor: pointer;

    &:hover {
        color: var(--nf-brand-deep, #1066f9);
    }
}

.shop-manage-avatar {
    width: 60px;
    height: 60px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.shop-manage-media-thumb {
    width: 50px;
    height: 50px;
    margin: 3px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.shop-manage-media-preview {
    width: 400px;
    height: auto;
    display: block;
}

.shop-manage-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.shop-manage-form-row {
    display: flex;
    align-items: flex-start;
    margin-bottom: var(--nf-space-sm, 12px);
}

.shop-manage-form-label {
    width: 200px;
    flex-shrink: 0;
    text-align: right;
    padding-right: var(--nf-space-sm, 12px);
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    line-height: 32px;
}

.shop-manage-form-input {
    width: 50%;
}

.shop-manage-upload-wrap {
    display: inline-block;
}

.shop-manage-uploader {
    width: 148px;
    height: 148px;
    border: 1px dashed var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
    text-align: center;
    line-height: 148px;
    color: var(--nf-border, #e8eaed);
}

.shop-manage-upload-img {
    width: 148px;
    height: 148px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
}

.shop-manage-upload-icon {
    width: 23px;
    height: 23px;
    color: var(--nf-border, #e8eaed);
}
</style>
