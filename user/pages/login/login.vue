<template>
	<view style="height: 100vh;">
		<view class="title">
			手机号登录
		</view>
		<view class="inpItem flex align-center justify-center">
			<view class="inpItem-box flex align-center">
				<text>手机号</text>
				<view class="inpItem-r">
					<up-input :adjustPosition="false" maxlength="11" placeholder="请输入手机号" border="none" v-model="phone"
						type="number"></up-input>
				</view>
			</view>
		</view>
		<view v-if="loginType === 1" class="inpItem flex align-center justify-center">
			<view class="inpItem-box flex align-center">
				<text>验证码</text>
				<view class="inpItem-r flex align-center">
					<up-input :adjustPosition="false" placeholder="请输入验证码" border="none" v-model="code"
						type="number"></up-input>
					<up-code :seconds="seconds" ref="uCodeRef" @change="codeChange"></up-code>
					<view @tap="getCode" class="inpItem-r-code">
						{{tips}}
					</view>
				</view>
			</view>
		</view>
		<view v-if="loginType === 2" class="inpItem flex align-center justify-center">
			<view class="inpItem-box flex align-center">
				<text>密码</text>
				<view class="inpItem-r flex align-center">
					<up-input :adjustPosition="false" placeholder="请输入密码" border="none" v-model="pwd"
						type="password"></up-input>
					<!-- <up-code :seconds="seconds" ref="uCodeRef" @change="codeChange"></up-code>
					<view @tap="getCode" class="inpItem-r-code">
						{{tips}}
					</view> -->
				</view>
			</view>
		</view>
		<view v-if="loginType === 1" class="textTips flex align-center justify-center">
			<view class="textTips-box flex align-center justify-between">
				<view @click="loginType = 2" class="">
					用账号密码登录
				</view>
			</view>
		</view>
		<view v-if="loginType === 2" class="textTips flex align-center justify-center">
			<view class="textTips-box flex align-center justify-between">
				<view @click="loginType = 1" class="">
					用验证码登录
				</view>
				<view @click="goNav('/pages/login/common')" class="">
					忘记密码
				</view>
			</view>
		</view>
		<view class="loginBtn flex align-center justify-center">
			<view class="loginBtn-box">
				<view class="loginBtn-box-tips">
					上述手机号仅用于登录验证
				</view>
				<view @click="loginType===1?loginSubmit():loginPwd()"
					class="loginBtn-box-btn flex align-center justify-center">
					同意并继续
				</view>
				<view @click="goNav('/pages/login/register')" class="loginBtn-box-txt">
					注册账号
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance()
	//手机号
	const phone = ref('');
	//验证码
	const code = ref('');
	const tips = ref('');
	const seconds = ref(60);
	const uCodeRef = ref(null);
	const loginType = ref(1); //1:手机号验证码登录 2:账号密码登录
	const pwd = ref('');
	//账号密码登录
	const loginPwd = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (!validateChinesePhoneNumber(phone.value)) {
			uni.showToast({
				title: '手机号不正确',
				icon: 'none'
			})
			return
		}
		if (!pwd.value) {
			uni.showToast({
				title: '请输入密码',
				icon: 'none'
			})
			return
		}
		let data = {
			phoneNo: phone.value,
			password: pwd.value
		}
		proxy.$http.postJson('/app/base/auth/phonePasswordLogin', data).then(res => {
			if (res.code == 0) {
				uni.setStorageSync('token', res.data.token);
				uni.setStorageSync('userId', res.data.user.userId);
				uni.setStorageSync('invitationCode', res.data.user.invitationCode)
				uni.switchTab({
					url: '/pages/index/index'
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//设置值
	const codeChange = (text) => {
		tips.value = text;
	};
	/**
	 * 校验中国大陆手机号是否合法
	 * @param {string|number} phone 手机号码
	 * @returns {boolean} 是否合法
	 */
	const validateChinesePhoneNumber = (phone) => {
		// 转为字符串并去除首尾空格
		const phoneStr = String(phone).trim();
		// 基础格式校验
		if (!/^1[3-9]\d{9}$/.test(phoneStr)) {
			return false;
		}
		// 精确号段校验（根据2023年最新号段）
		return /^1(?:3\d|4[5-9]|5[0-35-9]|6[2567]|7[0-8]|8\d|9[0-35-9])\d{8}$/.test(phoneStr);
	};
	//获取验证码
	const getCode = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (!validateChinesePhoneNumber(phone.value)) {
			uni.showToast({
				title: '手机号不正确',
				icon: 'none'
			})
			return
		}
		console.log(uCodeRef.value.canGetCode)
		if (uCodeRef.value.canGetCode) {
			// 模拟向后端请求验证码
			uni.showLoading({
				title: '正在获取验证码',
			});
			let data = {
				phone: phone.value,
				bizCode: 'login'
			}
			proxy.$http.postJson('/app/base/verifyCode/sendPhoneCode', data).then(res => {
				if (res.code == 0) {
					uni.hideLoading();
					// 这里此提示会被start()方法中的提示覆盖
					uni.showToast({
						title: '验证码已发送'
					})
					// 通知验证码组件内部开始倒计时
					uCodeRef.value.start();
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
		} else {
			uni.showToast({
				title: '验证码发送频繁',
				icon: 'none'
			})
		}
	};
	//验证码登录
	const loginSubmit = () => {
		if (!phone.value) {
			uni.showToast({
				title: '请输入手机号',
				icon: 'none'
			})
			return
		}
		if (!code.value) {
			uni.showToast({
				title: '请输入验证码',
				icon: 'none'
			})
			return
		}
		let platform = ''
		// #ifdef APP
		platform = 'APP'
		// #endif
		// #ifdef H5
		platform = 'H5'
		// #endif
		// #ifdef MP-WEIXIN
		platform = 'JSAPI小程序'
		// #endif
		let data = {
			phoneNo: phone.value,
			verifyCode: code.value,
			platform: platform,
		}
		proxy.$http.postJson('/app/base/auth/phoneCodeLogin', data).then(res => {
			if (res.code == 0) {
				uni.setStorageSync('token', res.data.token);
				uni.setStorageSync('userId', res.data.user.userId);
				uni.setStorageSync('invitationCode', res.data.user.invitationCode)
				uni.switchTab({
					url: '/pages/index/index'
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
</script>

<style lang="scss">
	.title {
		width: 100%;
		text-align: center;
		font-size: 32rpx;
		padding: 100rpx 0;
	}

	.inpItem {
		width: 100%;
		height: auto;

		.inpItem-box {
			width: 686rpx;
			height: 100%;
			border-bottom: 1px solid #e5e5e5;
			padding: 40rpx 0;

			text {
				width: 150rpx;
			}

			.inpItem-r {
				margin-left: 20rpx;
				flex: 1;
			}

			.inpItem-r-code {
				font-size: 24rpx;
			}
		}
	}

	.textTips {
		width: 100%;
		height: auto;
		margin-top: 40rpx;

		.textTips-box {
			width: 686rpx;
			height: 100%;
			color: #283F65;
		}
	}

	.loginBtn {
		width: 100%;
		height: auto;
		margin-top: 500rpx;

		.loginBtn-box {
			width: 686rpx;
			height: 100%;
		}

		.loginBtn-box-tips {
			color: #999999;
			text-align: center;
			font-size: 24rpx;
		}

		.loginBtn-box-btn {
			width: 340rpx;
			height: 88rpx;
			background-color: #4286FA;
			color: #ffffff;
			border-radius: 14rpx;
			margin: 0 auto;
			margin-top: 30rpx;
		}

		.loginBtn-box-txt {
			color: #283F65;
			font-size: 26rpx;
			margin-top: 60rpx;
			text-align: center;
		}
	}
</style>