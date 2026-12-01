<template>
    <div class="show-list-add-page">
        <div class="nf-page-hero show-list-hero">
            <span class="hero-badge">示例页面</span>
            <h2 class="hero-title">数据编辑页面</h2>
            <p class="hero-desc">
                {{ isUpdate ? '编辑已有数据标识对应记录，修改后提交保存' : '新增数据记录，填写表单后提交保存' }}
            </p>
        </div>

        <div class="nf-filter-card show-list-meta">
            <div class="filter-head">页面信息</div>
            <div class="show-list-meta-body">
                <p class="show-list-meta-item">
                    <span class="show-list-meta-label">当前加载时间：</span>
                    <span>{{ dataContainer.nowTime }}</span>
                </p>
                <p class="show-list-meta-item">
                    <span class="show-list-meta-label">当前加载时间戳：</span>
                    <span>{{ dataContainer.nowTime_1 }}</span>
                </p>
                <p class="show-list-meta-item">
                    <span class="show-list-meta-label">数据唯一标识：</span>
                    <span>{{ dataContainer.form.id || '—' }}</span>
                </p>
                <div class="show-list-meta-actions">
                    <el-button type="primary" @click="handleClick_2">
                        更新标签信息（修改标题，切换缓存状态），不会更改目录配置，就是说重新重目录配置处创建该标签会使用目录的配置
                    </el-button>
                </div>
            </div>
        </div>

        <div class="nf-table-card show-list-form-card">
            <div class="filter-head">数据编辑</div>
            <div class="show-list-form-body">
                <el-form
                    :model="dataContainer.form"
                    ref="FormElRef"
                    :inline="true"
                    :rules="dataContainer.rules"
                    label-width="120px"
                    class="show-list-form"
                >
                    <el-row :gutter="0">
                        <el-col :span="8" :xs="6">
                            <el-form-item label="修改数据名称" prop="name">
                                <el-input
                                    v-model="dataContainer.form.name"
                                    placeholder="请输入"
                                    clearable
                                />
                            </el-form-item>
                        </el-col>
                        <el-col :span="8" :xs="6">
                            <el-form-item label="修改数据code" prop="code">
                                <el-input
                                    v-model="dataContainer.form.code"
                                    placeholder="请输入"
                                    clearable
                                />
                            </el-form-item>
                        </el-col>
                        <el-col :span="8" :xs="6">
                            <el-form-item label="修改数据id" prop="id">
                                <el-input
                                    v-model="dataContainer.form.id"
                                    placeholder="请输入"
                                    clearable
                                />
                            </el-form-item>
                        </el-col>
                        <el-col :span="8" :xs="6">
                            <el-form-item label="修改数据id" prop="id">
                                <el-input
                                    v-model="dataContainer.form.id"
                                    placeholder="请输入"
                                    clearable
                                />
                            </el-form-item>
                        </el-col>
                    </el-row>
                </el-form>
                <div class="show-list-form-actions">
                    <el-button type="primary" @click="handleSubmit">提交</el-button>
                </div>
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
    onMounted,
    computed,
} from 'vue';
import { useRouter, useRoute } from 'vue-router';
import SvgIcon from '@/components/svgIcon/index.vue';
import { Delete } from '@element-plus/icons-vue';
import { verifiedData } from '@/common/verifiedTools';
import { messageError } from '@/action/messagePrompt.js';
import { findTag, updateTag } from '@/action/tagListTools';

export default defineComponent({
    components: {
        SvgIcon,
        Delete,
    },
    setup() {
        const FormElRef = ref(null); //组件实例
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            loading: false,
            form: {},
            nowTime: new Date(),
            nowTime_1: new Date().getTime(),
            rules: {
                name: [{ required: true, message: '请输入数据', trigger: 'blur' }],
            },
        });
        const isUpdate = computed(() => !!route.params.sign);
        /**
         * 数据初始化
         */
        function initData() {
            let params = route.params;
            if (!params.sign) return;
            dataContainer.form = {
                id: params.sign,
            };
        }
        initData();
        /** 提交数据 */
        function handleSubmit() {
            /** 使用组件自带方法验证数据 */
            if (!FormElRef.value) return;
            FormElRef.value.validate((valid, e) => {
                if (e) {
                    /** 打印报错信息 */
                    let msg = e[Object.keys(e)[0]][0].message;
                    messageError(msg);
                }
                if (!valid) return;
                /** 像后端提交 */
            });
        }
        /**
         * 数据验证
         * 外部可调用
         *  */
        function validData(data) {
            const failData = verifiedData(data, {
                name: {
                    msg: '名称 不能为空',
                    validate(value, option) {
                        if (!value && value !== 0) return false;
                        return true;
                    },
                },
            });
            return failData;
        }
        function handleClick_2() {
            let tag = findTag(route.path) || {};
            if (!tag) return;
            updateTag({
                tag: {
                    ...tag,
                    title: tag.title + '-1',
                    isCache: !tag.isCache,
                },
                layoutName: tag.layoutName,
            });
        }
        return {
            dataContainer,
            initData,
            FormElRef,
            handleSubmit,
            handleClick_2,
            isUpdate,
        };
    },
});
</script>

<style lang="scss" scoped>
.show-list-add-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.show-list-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.show-list-meta {
    margin-bottom: var(--nf-space-sm, 12px);
}

.show-list-meta-body {
    display: flex;
    flex-direction: column;
    gap: var(--nf-space-xs, 8px);
}

.show-list-meta-item {
    margin: 0;
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    line-height: 1.6;
}

.show-list-meta-label {
    color: var(--nf-text-secondary, #606266);
}

.show-list-meta-actions {
    padding-top: var(--nf-space-xs, 8px);

    :deep(.el-button--primary) {
        background-color: transparent;
        border-color: var(--nf-brand, #4286fa);
        color: var(--nf-brand, #4286fa);
        white-space: normal;
        height: auto;
        line-height: 1.5;
        padding: 8px 16px;

        &:hover {
            background-color: var(--nf-brand-lite, #e8f0fe);
            border-color: var(--nf-brand, #4286fa);
            color: var(--nf-brand-deep, #1066f9);
        }
    }
}

.show-list-form-card {
    margin-bottom: 0;
}

.show-list-form-body {
    display: flex;
    flex-direction: column;
}

.show-list-form {
    width: 100%;
}

.show-list-form-actions {
    display: flex;
    justify-content: flex-start;
    padding-top: var(--nf-space-sm, 12px);
    margin-top: var(--nf-space-sm, 12px);
    border-top: 1px solid var(--nf-border, #e8eaed);

    :deep(.el-button--primary) {
        background-color: transparent;
        border-color: var(--nf-brand, #4286fa);
        color: var(--nf-brand, #4286fa);

        &:hover {
            background-color: var(--nf-brand-lite, #e8f0fe);
            border-color: var(--nf-brand, #4286fa);
            color: var(--nf-brand-deep, #1066f9);
        }
    }
}
</style>
