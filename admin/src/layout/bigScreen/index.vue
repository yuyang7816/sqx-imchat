<script>
/**
 * 大屏展示 layout
 * 负责相应事件的统一分发处理
 */
import {
    ref,
    defineComponent,
    h,
    reactive,
    watch,
    toRef,
    computed,
    onMounted,
    onUnmounted,
} from 'vue';
import { useRouter, useRoute } from 'vue-router';
import keepAliveRouter from '@/components/keepAliveRouter.vue';
import { userDataStore } from '@/store/user';

export default defineComponent({
    name: 'ScreenLayout',
    components: {
        keepAliveRouter,
    },
    props: {},
    setup() {
        let userData = userDataStore();
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            layoutName: 'big-screen',
            tagsMap: toRef(userData, 'tagsMap'),
        });
        /**
         * 需要缓存的页面列表
         * 根据标签列表来的，需要改的话只需要处理标签列表
         *  */
        const cacheTagList = computed(() => {
            let tagList = dataContainer.tagsMap[dataContainer.layoutName || ''] || [];
            return tagList
                .filter((item) => {
                    return item.isCache;
                })
                .map((item) => {
                    /** 缓存组件是根据path命名来缓存的 */
                    return item.path;
                });
        });
        return {
            dataContainer,
            cacheTagList,
        };
    },
});
</script>

<template>
    <div class="big-screen-layout bs-layout-shell">
        <div class="bs-layout-vignette" aria-hidden="true"></div>
        <keepAliveRouter :cacheList="cacheTagList"></keepAliveRouter>
    </div>
</template>

<style scoped lang="scss">
.bs-layout-shell {
    --bs-brand: var(--nf-brand, #4286fa);
    --bs-brand-deep: var(--nf-brand-deep, #1066f9);
    --bs-outer-bg: #050d24;
}

.big-screen-layout {
    width: 100vw;
    height: 100vh;
    overflow: hidden;
    position: relative;
    background:
        radial-gradient(ellipse 70% 50% at 50% 100%, rgba(16, 102, 249, 0.08) 0%, transparent 55%),
        linear-gradient(180deg, #0a1838 0%, var(--bs-outer-bg, #050d24) 100%);

    .bs-layout-vignette {
        position: absolute;
        inset: 0;
        pointer-events: none;
        z-index: 0;
        box-shadow:
            inset 0 0 80px rgba(66, 134, 250, 0.06),
            inset 0 0 0 1px rgba(66, 134, 250, 0.12);
    }

    :deep(> *) {
        position: relative;
        z-index: 1;
        width: 100%;
        height: 100%;
    }
}
</style>
