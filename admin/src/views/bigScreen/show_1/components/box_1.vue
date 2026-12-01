<script>
/**
 * 盒子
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

export default defineComponent({
    components: {},
    props: {
        dataInfo: {
            type: Object,
            default: () => {
                return {};
            },
        },
    },
    setup(props) {
        const dataContainer = reactive({
            loading: false,
        });
        watch(
            [toRef(props, 'dataInfo')],
            () => {
                return;
                let dataInfo = props.dataInfo.data || [];
            },
            {
                immediate: true,
            },
        );
        return {
            dataContainer,
        };
    },
});
</script>

<template>
    <div class="box-cp-container">
        <div class="container">
            使用transform进行缩放，使容器宽高保持指定比例，并且可展示全。展示不需要交互大屏的最佳选择。
            <p>
                contain : 被替换的内容将被缩放，以在填充元素的内容框时保持其宽高比。使内容全部可见。
                cover :
                被替换的内容在保持其宽高比的同时填充元素的整个内容框。如果对象的宽高比与内容框不相匹配，该对象将被剪裁以适应内容框。
            </p>
            <a
                class="bs-show1-link"
                href="https://github.com/wurencaideli/dumogu-admin/blob/master/web/src/views/bigScreen/show_1/index.vue"
                target="_blank"
                rel="noopener noreferrer"
            >
                源码地址
            </a>
            <router-link class="bs-show1-link" to="/big-screen/show_1?fit=cover">
                cover缩放模式
            </router-link>
            <router-link class="bs-show1-link" to="/big-screen/show_1?fit=contain">
                contain缩放模式
            </router-link>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.box-cp-container {
    --bs-brand: var(--nf-brand, #4286fa);
    --bs-brand-deep: var(--nf-brand-deep, #1066f9);
    --bs-brand-lite: var(--nf-brand-lite, #e8f0fe);

    width: 100%;
    height: 100%;
    padding: 12px 16px;
    box-sizing: border-box;

    > .container {
        width: 100%;
        height: 100%;
        font-size: 1.125rem;
        color: rgba(255, 255, 255, 0.92);
        padding: 12px 16px;
        box-sizing: border-box;
        border-radius: 8px;
        background: rgba(66, 134, 250, 0.1);
        border: 1px solid rgba(66, 134, 250, 0.32);
        box-shadow: inset 0 1px 0 rgba(66, 134, 250, 0.12);

        > p {
            margin: 8px 0 12px;
            font-size: 0.95rem;
            line-height: 1.5;
            color: rgba(255, 255, 255, 0.78);
        }

        > * {
            margin: 0 12px 0 0;
            line-height: 1.4;
            vertical-align: middle;

            &:last-child {
                margin: 0;
            }
        }
    }

    .bs-show1-link {
        display: inline-block;
        color: var(--bs-brand-lite, #e8f0fe);
        background-color: transparent;
        border: 1px solid var(--bs-brand, #4286fa);
        padding: 4px 12px;
        border-radius: 6px;
        font-size: 0.875rem;
        text-decoration: none;
        transition: background-color 0.2s, border-color 0.2s;

        &:hover {
            background-color: rgba(66, 134, 250, 0.18);
            border-color: var(--bs-brand-deep, #1066f9);
            color: #fff;
        }
    }
}
</style>
