<template>
    <div class="alloc-page">
        <div class="nf-page-hero alloc-hero">
            <span class="hero-badge">系统配置</span>
            <h2 class="hero-title">参数配置管理</h2>
            <p class="hero-desc">按分类查看与修改系统参数，支持协议类富文本编辑</p>
        </div>

        <el-tabs v-model="dataContainer.activeName" class="alloc-tabs" @tab-click="handleClick">
            <el-tab-pane
                v-for="(item, index) in dataContainer.tableData"
                :key="index"
                :label="item.paramTypeDesc"
                :name="'index' + index"
            >
                <div class="nf-table-card alloc-table-card">
                    <el-table
                        :data="item.sysConfigEntityList"
                        v-loading="dataContainer.loading"
                        style="width: 100%"
                    >
                        <el-table-column prop="id" label="编号" width="100"></el-table-column>
                        <el-table-column prop="remark" label="类型" width="300"></el-table-column>
                        <el-table-column prop="paramValue" label="内容">
                            <template #default="scope">
                                <el-popover placement="top-start" title="" trigger="hover">
                                    <div class="alloc-popover-body">{{ scope.row.paramValue }}</div>
                                    <template #reference>
                                        <div class="alloc-cell-clamp">{{ scope.row.paramValue }}</div>
                                    </template>
                                </el-popover>
                            </template>
                        </el-table-column>
                        <el-table-column prop="createTime" label="创建时间" width="180"></el-table-column>
                        <el-table-column label="操作" width="100">
                            <template #default="scope">
                                <el-button size="small" type="primary" @click="addChangeU(scope.row)">
                                    修改
                                </el-button>
                            </template>
                        </el-table-column>
                    </el-table>
                    <div class="alloc-pagination">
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
            <div class="alloc-form-row">
                <span class="alloc-form-label">类型：</span>
                <el-input
                    class="alloc-form-input"
                    v-model="dataContainer.remark"
                    type="text"
                    placeholder="请输入类型"
                />
            </div>
            <div class="alloc-form-row alloc-form-row--editor" v-if="dataContainer.paramType == 'xieyi'">
                <span class="alloc-form-label alloc-form-label--top">描述：</span>
                <div class="alloc-editor-wrap">
                    <QuillEditor
                        v-model:content="dataContainer.paramValue"
                        contentType="html"
                        :options="editorOptions"
                        @ready="onEditorReady"
                        class="alloc-quill"
                    />
                </div>
            </div>
            <div class="alloc-form-row" v-else>
                <span class="alloc-form-label">描述：</span>
                <el-input
                    class="alloc-form-input"
                    v-model="dataContainer.paramValue"
                    type="text"
                    placeholder="请输入描述"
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
import { defineComponent, reactive, toRef,ref } from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { findTag, deleteTags } from '@/action/tagListTools';
import http from '@/http/request.js';
// import { VueQuillEditor } from '@vueup/vue-quill';
import { QuillEditor } from '@vueup/vue-quill';
import '@vueup/vue-quill/dist/vue-quill.snow.css';
export default defineComponent({
    components: {
        SvgIcon,
        // VueQuillEditor,
        QuillEditor,
    },
    setup() {
        const router = useRouter();
        const route = useRoute();
        const url = ''
        const formData = ref({
        id:null,
        CONT: null
    });
    const editorOptions = {
       modules: {
          toolbar: [
                ['bold', 'italic', 'underline', 'strike'], // 加粗 斜体 下划线 删除线
                [{ color: [] }, { background: [] }], // 字体颜色、字体背景颜色
                [{ align: [] }], // 对齐方式
                [{ size: ['small', false, 'large', 'huge'] }], // 字体大小
                [{ font: [] }], // 字体种类
                [{ header: [1, 2, 3, 4, 5, 6, false] }], // 标题
                [{ direction: 'ltl' }], // 文本方向
                [{ direction: 'rtl' }], // 文本方向
                [{ indent: '-1' }, { indent: '+1' }], // 缩进
                [{ list: 'ordered' }, { list: 'bullet' }], // 有序、无序列表
                [{ script: 'sub' }, { script: 'super' }], // 上标/下标
                ['blockquote', 'code-block'], // 引用  代码块
                ['clean'], // 清除文本格式
                ['link', 'image', 'video'], // 链接、图片、视频
          ]
      }
    }
 
    // 用于存储 Quill 实例
    let quillInstance = null;
 
    // 图片上传处理函数
    const handleImageUpload = () => {
      const input = document.createElement('input');
      input.type = 'file';
      input.accept = 'image/*';
      input.click();
 
      input.onchange = async (e) => {
        console.log('图片图片',e);
        const file = e.target.files[0];
        if (file) {
            
          try {
            // 上传图片axios
            const response = await uploadImg(file);
            const imageUrl = response; 
            console.log('response---',)
            // insertImageToEditor(imageUrl);
            
          } catch (error) {
            console.error('图片上传失败', error);
          }
        }
      };
    };
 
// 文件上传处理函数
    const handleFileUpload = () => {
      const input = document.createElement('input');
      input.type = 'file';
      input.accept = '*/*'; // 接受所有类型的文件 .docx,.pdf
      input.click();
 
      input.onchange = async (e) => {
        const file = e.target.files[0];
        if (file) {
          const maxSize = 10 * 1024 * 1024; // 10MB
          if (file.size > maxSize) {
            toast(t('sys.file-error-msg'), 'error');
            return;
          }
          try {
            const response = await uploadFile(file);
            const fileUrl = response.data.url; // 假设返回的文件 URL 在 response.data
            insertFileToEditor(fileUrl, file.name); // 插入文件链接到编辑器
          } catch (error) {
            console.error('文件上传失败', error);
          }
        }
      };
    };
 
    // 将上传的图片插入编辑器
    const insertImageToEditor = (imageUrl) => {
       
      if (quillInstance) {
        const range = quillInstance.getSelection();
        quillInstance.insertEmbed(range.index, 'image', imageUrl);
      }
    };
 
// 将上传的文件插入编辑器
     const insertFileToEditor = (fileUrl, fileName) => {
      if (quillInstance) {
        const range = quillInstance.getSelection();
        const link = `<a href="${fileUrl}" target="_blank">${fileName}</a>`;
        quillInstance.clipboard.dangerouslyPasteHTML(range.index, link); // 插入文件链接
      }
    };
 
    // 在编辑器准备好后，获取 Quill 实例
    const onEditorReady = (quill) => {
      quillInstance = quill; // 保存 quill 实例
      const toolbar = quill.getModule('toolbar');
      toolbar.addHandler('image', handleImageUpload); // 替换默认的图片上传行为
      toolbar.addHandler('link', handleFileUpload); // 添加自定义文件上传处理
    };
      
        const dataContainer = reactive({
            loading: false,
            activeName: 'index0',
            tableData: [],
            page: 1,
            limit: 10,
            classify: 1,
            dialogFormVisibleU: false,
            titles: '添加',
            id: '',
            paramKey: "",
            paramType: "",
            paramTypeDesc: "",
            paramValue: '',
            remark: "",
            status: 0,
            routeUrl:'',
            active:1,
            inactive:2,


        });

        /** 跳转相应Tab */
        function handleClick(tab, event) {
            console.log(event.srcElement.innerText)
            for(var i in dataContainer.classifyIds){
					 if(vent.srcElement.innerText == dataContainer.classifyIds[i].name){
						 dataContainer.classifyIdT = dataContainer.classifyIds[i].id
						 dataSelect();
					 }
				 }


            // if (event.srcElement.innerText == '全局系统配置') {
            //     dataContainer.classify = 1
            //     dataSelect();
            // }
            // if (event.srcElement.innerText == '首页分类') {
            //     dataContainer.classify = 2
            //     dataSelect();
            // }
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
            http.get('sys/config/list', {

                // page: dataContainer.page,
                // limit: dataContainer.limit,
                // name: '',
                // classify: dataContainer.classify,
                // state: '',
            }, {
            }).then((res) => {
                console.log(res)
                dataContainer.loading = false;
                dataContainer.tableData = []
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
            http.post('sys/config/list', {
                    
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
            
                dataContainer.titles = '修改'
                dataContainer.id = row.id
                dataContainer.paramKey = row.paramKey
                dataContainer.paramType = row.paramType
                dataContainer.paramTypeDesc = row.paramTypeDesc
                dataContainer.paramValue = row.paramValue
                dataContainer.remark = row.remark
                dataContainer.status = row.status
            
            dataContainer.dialogFormVisibleU = true


        }
        function handleAvatarSuccess1(file, fileList) {
            dataContainer.imageUrl = file.data
        }
        function StairNoticeToU() {
            
          
            dataContainer.routeUrl = 'sys/config/update'
            http.post(dataContainer.routeUrl, {
                id: dataContainer.id,
                paramKey: dataContainer.paramKey,
                paramValue: dataContainer.paramValue,
                status: dataContainer.status,
                remark: dataContainer.remark,
                paramType: dataContainer.paramType,
                paramTypeDesc: dataContainer.paramTypeDesc,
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
        function uploadImg(file) {
            const formData = new FormData();
            formData.append('file', file);
            http.post("alioss/upload", formData, {
            headers: {
                'Content-Type': 'multipart/form-data'
            }
        }).then((res) => {
                    console.log(res)
                    insertImageToEditor(res.data);
                    
                });
        }
        function uploadFile(file) {
            const formData = new FormData();
            formData.append('file', file);
            http.post("/upload/file", formData, {
            headers: {
                'Content-Type': 'multipart/form-data'
            }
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
            editorOptions,
            onEditorReady,
            handleImageUpload,
            insertFileToEditor,
            uploadImg,
            uploadFile,

        };
    },
});
</script>

<style lang="scss" scoped>
.alloc-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.alloc-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.alloc-tabs {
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

.alloc-table-card {
    margin-bottom: 0;
    border-top-left-radius: 0;
    border-top-right-radius: 0;
    border-top: none;
    padding-top: var(--nf-space-sm, 12px);
}

.alloc-cell-clamp {
    display: -webkit-box;
    -webkit-box-orient: vertical;
    -webkit-line-clamp: 3;
    overflow: hidden;
    max-height: 80px;
    color: var(--nf-text-regular, #303133);
    line-height: 1.5;
}

.alloc-popover-body {
    width: 300px;
    max-height: 240px;
    overflow-y: auto;
    word-break: break-all;
    color: var(--nf-text-regular, #303133);
    line-height: 1.5;
}

.alloc-pagination {
    display: flex;
    justify-content: center;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);
}

.alloc-form-row {
    display: flex;
    align-items: center;
    margin-bottom: var(--nf-space-md, 16px);

    &--editor {
        align-items: flex-start;
    }
}

.alloc-form-label {
    width: 200px;
    flex-shrink: 0;
    text-align: right;
    padding-right: var(--nf-space-sm, 12px);
    color: var(--nf-text-regular, #303133);
    font-size: 14px;
    box-sizing: border-box;

    &--top {
        padding-top: 8px;
    }
}

.alloc-form-input {
    width: 50%;
}

.alloc-editor-wrap {
    width: 50%;
    flex: 1;
    max-width: calc(100% - 200px);
}

.alloc-quill {
    min-height: 300px;
}

.dialog-footer {
    display: flex;
    justify-content: center;
    gap: var(--nf-space-sm, 12px);
}
</style>
