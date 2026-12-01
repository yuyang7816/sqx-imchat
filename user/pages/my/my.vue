<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view @click="goNav('/pages/my/userInfo')" class="topInfo-box flex align-center justify-between">
				<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
				<view class="topInfo-box-info">
					<view class="topInfo-box-info-name">
						{{userName?userName:'IM用户'}}
					</view>
					<view class="topInfo-box-info-Ids flex align-center justify-between">
						IMID：{{userId?userId:''}}
						<view class="topInfo-box-info-Ids flex align-center">
							<image style="width: 36rpx;margin-right: 20rpx;border-radius: 0;"
								src="/static/image/my/qrCode.png" mode="widthFix"></image>
							<up-icon name="arrow-right" color="#999999" size="18"></up-icon>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view @click="goNavIsPwd('/package/wallet/wallet')" style="margin-top: 20rpx;"
			class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-l flex align-center">
					<image src="/static/image/my/money.png" mode="widthFix"></image>
					我的钱包
				</view>
				<up-icon name="arrow-right" color="#999999" size="18"></up-icon>
			</view>
		</view>
		<view @click="goNav('/package/friendCircle/friendCircle?byUserId='+userId)"
			class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-l flex align-center">
					<image src="/static/image/my/dongtai.png" mode="widthFix"></image>
					我的动态
				</view>
				<up-icon name="arrow-right" color="#999999" size="18"></up-icon>
			</view>
		</view>
		<view @click="goNav('/package/setting/setting')" class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-l flex align-center">
					<image src="/static/image/my/setting.png" mode="widthFix"></image>
					设置中心
				</view>
				<up-icon name="arrow-right" color="#999999" size="18"></up-icon>
			</view>
		</view>
		<!-- 设置钱包密码组件 -->
		<walletPassWordComponents @passwordSetCompleted="getMyWalletInfo" v-model:showSetPwd="showSetPwd" />
	</view>
</template>

<script setup>
	import walletPassWordComponents from '@/components/walletPassWordComponents/walletPassWordComponents.vue'
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//头像
	const avatar = ref('');
	//id
	const userId = ref('');
	//用户昵称
	const userName = ref('');
	//是否设置了钱包密码
	const isSetMoneyPwd = ref(false);
	//是否显示设置密码组件
	const showSetPwd = ref(false);
	onLoad(option => {

	});
	onShow(() => {
		if (uni.getStorageSync('token')) {
			getUserInfo();
			getMyWalletInfo();
		}
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
	//获取钱包详情
	const getMyWalletInfo = () => {
		proxy.$http.get('/app/wallet/info').then(res => {
			if (res.code == 0) {
				if (res.data.password) {
					isSetMoneyPwd.value = true
				} else {
					isSetMoneyPwd.value = false
				}
			}
		})
	};
	//获取个人信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/base/user/info').then(res => {
			if (res.code == 0 && res.data) {
				userId.value = res.data.userId //userid
				avatar.value = res.data.avatar ? res.data.avatar : ''
				userName.value = res.data.userName ? res.data.userName : ''
			}
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
	//跳转钱需要判断是否设置了钱包密码
	const goNavIsPwd = (url) => {
		if (!isSetMoneyPwd.value) {
			showSetPwd.value = true
			return
		}
		uni.navigateTo({
			url
		})
	}
</script>

<style lang="scss">
	.topInfo {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.topInfo-box {
			width: 686rpx;
			height: 100%;
			padding: 40rpx 0;

			image {
				width: 140rpx;
				height: 140rpx;
				border-radius: 24rpx;
				margin-right: 20rpx;
			}

			.topInfo-box-info {
				width: calc(100% - 160rpx);
			}

			.topInfo-box-info-name {
				color: #283F65;
				font-size: 44rpx;
				font-weight: bold;
			}

			.topInfo-box-info-Ids {
				color: #9BA5B8;
				margin-top: 10rpx;
			}
		}
	}

	.itemBox {
		width: 100%;
		height: 120rpx;
		background-color: #ffffff;

		.itemBox-box {
			width: 686rpx;
			height: 100%;
		}

		.itemBox-box-l {
			color: #283F65;
			font-size: 32rpx;

			image {
				width: 46rpx;
				margin-right: 25rpx;
			}
		}
	}
</style>