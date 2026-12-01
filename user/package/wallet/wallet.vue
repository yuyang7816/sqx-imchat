<template>
	<view>
		<view class="topInfos flex align-center justify-center">
			<view class="topInfos-box flex align-center justify-center">
				<view class="topInfos-box-title">
					我的资产(元)
				</view>
				<view class="topInfos-box-money">
					<text>¥</text>{{money}}
				</view>
				<view class="topInfos-box-tool flex align-center justify-center">
					<view @click="getMeMoney()" class="topInfos-box-tool-i topInfos-box-tool-is">
						提现
					</view>
					<view @click="goNav('/package/wallet/payMoneyWallet')" class="topInfos-box-tool-i">
						充值
					</view>
				</view>
			</view>
		</view>
		<view class="moreTool flex align-center justify-center">
			<view class="moreTool-box">
				<view @click="showUpPwd = true" class="moreTool-box-item flex align-center justify-between">
					<view class="moreTool-box-item-l flex align-center">
						<image src="/package/static/wallet/zimx.png" mode=""></image>
						重置支付密码
					</view>
					<up-icon name="arrow-right" color="#999999" size="20"></up-icon>
				</view>
				<view @click="goNav('/package/wallet/moneyList')"
					class="moreTool-box-item flex align-center justify-between">
					<view class="moreTool-box-item-l flex align-center">
						<image src="/package/static/wallet/zimx.png" mode=""></image>
						资金明细
					</view>
					<up-icon name="arrow-right" color="#999999" size="20"></up-icon>
				</view>
				<view @click="goNav('/package/wallet/cashList')"
					class="moreTool-box-item flex align-center justify-between">
					<view class="moreTool-box-item-l flex align-center">
						<image src="/package/static/wallet/txjl.png" mode=""></image>
						提现记录
					</view>
					<up-icon name="arrow-right" color="#999999" size="20"></up-icon>
				</view>
				<view @click="showBindAccount(1)" class="moreTool-box-item flex align-center justify-between">
					<view class="moreTool-box-item-l flex align-center">
						<image src="/package/static/wallet/txzh.png" mode=""></image>
						<!-- 提现账号 -->
						支付宝账号
					</view>
					<up-icon name="arrow-right" color="#999999" size="20"></up-icon>
				</view>
				<view @click="showBindAccount(2)" class="moreTool-box-item flex align-center justify-between">
					<view class="moreTool-box-item-l flex align-center">
						<image src="/package/static/wallet/qrCodeAccount.png" mode=""></image>
						<!-- 提现二维码 -->
						微信提现二维码
					</view>
					<up-icon name="arrow-right" color="#999999" size="20"></up-icon>
				</view>
			</view>
		</view>
		<!-- 绑定账户组件 -->
		<bindAccountComp v-model:showAccount="showAccount" :bingAccountInfo="bingAccountInfo" :accountType="accountType"
			@accountSetCompleted="accountSetCompleted" />
		<!-- 重置支付密码 -->
		<walletUpWordComponents v-if="showUpPwd" v-model:showUpPwd="showUpPwd" />
	</view>
</template>

<script setup>
	import bindAccountComp from '@/components/bindAccountComp/bindAccountComp.vue'
	import walletUpWordComponents from '@/components/walletUpWordComponents/walletUpWordComponents.vue'
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app'
	const {
		proxy
	} = getCurrentInstance();
	//我的余额
	const money = ref(0);
	//是否显示绑定账号的弹窗
	const showAccount = ref(false);
	//账户类型 1:支付宝 2:微信
	const accountType = ref(1);
	//账户信息
	const bingAccountList = reactive([]);
	//账户
	const bingAccountInfo = reactive({});
	//是否显示重置密码弹窗
	const showUpPwd = ref(false);
	// onLoad(() => {

	// });
	onShow(() => {
		getMyWalletInfo();
		accountSetCompleted();
	});
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//提现
	const getMeMoney = () => {
		if (money.value <= 0) {
			uni.showToast({
				title: '账户余额不足',
				icon: 'none'
			})
			return
		}
		uni.navigateTo({
			url: '/package/wallet/withdrawal'
		})
	};
	const getMyWalletInfo = () => {
		proxy.$http.get('/app/wallet/info').then(res => {
			if (res.code == 0) {
				if (res.data.money && res.data.money > 0) {
					money.value = res.data.money.toFixed(2)
				} else {
					money.value = 0
				}
			}
		})
	};
	/**
	 * @param type 账户类型 1支付宝 2微信
	 */
	const showBindAccount = (type) => {
		accountType.value = type;
		//判断一下有没有当前类型账户的信息
		let indexs = bingAccountList.findIndex(item => item.type === type)
		if (indexs != -1) {
			Object.keys(bingAccountInfo).forEach(key => delete bingAccountInfo[key])
			Object.assign(bingAccountInfo, bingAccountList[indexs])
		} else {
			Object.keys(bingAccountInfo).forEach(key => delete bingAccountInfo[key])

		}
		showAccount.value = true
	};
	//获取一下当前提现账户
	const accountSetCompleted = () => {
		proxy.$http.postJson('/app/withdrawalAccount/page', {}).then(res => {
			if (res.code == 0) {
				if (res.data.records.length > 0) {
					bingAccountList.splice(0, bingAccountList.length, ...res.data.records)
				}
			}
		})
	};
</script>

<style lang="scss" scoped>
	page {
		background-color: #F6FAFF;
	}

	.topInfos {
		width: 100%;
		height: auto;
		padding: 30rpx 0;
		// background: linear-gradient(to bottom, #448AFD 0%, #F6FAFF 80%);

		.topInfos-box {
			width: 686rpx;
			height: 360rpx;
			background-color: #448AFD;
			border-radius: 24rpx;
			flex-direction: column;
			color: #ffffff;
		}

		.topInfos-box-title {
			text-align: center;
			font-size: 30rpx;
			font-weight: 500;
		}

		.topInfos-box-money {
			font-size: 80rpx;
			font-weight: 500;

			text {
				font-size: 60rpx;
				margin-right: 4rpx;
			}
		}

		.topInfos-box-tool {
			margin-top: 20rpx;

			.topInfos-box-tool-is {
				background-color: #E6F0FF !important;
				color: #448AFD !important;
			}

			.topInfos-box-tool-i {
				width: 160rpx;
				height: 70rpx;
				background-color: #448AFD;
				color: #ffffff;
				border-radius: 35rpx;
				display: flex;
				align-items: center;
				justify-content: center;
				font-size: 32rpx;
				border: 1px solid #448AFD;
			}

			.topInfos-box-tool-i:nth-of-type(1) {
				margin-right: 10rpx;
			}

			.topInfos-box-tool-i:nth-of-type(2) {
				margin-left: 10rpx;
				border: 1px solid #ffffff;
			}
		}
	}

	.moreTool {
		width: 100%;
		height: auto;
		// margin-top: 40rpx;

		.moreTool-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 40rpx 30rpx 0 30rpx;
			background-color: #ffffff;
			border-radius: 24rpx;

			.moreTool-box-item:nth-last-of-type(2) {
				// margin: 70rpx 0;
			}

			.moreTool-box-item-l {
				color: #333333;
				font-size: 32rpx;
				margin-bottom: 40rpx;

				image {
					width: 48rpx;
					height: 48rpx;
					border-radius: 50%;
					margin-right: 20rpx;
				}
			}
		}
	}
</style>