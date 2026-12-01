<script>
/**
 * 大屏主页面
 * 采用缩放的形式进行适配，搭配rem的话很方便实用
 *  */
import {
    defineComponent,
    ref,
    getCurrentInstance,
    reactive,
    toRef,
    computed,
    onMounted,
    onActivated,
    watch,
} from 'vue';
import AutoScalContainerV2 from '@/components/autoScalContainerV2.vue';
import ViewHead from './components/viewHead.vue';
import { setRem } from '@/common/rem.js';
import img_1 from './assets/bg.png';
import img_2 from './assets/1-1-bg.png';
import Box_1 from './components/box_1.vue';
import Box_2 from './components/box_2.vue';
import Box_3 from './components/box_3.vue';
import Box_4 from './components/box_4.vue';
import Box_5 from './components/box_5.vue';
import { useRoute } from 'vue-router';

export default defineComponent({
    name: 'BigScreenView',
    components: {
        AutoScalContainerV2,
        ViewHead,
        Box_1,
        Box_2,
        Box_3,
        Box_4,
        Box_5,
    },
    setup() {
        let route = useRoute();
        const dataContainer = reactive({
            loading: false,
            img: {
                img_1,
                img_2,
            },
            fit: 'contain',
        });
        /**
         * 缩放计算事件
         *  */
        function handleResizeScreen(rect) {
            rect = rect || {};
            /**
             * 计算缩放倍数 1920 * 1080
             * 根据设计图自己配置
             *  */
            let baseSize = 16; //基础大小，相当于1rem = 16像素
            let scale = rect.width / 1920;
            let fontSize = Math.round(baseSize * scale * 100) / 100 + 'px';
            setRem(fontSize);
        }
        watch(
            route,
            () => {
                let queryParams = route.query || {};
                let fitMap = {
                    cover: 'cover',
                    contain: 'contain',
                };
                dataContainer.fit = fitMap[queryParams.fit] || 'contain';
            },
            {
                immediate: true,
            },
        );
        return {
            dataContainer,
            handleResizeScreen,
        };
    },
});
</script>

<template>
    <div class="big-screen-view bs-show4-page">
        <AutoScalContainerV2
            :ratio="1920 / 1080"
            @onResizeScreen="handleResizeScreen"
            :fit="dataContainer.fit"
        >
            <div
                class="big-screen-view-container"
                :style="{
                    '--bg-img-1': `url(${dataContainer.img.img_1})`,
                    '--bg-img-2': `url(${dataContainer.img.img_2})`,
                }"
            >
                <div class="bs-show4-hero-accent" aria-hidden="true"></div>
                <div class="head">
                    <ViewHead title="数据可视化大屏展示">
                        <template #left>
                            <span class="bs-show4-badge">AUTO VIZ</span>
                        </template>
                    </ViewHead>
                </div>
                <div class="content">
                    <div class="top">
                        <Box_1></Box_1>
                    </div>
                    <div class="content">
                        <div class="left">
                            <div class="box">
                                <Box_2></Box_2>
                            </div>
                            <div class="box">
                                <Box_3></Box_3>
                            </div>
                        </div>
                        <div class="right">
                            <div class="box">
                                <Box_4></Box_4>
                            </div>
                            <div class="box">
                                <Box_5></Box_5>
                            </div>
                        </div>
                    </div>
                </div>
            </div>
        </AutoScalContainerV2>
    </div>
</template>

