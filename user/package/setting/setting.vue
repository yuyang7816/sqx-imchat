<template>
	<view>
		<view class="toolsList flex align-center justify-center">
			<view class="toolsList-box">
				<view @click="goNav('/package/setting/agreement?type=about_us&title=关于我们')"
					class="toolsList-box-item flex align-center justify-between">
					关于我们
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/package/setting/agreement?type=user_agreement&title=用户协议')"
					class="toolsList-box-item flex align-center justify-between">
					用户协议
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/package/setting/agreement?type=privacy_policy&title=隐私政策')"
					class="toolsList-box-item flex align-center justify-between">
					隐私政策
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/package/setting/helpList')"
					class="toolsList-box-item flex align-center justify-between">
					帮助中心
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/package/setting/fankui')"
					class="toolsList-box-item flex align-center justify-between">
					使用反馈
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
				<view @click="goNav('/pages/login/common')"
					class="toolsList-box-item flex align-center justify-between">
					忘记密码
					<up-icon name="arrow-right" color="#333333" size="18"></up-icon>
				</view>
			</view>
		</view>
		<view @click="outLogin" class="outLogin flex align-center justify-center">
			退出登录
		</view>
	</view>
</template>

<script setup>
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//退出登录
	const outLogin = () => {
		uni.showModal({
			title: '提示',
			content: '确认退出登录吗？',
			confirmText: '确认',
			complete(ret) {
				if (ret.confirm) {
					//移除缓存的登录信息
					uni.removeStorageSync('token')
					uni.removeStorageSync('userId')
					uni.removeStorageSync('invitationCode')
					//关闭所有页面跳转到登录页面
					uni.reLaunch({
						url: '/pages/login/login'
					})
				}
			}
		})
	};
</script>

<style lang="scss">
	.toolsList {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.toolsList-box {
			width: 686rpx;
			height: 100%;
		}

		.toolsList-box-item {
			width: 100%;
			padding: 40rpx 0;
		}
	}

	.outLogin {
		width: 100%;
		padding: 30rpx 0;
		background-color: #ffffff;
		margin-top: 20rpx;
	}
</style>