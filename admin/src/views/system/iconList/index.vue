<script>
/**
 * 页面例子
 * 显示所有icon
 */
import { defineComponent, reactive, computed } from 'vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import { iconList } from '@/components/svgIcon/common.js';
import DefinScrollbar from '@/components/definScrollbar.vue';
import { copyValue } from '@/common/otherTools';
import { messageSuccess } from '@/action/messagePrompt';

export default defineComponent({
    components: {
        SvgIcon,
        DefinScrollbar,
    },
    setup() {
        const dataContainer = reactive({
            iconList: iconList,
            keyword: '',
        });

        const filteredIconList = computed(() => {
            const kw = dataContainer.keyword.trim().toLowerCase();
            if (!kw) {
                return dataContainer.iconList;
            }
            return dataContainer.iconList.filter((item) =>
                item.name.toLowerCase().includes(kw)
            );
        });

        /** copy事件 */
        function onClick(item) {
            let msg = `<SvgIcon
:style="'width:23px;height:23px;'"
name="${item.name}"></SvgIcon>`;
            copyValue(msg);
            messageSuccess('复制成功');
        }

        function clearSearch() {
            dataContainer.keyword = '';
        }

        return {
            dataContainer,
            filteredIconList,
            onClick,
            clearSearch,
        };
    },
});
</script>

<template>
    <DefinScrollbar height="100%" :showUpBt="true">
        <div class="icon-page">
            <div class="nf-page-hero icon-hero">
                <span class="hero-badge">图标库</span>
                <h2 class="hero-title">SVG 图标列表</h2>
                <p class="hero-desc">浏览项目内置 SVG 图标，点击图标即可复制 SvgIcon 组件引用代码</p>
            </div>

            <div class="nf-filter-card icon-filter">
                <div class="filter-head">筛选条件</div>
                <div class="icon-filter-form">
                    <div class="icon-filter-item">
                        <span class="icon-filter-label">图标名称：</span>
                        <el-input
                            v-model="dataContainer.keyword"
                            placeholder="请输入图标名称关键词"
                            clearable
                            class="icon-filter-input"
                        />
                    </div>
                    <div class="icon-filter-actions">
                        <el-button size="small" @click="clearSearch">重置</el-button>
                    </div>
                </div>
            </div>

            <div class="nf-table-card icon-grid-card">
                <div class="icon-grid-head">
                    <span class="icon-grid-title">图标列表</span>
                    <span class="icon-grid-count">共 {{ filteredIconList.length }} 个</span>
                </div>
                <div class="icon-grid">
                    <div
                        class="icon-grid-item"
                        v-for="(item, index) in filteredIconList"
                        @click="onClick(item)"
                        :key="index"
                    >
                        <SvgIcon :style="'width:23px;height:23px;'" :name="item.name"></SvgIcon>
                        <div class="icon-grid-name">{{ item.name }}</div>
                    </div>
                </div>
                <div v-if="filteredIconList.length === 0" class="icon-empty">暂无匹配的图标</div>
            </div>
        </div>
    </DefinScrollbar>
</template>

<style lang="scss" scoped>
.icon-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.icon-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.icon-filter {
    margin-bottom: var(--nf-space-sm, 12px);
}

.icon-filter-form {
    display: flex;
    flex-wrap: wrap;
    align-items: center;
    gap: var(--nf-space-sm, 12px);
}

.icon-filter-item {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
}

.icon-filter-label {
    font-size: 14px;
    color: var(--nf-text-regular, #303133);
    white-space: nowrap;
}

.icon-filter-input {
    width: 220px;
}

.icon-filter-actions {
    display: inline-flex;
    align-items: center;
    gap: var(--nf-space-xs, 8px);
    margin-left: auto;
}

.icon-grid-card {
    margin-bottom: 0;
}

.icon-grid-head {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: var(--nf-space-sm, 12px);
    padding-bottom: var(--nf-space-sm, 12px);
    border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.icon-grid-title {
    font-size: 14px;
    font-weight: 600;
    color: var(--nf-text-primary, #1a2433);
}

.icon-grid-count {
    font-size: 13px;
    color: var(--nf-text-secondary, #909399);
}

.icon-grid {
    display: grid;
    grid-template-columns: repeat(auto-fill, minmax(100px, 1fr));
    gap: var(--nf-space-xs, 8px);
}

.icon-grid-item {
    display: flex;
    flex-direction: column;
    justify-content: flex-start;
    align-items: center;
    cursor: pointer;
    transition: background-color 0.2s, border-color 0.2s;
    border-radius: var(--nf-radius-sm, 6px);
    padding: var(--nf-space-md, 16px) var(--nf-space-sm, 12px);
    box-sizing: border-box;
    border: 1px solid var(--nf-border, #e8eaed);
    background: var(--nf-sidebar-bg-alt, #f7f8fa);

    &:hover {
        background: var(--nf-brand-lite, #e8f0fe);
        border-color: var(--nf-brand, #4286fa);

        .icon-grid-name {
            color: var(--nf-brand, #4286fa);
        }

        :deep(.svg-icon) {
            color: var(--nf-brand, #4286fa);
        }
    }
}

.icon-grid-name {
    font-size: 13px;
    margin-top: var(--nf-space-xs, 8px);
    text-align: center;
    color: var(--nf-text-regular, #303133);
    word-break: break-all;
    line-height: 1.4;
}

.icon-empty {
    padding: var(--nf-space-xl, 24px);
    text-align: center;
    color: var(--nf-text-secondary, #909399);
    font-size: 14px;
}
</style>
