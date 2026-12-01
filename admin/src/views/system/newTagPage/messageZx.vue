<template>
    <div class="messagezx-page">
        <div class="nf-page-hero messagezx-hero">
            <span class="hero-badge">注销管理</span>
            <h2 class="hero-title">轮播与分类管理</h2>
            <p class="hero-desc">管理轮播图与首页分类展示，支持排序、状态切换、图片上传与删除</p>
        </div>

        <div class="nf-filter-card messagezx-filter">
            <div class="filter-head">快捷操作</div>
            <div class="messagezx-filter-actions">
                <el-button size="small" type="primary" plain @click="handleSearch()">刷新</el-button>
                <el-button size="small" type="primary" @click="addChangeU()">添加</el-button>
            </div>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="messagezx-tabs" @tab-click="handleClick">
            <el-tab-pane label="轮播图" name="first">
                <div class="nf-table-card messagezx-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100"></el-table-column>
                        <el-table-column prop="name" label="名称"></el-table-column>
                        <el-table-column prop="imageUrl" label="图片">
                            <template #default="scope">
                                <img :src="scope.row.imageUrl" class="messagezx-thumb" />
                            </template>
                        </el-table-column>
                        <el-table-column prop="url" label="链接" width="100"></el-table-column>
                        <el-table-column prop="description" label="描述" width="100"></el-table-column>
                        <el-table-column prop="sort" label="顺序" width="100"></el-table-column>
                        <el-table-column prop="url" label="状态" width="100">
                            <template #default="scope">
                                <el-switch
                                    v-model="scope.row.state"
                                    class="ml-2"
                                    :active-value="dataContainer.active"
                                    :inactive-value="dataContainer.inactive"
                                    @change="changeBtn(scope.row)"
                                    style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                                />
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                        <el-table-column label="操作" width="160">
                            <template #default="scope">
                                <div class="messagezx-row-actions">
                                    <el-button size="small" type="primary" @click="addChangeU(scope.row)">
                                        修改
                                    </el-button>
                                    <el-button size="small" type="danger" @click="handleDelete(scope.row)">
                                        删除
                                    </el-button>
                                </div>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="messagezx-pagination">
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
            <el-tab-pane label="首页分类" name="second">
                <div class="nf-table-card messagezx-table-card">
                    <el-table
                        :data="dataContainer.tableData.records"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100"></el-table-column>
                        <el-table-column prop="name" label="名称"></el-table-column>
                        <el-table-column prop="imageUrl" label="图片">
                            <template #default="scope">
                                <img :src="scope.row.imageUrl" class="messagezx-thumb" />
                            </template>
                        </el-table-column>
                        <el-table-column prop="url" label="链接" width="100"></el-table-column>
                        <el-table-column prop="description" label="描述" width="100"></el-table-column>
                        <el-table-column prop="sort" label="顺序" width="100"></el-table-column>
                        <el-table-column prop="url" label="状态" width="100">
                            <template #default="scope">
                                <el-switch
                                    v-model="scope.row.state"
                                    class="ml-2"
                                    :active-value="dataContainer.active"
                                    :inactive-value="dataContainer.inactive"
                                    @change="changeBtn(scope.row)"
                                    style="--el-switch-on-color: #13ce66; --el-switch-off-color: #ff4949"
                                />
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                        <el-table-column label="操作" width="160">
                            <template #default="scope">
                                <div class="messagezx-row-actions">
                                    <el-button size="small" type="primary" @click="addChangeU(scope.row)">
                                        修改
                                    </el-button>
                                    <el-button size="small" type="danger" @click="handleDelete(scope.row)">
                                        删除
                                    </el-button>
                                </div>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="messagezx-pagination">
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
            <div class="messagezx-form-row">
                <span class="messagezx-form-label">名称：</span>
                <el-input
                    class="messagezx-form-input"
                    v-model="dataContainer.name"
                    type="text"
                    placeholder="请输入名称"
                />
            </div>
            <div class="messagezx-form-row">
                <span class="messagezx-form-label">链接：</span>
                <el-input
                    class="messagezx-form-input"
                    v-model="dataContainer.url"
                    type="text"
                    placeholder="请输入链接"
                />
            </div>
            <div class="messagezx-form-row">
                <span class="messagezx-form-label">描述：</span>
                <el-input
                    class="messagezx-form-input"
                    v-model="dataContainer.description"
                    type="text"
                    placeholder="请输入描述"
                />
            </div>
            <div class="messagezx-form-row">
                <span class="messagezx-form-label">排序：</span>
                <el-input
                    class="messagezx-form-input"
                    v-model="dataContainer.sort"
                    type="text"
                    placeholder="请输入排序"
                />
            </div>
            <div class="messagezx-form-row">
                <span class="messagezx-form-label">图像：</span>
                <div class="messagezx-upload-wrap">
                    <el-upload
                        class="messagezx-uploader"
                        v-model="dataContainer.imageUrl"
                        action="https://tcxxadmin.xianmaxiong.com/sqx_fast/alioss/upload"
                        :show-file-list="false"
                        :on-success="handleAvatarSuccess1"
                    >
                        <img
                            v-if="dataContainer.imageUrl"
                            :src="dataContainer.imageUrl"
                            class="messagezx-upload-img"
                        />
                        <SvgIcon v-else class="messagezx-upload-icon" name="svg:plus.svg"></SvgIcon>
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


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)

            if (event.srcElement.innerText == '轮播图') {
                dataContainer.classify = 1
                dataSelect();
            }
            if (event.srcElement.innerText == '首页分类') {
                dataContainer.classify = 2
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
            http.post('admin/base/banner/page', {

                page: dataContainer.page,
                limit: dataContainer.limit,
                name: '',
                classify: dataContainer.classify,
                state: '',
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

        };
    },
});
</script>

<style lang="scss" scoped>
.messagezx-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.messagezx-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.messagezx-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.messagezx-filter-actions {
    display: flex;
    justify-content: flex-end;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.messagezx-tabs {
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

.messagezx-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.messagezx-thumb {
    width: 60px;
    height: 60px;
    object-fit: cover;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.messagezx-row-actions {
    display: flex;
    flex-wrap: wrap;
    gap: var(--nf-space-xs, 8px);
}

.messagezx-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.messagezx-form-row {
    display: flex;
    align-items: center;
    margin-bottom: var(--nf-space-md, 16px);
}

.messagezx-form-label {
    width: 200px;
    flex-shrink: 0;
    text-align: right;
    padding-right: var(--nf-space-sm, 12px);
    color: var(--nf-text-regular, #303133);
    font-size: 14px;
    box-sizing: border-box;
}

.messagezx-form-input {
    width: 50%;
}

.messagezx-upload-wrap {
    display: inline-block;
}

.messagezx-uploader {
    width: 148px;
    height: 148px;
    border: 1px dashed var(--nf-border, #e8eaed);
    border-radius: var(--nf-radius-sm, 6px);
    text-align: center;
    line-height: 148px;
    color: var(--nf-text-secondary, #909399);
    overflow: hidden;
    cursor: pointer;
    transition: border-color 0.2s;

    &:hover {
        border-color: var(--nf-brand, #4286fa);
    }
}

.messagezx-upload-img {
    width: 148px;
    height: 148px;
    object-fit: cover;
    display: block;
}

.messagezx-upload-icon {
    width: 23px;
    height: 23px;
    color: var(--nf-text-secondary, #909399);
}

.dialog-footer {
    display: flex;
    justify-content: center;
    gap: var(--nf-space-sm, 12px);
}
</style>
