<script>
/**
 * 左侧菜单组件
 */
import { defineComponent, ref, reactive, onMounted, toRef } from 'vue';
import { useRoute } from 'vue-router';
import MenuItem from './menuItem.vue';

export default defineComponent({
    name: 'Menu',
    components: {
        MenuItem,
    },
    props: {
        dataList: {
            type: Array,
            default: () => {
                return [];
            },
        },
        collapse: {
            type: Boolean,
            default: false,
        },
    },
    setup(props) {
        const route = useRoute();
        const ElMenuRef = ref(null);
        const dataContainer = reactive({
            dataList: toRef(props, 'dataList'),
            collapse: toRef(props, 'collapse'),
        });

        onMounted(() => {
            if (!ElMenuRef.value) return;
            let el = ElMenuRef.value.$el;
            let hasActiveSubEl = el.querySelector('.el-sub-menu .is-sub-defin-active');
            if (!hasActiveSubEl) return;
            ElMenuRef.value.open(route.path);
        });

        return {
            dataContainer,
            route,
            ElMenuRef,
        };
    },
});
</script>

<template>
    <el-menu
        class="menu-container nf-sidebar-menu"
        ref="ElMenuRef"
        :collapse="dataContainer.collapse"
        :default-active="route.path"
        :router="false"
    >
        <MenuItem
            v-for="item in dataContainer.dataList"
            :key="item.path || item.url"
            :dataInfo="item"
        ></MenuItem>
    </el-menu>
</template>

<style scoped lang="scss">
.menu-container {
    width: 100%;
    border: none !important;
    padding: 8px;
    box-sizing: border-box;
    overflow-x: hidden;
    --el-menu-active-color: var(--nf-brand) !important;
    --el-menu-text-color: var(--nf-text-regular) !important;
    --el-menu-hover-bg-color: var(--nf-sidebar-bg-alt) !important;
    --el-menu-bg-color: transparent !important;
    --el-menu-item-height: 44px !important;
    --el-menu-sub-item-height: 44px !important;
    --el-menu-base-level-padding: 12px !important;
    --el-menu-level-padding: 12px !important;

    :deep(.menu-item-container) {
        .el-sub-menu__icon-arrow {
            margin-top: 0 !important;
            top: initial !important;
            right: 12px !important;
        }

        .el-menu {
            padding: 0;
        }

        .el-sub-menu__title,
        .el-menu-item {
            min-height: var(--el-menu-item-height) !important;
            height: fit-content !important;
            line-height: initial !important;
            border-radius: var(--nf-radius-sm);
            margin-bottom: 2px;
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
        }

        .el-menu-item {
            display: flex;
            align-items: center;

            &.is-active {
                background-color: var(--nf-brand-lite) !important;
                color: var(--nf-brand) !important;
                position: relative;

                &::before {
                    content: '';
                    position: absolute;
                    left: 0;
                    top: 0;
                    bottom: 0;
                    width: 3px;
                    background: var(--nf-brand);
                    border-radius: 0 2px 2px 0;
                }
            }

            &:hover:not(.is-active) {
                background-color: var(--nf-sidebar-bg-alt) !important;
            }
        }

        .el-sub-menu {
            &.is-active > .el-sub-menu__title,
            &.is-sub-defin-active > .el-sub-menu__title {
                color: var(--nf-brand) !important;
            }

            &.is-sub-defin-active > .el-sub-menu__title {
                background-color: var(--nf-brand-lite) !important;
                position: relative;

                &::before {
                    content: '';
                    position: absolute;
                    left: 0;
                    top: 0;
                    bottom: 0;
                    width: 3px;
                    background: var(--nf-brand);
                    border-radius: 0 2px 2px 0;
                }
            }
        }

        .menu-item-icon {
            width: 18px;
            height: 18px;
            margin-right: 8px;
            flex-shrink: 0;
        }

        .menu-item-label {
            overflow: hidden;
            text-overflow: ellipsis;
            white-space: nowrap;
        }
    }
}
</style>
