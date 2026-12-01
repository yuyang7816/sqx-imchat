<template>
    <div class="login-page">
        <div class="login-bg">
            <div class="login-bg__orb login-bg__orb--1"></div>
            <div class="login-bg__orb login-bg__orb--2"></div>
            <div class="login-bg__orb login-bg__orb--3"></div>
            <div class="login-bg__grid"></div>
            <div class="login-bg__dots"></div>
            <div class="login-bg__ring login-bg__ring--1"></div>
            <div class="login-bg__ring login-bg__ring--2"></div>
            <div class="login-bg__wave"></div>
        </div>

        <div class="login-card">
            <aside class="login-brand">
                <div class="login-brand__inner">
                    <div class="login-brand__logo-wrap">
                        <img class="login-brand__logo" :src="dataContainer.img.logo" alt="logo" />
                    </div>
                    <p class="login-brand__badge">MI 即时通讯</p>
                    <h1 class="login-brand__title">消息运营管理中台</h1>
                    <p class="login-brand__desc">
                        会话监控、用户管理、权限协同与消息治理，统一在一个工作台完成。
                    </p>
                    <ul class="login-brand__features">
                        <li>
                            <el-icon><Monitor /></el-icon>
                            <span>实时会话监控</span>
                        </li>
                        <li>
                            <el-icon><ChatDotRound /></el-icon>
                            <span>消息审核治理</span>
                        </li>
                        <li>
                            <el-icon><Connection /></el-icon>
                            <span>组织权限协同</span>
                        </li>
                    </ul>
                </div>
            </aside>

            <section class="login-form-panel">
                <div class="login-form-panel__head">
                    <img class="login-form-panel__logo-mobile" :src="dataContainer.img.logo" alt="logo" />
                    <h2 class="login-form-panel__title">欢迎登录</h2>
                    <p class="login-form-panel__subtitle">{{ dataContainer.name || 'MI 即时通讯管理后台' }}</p>
                </div>

                <el-form class="login-form" :model="dataContainer.form" @submit.prevent="onLogin">
                    <div class="form-field">
                        <label class="form-field__label">账号</label>
                        <el-input
                            v-model="dataContainer.form.username"
                            clearable
                            placeholder="请输入账号"
                            size="large"
                            @keyup.enter="onLogin"
                            @input="
                                () => {
                                    toTrim(dataContainer.form, 'username');
                                    palindrome(dataContainer.form, 'username');
                                }
                            "
                        >
                            <template #prefix>
                                <el-icon><User /></el-icon>
                            </template>
                        </el-input>
                    </div>

                    <div class="form-field">
                        <label class="form-field__label">密码</label>
                        <el-input
                            v-model="dataContainer.form.password"
                            type="password"
                            clearable
                            show-password
                            placeholder="请输入密码"
                            size="large"
                            @keyup.enter="onLogin"
                            @input="
                                () => {
                                    toTrim(dataContainer.form, 'password');
                                }
                            "
                        >
                            <template #prefix>
                                <el-icon><Lock /></el-icon>
                            </template>
                        </el-input>
                    </div>

                    <div class="form-field">
                        <label class="form-field__label">图形验证码</label>
                        <div class="captcha-group">
                            <el-input
                                v-model="dataContainer.form.captcha"
                                clearable
                                placeholder="请输入验证码"
                                size="large"
                                maxlength="6"
                                class="captcha-group__input"
                                @keyup.enter="onLogin"
                            >
                                <template #prefix>
                                    <el-icon><Key /></el-icon>
                                </template>
                            </el-input>
                            <button
                                type="button"
                                class="captcha-group__image-wrap"
                                title="点击刷新验证码"
                                @click="captchaImgS"
                            >
                                <img
                                    class="captcha-group__image"
                                    :src="dataContainer.img.img_3"
                                    alt="图形验证码"
                                />
                            </button>
                        </div>
                        <p class="captcha-group__tip">看不清？点击图片刷新验证码</p>
                    </div>

                    <el-button
                        v-if="!dataContainer.form.idU"
                        class="login-submit nf-login-submit"
                        type="primary"
                        size="large"
                        native-type="submit"
                        :loading="dataContainer.loading"
                        @click="onLogin"
                    >
                        <span>进入后台</span>
                        <el-icon><ArrowRight /></el-icon>
                    </el-button>
                </el-form>
            </section>
        </div>
    </div>
</template>

