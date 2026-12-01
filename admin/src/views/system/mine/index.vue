<script>
/**
 * 个人信息展示
 */
import { defineComponent, reactive, toRef } from 'vue';
import SvgIcon from '@/components/svgIcon/index.vue';
import { userDataStore } from '@/store/user';

export default defineComponent({
    components: {
        SvgIcon,
    },
    setup() {
        let userData = userDataStore();
        const dataContainer = reactive({
            userInfo: toRef(userData, 'userInfo'),
        });
        return {
            dataContainer,
        };
    },
});
</script>

<template>
    <div class="mine-page">
        <div class="nf-page-hero mine-hero">
            <span class="hero-badge">个人中心</span>
            <h2 class="hero-title">个人信息</h2>
            <p class="hero-desc">查看当前登录账号的基本资料，包括昵称、手机、邮箱与所属部门</p>
        </div>

        <div class="nf-table-card mine-info-card">
            <div class="mine-info-head">
                <span class="mine-info-head-title">基本资料</span>
                <router-link class="mine-edit-link" to="/main/mine/info-update">
                    <SvgIcon :style="'width:16px;height:16px;margin-right:4px;'" name="svg:cog-fill.svg"></SvgIcon>
                    编辑资料
                </router-link>
            </div>
            <div class="mine-profile">
                <el-image class="mine-avatar" :src="dataContainer.userInfo.avatar" fit="cover" />
                <div class="mine-info-list">
                    <div class="mine-info-item">
                        <div class="mine-info-label">
                            <SvgIcon
                                :style="'width:16px;height:16px;margin-right:8px;'"
                                name="svg:user-fill.svg"
                            ></SvgIcon>
                            用户名称
                        </div>
                        <div class="mine-info-value">
                            {{ dataContainer.userInfo.nickName }}
                        </div>
                    </div>
                    <div class="mine-info-item">
                        <div class="mine-info-label">
                            <SvgIcon
                                :style="'width:16px;height:16px;margin-right:8px;'"
                                name="svg:laptop.svg"
                            ></SvgIcon>
                            手机号码
                        </div>
                        <div class="mine-info-value">
                            {{ dataContainer.userInfo.mobile }}
                        </div>
                    </div>
                    <div class="mine-info-item">
                        <div class="mine-info-label">
                            <SvgIcon
                                :style="'width:16px;height:16px;margin-right:8px;'"
                                name="svg:commentdots-fill.svg"
                            ></SvgIcon>
                            用户邮件
                        </div>
                        <div class="mine-info-value">
                            {{ dataContainer.userInfo.email }}
                        </div>
                    </div>
                    <div class="mine-info-item">
                        <div class="mine-info-label">
                            <SvgIcon
                                :style="'width:16px;height:16px;margin-right:8px;'"
                                name="svg:compress-alt.svg"
                            ></SvgIcon>
                            所属部门
                        </div>
                        <div class="mine-info-value">
                            {{ dataContainer.userInfo.role }}
                        </div>
                    </div>
                </div>
            </div>
        </div>
    </div>
</template>

<style lang="scss" scoped>
.mine-page {
    width: 100%;
    min-height: 100%;
    padding: var(--nf-space-md, 16px);
    box-sizing: border-box;
    background: var(--nf-page-bg, #f4f6fa);
    overflow-x: hidden;
}

.mine-hero {
    margin-bottom: var(--nf-space-sm, 12px);
}

.mine-info-card {
    margin-bottom: 0;
    max-width: 720px;
}

.mine-info-head {
    display: flex;
    align-items: center;
    justify-content: space-between;
    margin-bottom: var(--nf-space-md, 16px);
    padding-bottom: var(--nf-space-sm, 12px);
    border-bottom: 1px solid var(--nf-border, #e8eaed);
}

.mine-info-head-title {
    font-size: 14px;
    font-weight: 600;
    color: var(--nf-text-primary, #1a1a1a);
}

.mine-edit-link {
    display: inline-flex;
    align-items: center;
    font-size: 13px;
    color: var(--nf-brand, #4286fa);
    text-decoration: none;
    padding: 4px 10px;
    border: 1px solid var(--nf-brand, #4286fa);
    border-radius: var(--nf-radius-sm, 6px);
    background-color: transparent;
    transition: background-color 0.2s, color 0.2s;

    &:hover {
        background-color: var(--nf-brand-lite, #e8f0fe);
        color: var(--nf-brand-deep, #1066f9);
    }
}

.mine-profile {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: var(--nf-space-md, 16px);
}

.mine-avatar {
    width: 120px;
    height: 120px;
    border-radius: 50%;
    border: 3px solid var(--nf-brand-lite, #e8f0fe);
    box-shadow: 0 2px 8px rgba(66, 134, 250, 0.12);
}

.mine-info-list {
    width: 100%;
    border-radius: var(--nf-radius-sm, 6px);
    border: 1px solid var(--nf-border, #e8eaed);
    overflow: hidden;
    background: var(--nf-sidebar-bg-alt, #f7f8fa);
}

.mine-info-item {
    display: flex;
    align-items: center;
    justify-content: space-between;
    padding: var(--nf-space-sm, 12px) var(--nf-space-md, 16px);
    font-size: 14px;
    border-bottom: 1px solid var(--nf-border, #e8eaed);
    background: var(--nf-card-bg, #fff);

    &:last-child {
        border-bottom: none;
    }
}

.mine-info-label {
    display: flex;
    align-items: center;
    color: var(--nf-text-secondary, #606266);
    flex-shrink: 0;
}

.mine-info-value {
    flex: 1;
    text-align: right;
    color: var(--nf-text-primary, #1a1a1a);
    font-weight: 500;
    word-break: break-all;
    margin-left: var(--nf-space-md, 16px);
}
</style>