<style lang="scss" scoped>
.bs-show4-page {
    --bs-brand: var(--nf-brand, #4286fa);
    --bs-brand-deep: var(--nf-brand-deep, #1066f9);
    --bs-brand-lite: var(--nf-brand-lite, #e8f0fe);
    --bs-panel-border: rgba(66, 134, 250, 0.38);
    --bs-outer-bg: #050d24;
    --bs-panel-bg: rgba(66, 134, 250, 0.04);
}

.big-screen-view {
    width: 100%;
    height: 100%;
    overflow: hidden;
    background:
        radial-gradient(ellipse 80% 45% at 50% 0%, rgba(66, 134, 250, 0.14) 0%, transparent 60%),
        linear-gradient(180deg, #0c1f45 0%, var(--bs-outer-bg, #050d24) 100%);

    .big-screen-view-container {
        width: 100%;
        height: 100%;
        background-color: transparent;
        display: flex;
        flex-direction: column;
        background-image: var(--bg-img-1);
        background-repeat: no-repeat;
        background-size: 100% 100%;
        background-position: center;
        position: relative;

        .bs-show4-hero-accent {
            position: absolute;
            top: 0;
            left: 50%;
            transform: translateX(-50%);
            width: min(720px, 60%);
            height: 3px;
            z-index: 3;
            border-radius: 0 0 2px 2px;
            background: linear-gradient(
                90deg,
                transparent 0%,
                var(--bs-brand, #4286fa) 50%,
                transparent 100%
            );
            box-shadow: 0 0 16px rgba(66, 134, 250, 0.45);
            pointer-events: none;
        }

        > .head {
            height: 5.688rem;
            position: relative;
            z-index: 2;

            &::after {
                content: '';
                position: absolute;
                bottom: 0;
                left: 50%;
                transform: translateX(-50%);
                width: 36%;
                height: 1px;
                background: linear-gradient(
                    90deg,
                    transparent,
                    rgba(66, 134, 250, 0.55),
                    transparent
                );
                pointer-events: none;
            }
        }

        :deep(.view-head-cp-container > .centre) {
            text-shadow: 0 0 24px rgba(66, 134, 250, 0.35);
        }

        :deep(.bs-show4-badge) {
            display: inline-flex;
            align-items: center;
            padding: 4px 10px;
            font-size: 12px;
            font-weight: 600;
            letter-spacing: 1px;
            color: var(--bs-brand-lite, #e8f0fe);
            background: rgba(66, 134, 250, 0.15);
            border: 1px solid rgba(66, 134, 250, 0.4);
            border-radius: 4px;
        }

        > .content {
            display: flex;
            flex-direction: column;
            flex: 1 1 0;
            width: 100%;
            height: 0;
            position: relative;
            z-index: 2;

            > .top {
                width: 100%;
                height: 12.438rem;
                padding: 0 0.938rem;
                box-sizing: border-box;
                border-bottom: 1px solid rgba(66, 134, 250, 0.22);
                box-shadow: 0 4px 12px rgba(66, 134, 250, 0.06);
            }

            > .content {
                display: flex;
                flex-direction: row;
                justify-content: space-between;
                flex: 1 1 0;
                width: 100%;
                height: 0;
                padding: 0 0.938rem 0.938rem 0.938rem;
                box-sizing: border-box;

                > .left,
                > .right {
                    display: flex;
                    flex-direction: column;

                    > .box {
                        width: 100%;
                        flex: 1 1 0;
                        height: 0;
                        background-image: var(--bg-img-2);
                        background-repeat: no-repeat;
                        background-size: 100% 100%;
                        background-position: center;
                        margin: 0 0 0.75rem 0;
                        border: 1px solid var(--bs-panel-border, rgba(66, 134, 250, 0.38));
                        border-radius: 8px;
                        background-color: var(--bs-panel-bg);
                        box-shadow:
                            0 0 14px rgba(66, 134, 250, 0.12),
                            inset 0 1px 0 rgba(66, 134, 250, 0.1);
                        overflow: hidden;
                        position: relative;

                        &::before,
                        &::after {
                            content: '';
                            position: absolute;
                            width: 12px;
                            height: 12px;
                            pointer-events: none;
                            z-index: 1;
                        }

                        &::before {
                            top: 0;
                            left: 0;
                            border-top: 2px solid var(--bs-brand, #4286fa);
                            border-left: 2px solid var(--bs-brand, #4286fa);
                            border-radius: 8px 0 0 0;
                        }

                        &::after {
                            bottom: 0;
                            right: 0;
                            border-bottom: 2px solid var(--bs-brand, #4286fa);
                            border-right: 2px solid var(--bs-brand, #4286fa);
                            border-radius: 0 0 8px 0;
                        }

                        &:last-child {
                            margin: 0;
                        }
                    }
                }

                > .left {
                    height: 100%;
                    width: 34.375rem;
                }

                > .right {
                    height: 100%;
                    width: 34.375rem;
                }
            }
        }

        :deep(.box-cp-container > .container) {
            background-color: rgba(66, 134, 250, 0.1) !important;
            border: 1px solid rgba(66, 134, 250, 0.32);
            border-radius: 8px;
            box-shadow: inset 0 1px 0 rgba(66, 134, 250, 0.12);
            color: rgba(255, 255, 255, 0.92);
            line-height: 1.5;
        }

        :deep(.box-cp-container > .container a) {
            display: inline-block;
            color: var(--bs-brand-lite, #e8f0fe) !important;
            background-color: transparent !important;
            border: 1px solid var(--bs-brand, #4286fa) !important;
            padding: 4px 12px !important;
            border-radius: 6px !important;
            font-size: 0.875rem;
            text-decoration: none;
            transition: background-color 0.2s, border-color 0.2s;

            &:hover {
                background-color: rgba(66, 134, 250, 0.18) !important;
                border-color: var(--bs-brand-deep, #1066f9) !important;
                color: #fff !important;
            }
        }
    }
}
</style>