<script>
/**
 * 登录页面
 */
import { defineComponent, reactive, getCurrentInstance } from 'vue';
import publicApi from '@/http/public.js';
import userApi from '@/http/user.js';
import http from '@/http/request.js';
import { messageSuccess, messageError } from '@/action/messagePrompt';
import { useRoute, useRouter } from 'vue-router';
import { throttleFn_1 as throttleFn } from '@/common/debounceAndThrottle';
import { verifiedData } from '@/common/verifiedTools';
import { ArrowRight, ChatDotRound, Connection, Key, Lock, Monitor, User } from '@element-plus/icons-vue';
import { userDataStore } from '@/store/user';
import img_3 from '@/assets/login-imgs/code.svg';
import logoImg from '@/assets/logo.png';

export default defineComponent({
    name: 'LoginView',
    components: {
        ArrowRight,
        ChatDotRound,
        Connection,
        Key,
        Lock,
        Monitor,
        User,
        getCurrentInstance,
    },
    setup() {
        const proxy = getCurrentInstance();
        const userData = userDataStore();
        const router = useRouter();
        const route = useRoute();
        const dataContainer = reactive({
            name: import.meta.env.VITE_APP_name,
            form: {
                username: '',
                password: '',
                captcha: '',
                uuid: '',
            },
            loading: false,
            captchaSvg: '',
            captchaId: '',
            loading_1: false,
            img: {
                img_3,
                logo: logoImg,
            },
        });

        function validBase(data) {
            const failData = verifiedData(data, {
                username: {
                    label: '',
                    validate(value, option) {
                        let label = 'username:账号';
                        if (!value && value !== 0) {
                            option.label = label + ' 不能为空';
                            return false;
                        }
                        return true;
                    },
                },
                password: {
                    label: '',
                    validate(value, option) {
                        let label = 'password:密码';
                        if (!value && value !== 0) {
                            option.label = label + ' 不能为空';
                            return false;
                        }
                        return true;
                    },
                },
                captcha: {
                    label: '',
                    validate(value, option) {
                        let label = 'captcha:验证码';
                        if (!value && value !== 0) {
                            option.label = label + ' 不能为空';
                            return false;
                        }
                        return true;
                    },
                },
            });
            return failData;
        }

        const getCaptcha = throttleFn(function () {
            if (dataContainer.loading_1) return;
            dataContainer.loading_1 = true;
            publicApi
                .getCaptcha()
                .then((res) => {
                    const data = res.data || {};
                    dataContainer.captchaId = data.id;
                    dataContainer.captchaSvg = data.svg;
                    dataContainer.form.captcha = '';
                })
                .catch(() => {
                    messageError('验证码获取失败');
                })
                .finally(() => {
                    dataContainer.loading_1 = false;
                });
        }, 700);
        getCaptcha();

        const onLogin = throttleFn(function (otherParmas) {
            try {
                if (dataContainer.loading) return;
                const verifiedDataResult = validBase(dataContainer.form);
                if (verifiedDataResult) {
                    messageError('参数错误！' + verifiedDataResult[0].label);
                    return;
                }
                dataContainer.loading = true;
                const params = {
                    ...dataContainer.form,
                    ...otherParmas,
                };
                params.captchaId = dataContainer.captchaId;
                http
                    .post('sys/login', dataContainer.form, {
                        headers: {
                            'Content-Type': 'application/json',
                        },
                    })
                    .then((res) => {
                        if (res.code == 0) {
                            localStorage.setItem('token', res.data.token);
                            userData.setUserInfo({
                                token: res.data.token || '',
                            });
                            messageSuccess('登录成功');
                            dataContainer.loading = false;
                            router.push({
                                path: '/home',
                            });
                            userStore();
                        } else {
                            dataContainer.loading = false;
                            messageError('登录失败：' + res.msg);
                            captchaImgS();
                        }
                    });
            } catch {
                dataContainer.loading = false;
            }
        }, 700);

        function toTrim(data, p) {
            let str = data[p];
            str = (str || '').replace(/^\s+|\s+$/g, '');
            data[p] = str;
        }

        function palindrome(data, p) {
            let str = data[p];
            str = (str || '').replace(
                /[`:~!#$%^&*() \+ =<>?"{}|, \/ ;' \\ [ \] ~！#￥%……&*（） \+ ={}|《》？：“”【】、；‘’，。、]/g,
                '',
            );
            data[p] = str;
        }

        function userStore() {
            http.get('sys/user/info', {}).then((res) => {
                console.log(res);
            });
        }

        function captchaImgS() {
            const uuid = userApi.getUUID();
            dataContainer.form.uuid = uuid;
            const baseApiURL = (import.meta.env.VITE_APP_baseApiURL || '').replace(/\/+$/, '');
            dataContainer.img.img_3 =
                baseApiURL + '/captcha.jpg?uuid=' + dataContainer.form.uuid + '&t=' + Date.now();
        }

        captchaImgS();

        return {
            dataContainer,
            onLogin,
            getCaptcha,
            toTrim,
            palindrome,
            captchaImgS,
        };
    },
});
</script>

<style lang="scss" scoped>
.login-page {
    position: relative;
    min-height: 100vh;
    min-height: 100dvh;
    display: flex;
    align-items: center;
    justify-content: center;
    padding: 24px 16px;
    box-sizing: border-box;
    background:
        radial-gradient(ellipse 60% 45% at 8% 12%, rgba(66, 134, 250, 0.18), transparent 60%),
        radial-gradient(ellipse 50% 40% at 92% 88%, rgba(16, 102, 249, 0.16), transparent 60%),
        radial-gradient(ellipse 40% 30% at 85% 15%, rgba(126, 172, 252, 0.14), transparent 55%),
        linear-gradient(160deg, #b9c6da 0%, #c4cfe1 42%, #aebdd4 100%);
    overflow-x: hidden;
}

.login-bg {
    position: fixed;
    inset: 0;
    pointer-events: none;
    overflow: hidden;
    z-index: 0;

    &__orb {
        position: absolute;
        border-radius: 50%;
        filter: blur(72px);
    }

    &__orb--1 {
        width: 520px;
        height: 520px;
        top: -180px;
        right: -120px;
        background: rgba(66, 134, 250, 0.22);
        opacity: 0.8;
    }

    &__orb--2 {
        width: 440px;
        height: 440px;
        bottom: -140px;
        left: -100px;
        background: rgba(16, 102, 249, 0.18);
        opacity: 0.8;
    }

    &__orb--3 {
        width: 300px;
        height: 300px;
        top: 42%;
        left: 46%;
        background: rgba(126, 172, 252, 0.16);
        opacity: 0.7;
    }

    &__grid {
        position: absolute;
        inset: 0;
        background-image:
            linear-gradient(rgba(16, 60, 130, 0.1) 1px, transparent 1px),
            linear-gradient(90deg, rgba(16, 60, 130, 0.1) 1px, transparent 1px);
        background-size: 36px 36px;
        mask-image: linear-gradient(135deg, black 0%, transparent 55%);
        opacity: 0.6;
    }

    &__dots {
        position: absolute;
        right: 6%;
        bottom: 12%;
        width: 220px;
        height: 140px;
        background-image: radial-gradient(rgba(16, 60, 130, 0.3) 2px, transparent 2px);
        background-size: 22px 22px;
        opacity: 0.6;
    }

    &__ring {
        position: absolute;
        border-radius: 50%;
        border: 1px solid rgba(16, 60, 130, 0.24);

        &::after {
            content: '';
            position: absolute;
            inset: 12%;
            border-radius: 50%;
            border: 1px dashed rgba(16, 60, 130, 0.2);
        }
    }

    &__ring--1 {
        width: 340px;
        height: 340px;
        top: -120px;
        left: -100px;
    }

    &__ring--2 {
        width: 240px;
        height: 240px;
        right: 10%;
        top: 18%;
        border-style: dashed;
    }

    &__wave {
        position: absolute;
        left: 0;
        right: 0;
        bottom: 0;
        height: 180px;
        background:
            radial-gradient(ellipse 55% 100% at 20% 110%, rgba(16, 102, 249, 0.14), transparent 70%),
            radial-gradient(ellipse 55% 100% at 80% 115%, rgba(16, 60, 130, 0.12), transparent 70%);
    }
}

.login-card {
    position: relative;
    z-index: 1;
    display: grid;
    grid-template-columns: minmax(0, 1.05fr) minmax(340px, 420px);
    width: 100%;
    max-width: 1080px;
    min-height: 620px;
    background: rgba(255, 255, 255, 0.55);
    border: 1px solid rgba(255, 255, 255, 0.78);
    border-radius: 22px;
    box-shadow:
        0 28px 70px rgba(66, 134, 250, 0.1),
        inset 0 1px 0 rgba(255, 255, 255, 0.72);
    overflow: hidden;
    backdrop-filter: blur(14px);
}

.login-brand {
    position: relative;
    padding: 48px 40px;
    background:
        radial-gradient(circle at 18% 10%, rgba(126, 172, 252, 0.18), transparent 32%),
        radial-gradient(circle at 88% 92%, rgba(66, 134, 250, 0.12), transparent 36%),
        linear-gradient(
            158deg,
            #082a7c 0%,
            #0d3fa8 46%,
            #062366 100%
        );
    color: #fff;
    display: flex;
    align-items: stretch;

    &::before {
        content: '';
        position: absolute;
        inset: 0;
        background:
            radial-gradient(rgba(255, 255, 255, 0.14) 1px, transparent 1px),
            linear-gradient(120deg, rgba(255, 255, 255, 0.05) 0%, transparent 46%);
        background-size: 24px 24px, 100% 100%;
        mask-image: linear-gradient(160deg, rgba(0, 0, 0, 0.5), transparent 62%);
        pointer-events: none;
    }

    &::after {
        content: '';
        position: absolute;
        right: -80px;
        bottom: -80px;
        width: 260px;
        height: 260px;
        border-radius: 50%;
        border: 1px solid rgba(255, 255, 255, 0.14);
        box-shadow: inset 0 0 0 20px rgba(255, 255, 255, 0.03), inset 0 0 0 60px rgba(255, 255, 255, 0.02);
        pointer-events: none;
    }

    &__inner {
        position: relative;
        z-index: 1;
        display: flex;
        flex-direction: column;
        justify-content: center;
        max-width: 420px;
    }

    &__logo-wrap {
        width: 56px;
        height: 56px;
        border-radius: 16px;
        background: rgba(255, 255, 255, 0.92);
        display: grid;
        place-items: center;
        margin-bottom: 24px;
        box-shadow: 0 10px 28px rgba(16, 102, 249, 0.22);
    }

    &__logo {
        width: 40px;
        height: 40px;
        object-fit: contain;
    }

    &__badge {
        display: inline-flex;
        align-items: center;
        width: fit-content;
        margin: 0 0 16px;
        padding: 6px 12px;
        border-radius: 999px;
        background: rgba(255, 255, 255, 0.1);
        border: 1px solid rgba(255, 255, 255, 0.16);
        font-size: 13px;
        font-weight: 600;
        color: rgba(255, 255, 255, 0.88);
    }

    &__title {
        margin: 0;
        font-size: clamp(28px, 4vw, 40px);
        line-height: 1.15;
        font-weight: 700;
        letter-spacing: -0.02em;
        color: rgba(255, 255, 255, 0.96);
    }

    &__desc {
        margin: 16px 0 0;
        font-size: 15px;
        line-height: 1.75;
        color: rgba(255, 255, 255, 0.78);
    }

    &__features {
        list-style: none;
        margin: 32px 0 0;
        padding: 0;
        display: flex;
        flex-direction: column;
        gap: 12px;

        li {
            display: flex;
            align-items: center;
            gap: 10px;
            min-height: 44px;
            padding: 0 14px;
            border-radius: 12px;
            background: rgba(255, 255, 255, 0.06);
            border: 1px solid rgba(255, 255, 255, 0.1);
            font-size: 14px;
            color: rgba(255, 255, 255, 0.86);

            .el-icon {
                font-size: 18px;
                color: rgba(255, 255, 255, 0.72);
            }
        }
    }
}

.login-form-panel {
    position: relative;
    display: flex;
    flex-direction: column;
    justify-content: center;
    padding: 48px 40px;
    background:
        radial-gradient(circle at 100% 0%, rgba(66, 134, 250, 0.08), transparent 38%),
        linear-gradient(180deg, var(--nf-card-bg, #fff) 0%, var(--nf-brand-lite, #e8f0fe) 100%);

    &::before {
        content: '';
        position: absolute;
        top: 0;
        left: 0;
        right: 0;
        height: 1px;
        background: linear-gradient(90deg, transparent, rgba(255, 255, 255, 0.85), transparent);
    }

    &__head {
        position: relative;
        z-index: 1;
        margin-bottom: 28px;
    }

    &__logo-mobile {
        display: none;
        width: 44px;
        height: 44px;
        object-fit: contain;
        margin-bottom: 12px;
    }

    &__title {
        margin: 0;
        font-size: 28px;
        font-weight: 700;
        color: var(--nf-text-primary, #1a2433);
        line-height: 1.2;
    }

    &__subtitle {
        margin: 8px 0 0;
        font-size: 14px;
        color: var(--nf-text-secondary, #909399);
        line-height: 1.6;
    }
}

.login-form {
    position: relative;
    z-index: 1;
    display: flex;
    flex-direction: column;
    gap: 4px;
}

.form-field {
    margin-bottom: 12px;

    &__label {
        display: block;
        margin-bottom: 8px;
        font-size: 13px;
        font-weight: 600;
        color: var(--nf-text-regular, #303133);
    }
}

.captcha-group {
    display: flex;
    align-items: stretch;
    gap: 12px;

    &__input {
        flex: 1;
        min-width: 0;
    }

    &__image-wrap {
        flex-shrink: 0;
        width: 132px;
        height: 48px;
        padding: 0;
        border: 1px solid rgba(66, 134, 250, 0.16);
        border-radius: 10px;
        background: var(--nf-card-bg, #fff);
        cursor: pointer;
        overflow: hidden;
        display: flex;
        align-items: center;
        justify-content: center;
        transition: border-color 0.2s, box-shadow 0.2s;

        &:hover {
            border-color: var(--nf-brand, #4286fa);
            box-shadow: 0 0 0 3px rgba(66, 134, 250, 0.12);
        }
    }

    &__image {
        display: block;
        width: 100%;
        height: 100%;
        object-fit: contain;
        object-position: center;
    }

    &__tip {
        margin: 8px 0 0;
        font-size: 12px;
        color: var(--nf-text-secondary, #909399);
    }
}

.login-submit {
    width: 100%;
    height: 48px;
    margin-top: 8px;
    border: none;
    border-radius: 10px;
    font-size: 15px;
    font-weight: 600;
    background: linear-gradient(
        180deg,
        var(--nf-brand, #4286fa) 0%,
        var(--nf-brand-deep, #1066f9) 100%
    ) !important;
    border-color: var(--nf-brand-deep, #1066f9) !important;
    box-shadow: 0 10px 22px rgba(66, 134, 250, 0.22);

    span {
        margin-right: 8px;
    }
}

:deep(.el-input) {
    .el-input__wrapper {
        min-height: 48px;
        border-radius: 10px;
        background: rgba(255, 255, 255, 0.88);
        box-shadow: 0 0 0 1px rgba(66, 134, 250, 0.12) inset;
        padding: 0 14px;
    }

    .el-input__wrapper.is-focus {
        box-shadow: 0 0 0 2px var(--nf-brand-lite, #e8f0fe), 0 0 0 1px var(--nf-brand, #4286fa) inset;
        background: var(--nf-card-bg, #fff);
    }

    .el-input__prefix-inner .el-icon {
        font-size: 16px;
        color: var(--nf-text-secondary, #909399);
    }

    .el-input__inner {
        font-size: 14px;
        color: var(--nf-text-primary, #1a2433);
    }
}

:deep(.login-submit:hover),
:deep(.login-submit:focus-visible) {
    background: linear-gradient(180deg, #5a94fb 0%, var(--nf-brand-deep, #1066f9) 100%) !important;
    border-color: var(--nf-brand-deep, #1066f9) !important;
}

@media (max-width: 960px) {
    .login-card {
        grid-template-columns: 1fr;
        max-width: 480px;
        min-height: auto;
    }

    .login-brand {
        display: none;
    }

    .login-form-panel {
        padding: 36px 28px 32px;
    }

    .login-form-panel__logo-mobile {
        display: block;
    }
}

@media (max-width: 480px) {
    .login-page {
        padding: 12px;
        align-items: flex-start;
        padding-top: max(12px, env(safe-area-inset-top));
    }

    .login-bg__ring,
    .login-bg__dots {
        display: none;
    }

    .login-bg__orb--3 {
        left: 30%;
    }

    .login-card {
        border-radius: 16px;
    }

    .login-form-panel {
        padding: 28px 20px 24px;
    }

    .login-form-panel__title {
        font-size: 24px;
    }

    .captcha-group {
        gap: 8px;
    }

    .captcha-group__image-wrap {
        width: 110px;
        height: 46px;
    }

    .captcha-group__image {
        max-width: 100%;
        max-height: 100%;
    }
}
</style>
