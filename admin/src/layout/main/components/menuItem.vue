<script>
import { reactive, toRef } from 'vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import { useRouter, useRoute } from 'vue-router';
import linkItem from './linkItem.vue';

export default {
    name: 'MenuItem',
    components: {
        SvgIcon,
        linkItem,
    },
    props: {
        dataInfo: {
            type: Object,
            default: () => {
                return {};
            },
        },
    },
    setup(props) {
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            dataInfo: toRef(props, 'dataInfo'),
        });

        function handleClick(params) {
            if (params.isLink) {
                window.open(params.url);
            } else {
                router.push(params.url);
            }
        }

        return {
            dataContainer,
            handleClick,
            route,
        };
    },
};
</script>

<template>
    <div class="menu-item-container">
        <el-menu-item
            v-if="!dataContainer.dataInfo.list || dataContainer.dataInfo.list.length == 0"
            :index="dataContainer.dataInfo.url"
            :class="{
                'is-active': dataContainer.dataInfo.url == route.path,
            }"
            @click="handleClick(dataContainer.dataInfo)"
        >
            <SvgIcon
                v-if="dataContainer.dataInfo.icon || dataContainer.dataInfo.iconName"
                class="menu-item-icon"
                :style="'width:18px;height:18px;'"
                :name="dataContainer.dataInfo.icon || dataContainer.dataInfo.iconName"
            ></SvgIcon>
            <span class="menu-item-label">{{ dataContainer.dataInfo.name }}</span>
        </el-menu-item>
        <el-sub-menu
            v-else
            :index="dataContainer.dataInfo.name"
            :class="{
                'is-sub-defin-active': dataContainer.dataInfo.list.some(
                    (child) => child.url == route.path,
                ),
            }"
        >
            <template #title>
                <SvgIcon
                    v-if="dataContainer.dataInfo.icon || dataContainer.dataInfo.iconName"
                    class="menu-item-icon"
                    :style="'width:18px;height:18px;'"
                    :name="dataContainer.dataInfo.icon || dataContainer.dataInfo.iconName"
                ></SvgIcon>
                <span class="menu-item-label">{{ dataContainer.dataInfo.name }}</span>
            </template>
            <MenuItem
                v-for="item in dataContainer.dataInfo.list"
                :key="item.url"
                :dataInfo="item"
            ></MenuItem>
        </el-sub-menu>
    </div>
</template>

<style scoped lang="scss">
.menu-item-container {
    height: fit-content;
    width: 100%;
}
</style>
