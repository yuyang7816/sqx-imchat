<script>
/**
 * 操作 layout
 * 负责相应事件的统一分发处理
 */
import { defineComponent, reactive, toRef, computed, ref } from 'vue';
import Navbar from './components/navbar.vue';
import Menu from './components/menu.vue';
import TagList from './components/tagList.vue';
import { useRouter, useRoute } from 'vue-router';
import { userDataStore } from '@/store/user';
import img_1 from '@/assets/logo.png';
import keepAliveRouter from '@/components/keepAliveRouter.vue';
import DefinScrollbar from '@/components/definScrollbar.vue';
import { publicDataStore } from '@/store/public';
import { Fold, Expand } from '@element-plus/icons-vue';

export default defineComponent({
    name: 'MainLayout',
    components: {
        Menu,
        TagList,
        keepAliveRouter,
        Navbar,
        DefinScrollbar,
        Fold,
        Expand,
    },
    props: {},
    setup() {
        let publicData = publicDataStore();
        let userData = userDataStore();
        const router = useRouter();
        const route = useRoute();
        const sidebarCollapsed = ref(false);
        const dataContainer = reactive({
            name: import.meta.env.VITE_APP_name,
            fullScreen: toRef(publicData, 'fullScreen'),
            img: {
                img_1,
            },
            layoutName: 'main',
            userInfo: toRef(userData, 'userInfo'),
            tagsMap: toRef(userData, 'tagsMap'),
            userMenuList: toRef(userData, 'userMenuList'),
            iframeList: toRef(userData, 'iframeList'),
        });
        const iframePathMap = computed(() => {
            return dataContainer.iframeList
                .filter((item) => {
                    return item.layoutName == dataContainer.layoutName;
                })
                .reduce((c, i) => {
                    c[i.path] = i;
                    return c;
                }, {});
        });
        const cacheTagList = computed(() => {
            let tagList = dataContainer.tagsMap[dataContainer.layoutName || ''] || [];
            return tagList
                .filter((item) => {
                    return item.isCache;
                })
                .map((item) => {
                    return item.path;
                });
        });
        const pageTitle = computed(() => {
            return route.meta?.title || dataContainer.name || '管理端';
        });
        function toPath(path) {
            router.push(path);
        }
        function toggleSidebar() {
            sidebarCollapsed.value = !sidebarCollapsed.value;
        }
        return {
            dataContainer,
            routeIncetance: route,
            toPath,
            cacheTagList,
            iframePathMap,
            sidebarCollapsed,
            pageTitle,
            toggleSidebar,
        };
    },
});
</script>

<template>
    <div
        :class="{
            'site-wrapper main-layout': true,
            'full-screen': dataContainer.fullScreen,
            'sidebar-collapsed': sidebarCollapsed,
        }"
    >
        <header class="site-navbar">
            <div class="site-navbar__left">
                <button class="site-navbar__collapse-btn" type="button" @click="toggleSidebar">
                    <el-icon :size="16">
                        <Fold v-if="!sidebarCollapsed" />
                        <Expand v-else />
                    </el-icon>
                </button>
                <div class="site-navbar__logo" @click="toPath({ path: '/' })">
                    <el-image class="site-navbar__logo-img" :src="dataContainer.img.img_1" fit="cover" />
                    <span class="site-navbar__logo-title">{{ dataContainer.name }}</span>
                </div>
            </div>
            <div class="site-navbar__center">
                <span class="page-context-badge">当前页面</span>
                <span class="page-context-title">{{ pageTitle }}</span>
            </div>
            <div class="site-navbar__right">
                <Navbar></Navbar>
            </div>
        </header>
        <div class="site-body">
            <aside
                :class="{
                    'site-sidebar': true,
                    'is-collapsed': sidebarCollapsed,
                }"
            >
                <div class="site-sidebar__head">
                    <span class="site-sidebar__head-badge">导航</span>
                </div>
                <div class="site-sidebar__menu">
                    <DefinScrollbar height="100%" :showUpBt="false">
                        <Menu
                            :dataList="dataContainer.userMenuList"
                            :collapse="sidebarCollapsed"
                        ></Menu>
                    </DefinScrollbar>
                </div>
                <div class="site-sidebar__foot">
                    <span class="site-sidebar__foot-dot"></span>
                    <span class="site-sidebar__foot-text">管理系统</span>
                </div>
            </aside>
            <main class="site-main">
                <div class="site-tags-bar">
                    <TagList
                        :activePath="routeIncetance.path"
                        :layoutName="dataContainer.layoutName"
                    ></TagList>
                </div>
                <div class="site-view-container">
                    <keepAliveRouter :cacheList="cacheTagList"></keepAliveRouter>
                    <div
                        :style="{
                            'z-index': iframePathMap[routeIncetance.path] ? 1 : -1,
                            opacity: iframePathMap[routeIncetance.path] ? 1 : 0,
                        }"
                        class="iframe-view"
                    >
                        <iframe
                            v-for="item in dataContainer.iframeList.filter((item) => {
                                return item.layoutName == dataContainer.layoutName;
                            })"
                            :key="item.key"
                            :style="{
                                'z-index': item.path == routeIncetance.path ? 1 : -1,
                                opacity: item.path == routeIncetance.path ? 1 : 0,
                            }"
                            :src="item.src"
                            width="100%"
                            height="100%"
                            frameborder="0"
                            allowfullscreen
                        >
                        </iframe>
                    </div>
                </div>
            </main>
        </div>
    </div>
</template>

<style scoped lang="scss">
.main-layout {
    width: 100vw;
    height: 100vh;
    overflow: hidden;
    font-size: 14px;
    display: flex;
    flex-direction: column;
    position: relative;
    z-index: 9;

    &.full-screen {
        .site-sidebar {
            width: 0 !important;
            opacity: 0;
            pointer-events: none;
            border: none;
        }
    }

    .iframe-view {
        width: 100%;
        height: 100%;
        position: absolute;
        top: 0;
        left: 0;
        z-index: 1;

        > iframe {
            position: absolute;
            top: 0;
            left: 0;
            z-index: -1;
        }
    }
}
</style>
