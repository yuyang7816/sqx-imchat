<script>
/*
 * 404
 */
import { defineComponent, reactive } from 'vue';
import svg404 from '@/assets/img-list/404.svg';
import { useRoute, useRouter } from 'vue-router';

export default defineComponent({
    setup() {
        const route = useRoute();
        const dataContainer = reactive({
            svg404: svg404,
            path: '',
        });
        /** 初始化 */
        function initData() {
            let params = route.query || {};
            dataContainer.path = params.fullPath || params.path || '';
        }
        initData();
        return {
            dataContainer,
        };
    },
});
</script>

<template>
    <div class="err404-page">
        <div class="err404-card">
            <div class="nf-page-hero err404-hero">
                <span class="hero-badge">页面错误</span>
                <h2 class="hero-title">404 页面不存在</h2>
                <p class="hero-desc">对不起，您正在寻找的页面不存在</p>
            </div>
            <div class="err404-body">
                <div class="err404-visual">
                    <img :src="dataContainer.svg404" alt="404" />
                </div>
                <div class="err404-detail">
                    <div v-if="dataContainer.path" class="err404-path">
                        <span class="err404-path-label">所访问地址</span>
                        <span class="err404-path-value">{{ dataContainer.path }}</span>
                    </div>
                    <p class="err404-msg">
                        尝试检查 URL 的错误，然后按浏览器上的刷新按钮或尝试在我们的应用程序中找到其他内容。
                    </p>
                    <router-link class="err404-btn" to="/main/index">返回首页</router-link>
                </div>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.err404-page {
    min-height: 100%;
    width: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    display: flex;
    align-items: center;
    justify-content: center;
}

.err404-card {
    width: 100%;
    max-width: 960px;
    background: var(--nf-card-bg, #ffffff);
    border-radius: var(--nf-radius-md, 8px);
    box-shadow: var(--nf-shadow-card, 0 1px 4px rgba(0, 0, 0, 0.06));
    overflow: hidden;
}

.err404-hero {
    margin-bottom: 0;
    border-radius: 0;
    box-shadow: none;

    &::after {
        left: var(--nf-space-md, 16px);
        right: var(--nf-space-md, 16px);
    }
}

.err404-body {
    display: flex;
    flex-direction: row;
    align-items: center;
    gap: var(--nf-space-xl, 24px);
    padding: var(--nf-space-md, 16px) var(--nf-space-lg, 20px) var(--nf-space-xl, 24px);
}

.err404-visual {
    flex: 1 1 0;
    min-width: 0;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: var(--nf-space-sm, 12px);
    background: var(--nf-brand-lite, #e8f0fe);
    border-radius: var(--nf-radius-md, 8px);
    border: 1px solid var(--nf-border, #e8eaed);

    > img {
        width: 100%;
        max-width: 360px;
        height: auto;
        object-fit: contain;
    }
}

.err404-detail {
    flex: 1 1 0;
    min-width: 0;
    display: flex;
    flex-direction: column;
    gap: var(--nf-space-md, 16px);
}

.err404-path {
    display: flex;
    flex-direction: column;
    gap: 4px;
    padding: var(--nf-space-sm, 12px) var(--nf-space-md, 16px);
    background: var(--nf-page-bg, #f4f6fa);
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
}

.err404-path-label {
    font-size: 12px;
    color: var(--nf-text-secondary, #909399);
    font-weight: 500;
}

.err404-path-value {
    font-size: 13px;
    color: var(--nf-text-primary, #1a2433);
    word-break: break-all;
    line-height: 1.5;
}

.err404-msg {
    margin: 0;
    font-size: 13px;
    line-height: 1.6;
    color: var(--nf-text-regular, #303133);
    font-weight: normal;
}

.err404-btn {
    align-self: flex-start;
    display: inline-flex;
    align-items: center;
    justify-content: center;
    min-width: 120px;
    height: 36px;
    padding: 0 20px;
    border: 1px solid var(--nf-brand, #4286fa);
    border-radius: var(--nf-radius-sm, 6px);
    background-color: transparent;
    color: var(--nf-brand, #4286fa);
    font-size: 14px;
    font-weight: 500;
    text-decoration: none;
    transition: background-color 0.2s, color 0.2s;

    &:hover {
        background-color: var(--nf-brand-lite, #e8f0fe);
        color: var(--nf-brand-deep, #1066f9);
    }
}

@media (max-width: 768px) {
    .err404-body {
        flex-direction: column;
    }

    .err404-visual > img {
        max-width: 240px;
    }

    .err404-btn {
        align-self: stretch;
    }
}
</style>
