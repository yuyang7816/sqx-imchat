<template>
	<view>
		<view class="paymentBox flex align-center justify-center">
			<view class="paymentBox-box flex align-center justify-center">
				<view class="paymentBox-box-txt">
					二维码付款
				</view>
				<view v-if="money>0" class="paymentBox-box-tips">
					¥{{money}}
				</view>
				<view class="paymentBox-box-qrcode">
					<up-qrcode :size="180" :val="qrCodeCOntont"></up-qrcode>
				</view>
				<view v-if="money==0" @click="goNav('/package/wallet/setMoney')"
					class="paymentBox-box-tool flex align-center">
					<view class="paymentBox-box-tool-txt">
						设置金额
					</view>
				</view>
				<view v-else @click="setNoMoney" class="paymentBox-box-tool flex align-center">
					<view class="paymentBox-box-tool-txt">
						重制金额
					</view>
				</view>
			</view>
		</view>
		<view class="toolMore flex align-center justify-center">
			<view @click="goNav('/package/wallet/getPaymentCode')"
				class="toolMore-box flex align-center justify-between">
				二维码收款
				<up-icon name="arrow-right" color="#283F65" size="20"></up-icon>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	import {
		onShow,
		onLoad
	} from '@dcloudio/uni-app'
	//收款金额
	const money = ref(0);
	const userId = ref(uni.getStorageSync('userId'));
	const qrCodeCOntont = ref('');
	onShow(() => {
		uni.$once('money', data => {
			money.value = Number(data)
		})
		qrCodeCOntont.value = userId.value + '-' + money.value + '-payMoney';
	});
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//重制金额
	const setNoMoney = () => {
		money.value = 0
	};
</script>
<style>
	page {
		background-color: #4689FD;
	}
</style>
<style lang="scss" scoped>
	.paymentBox {
		width: 100%;
		height: auto;
		padding-top: 40rpx;

		.paymentBox-box {
			width: 686rpx;
			height: 610rpx;
			border-radius: 24rpx;
			background-color: #ffffff;
			flex-direction: column;
		}

		.paymentBox-box-txt {
			text-align: center;
			font-size: 32rpx;
			font-weight: 500;
			color: #283F65;
		}

		.paymentBox-box-tips {
			font-size: 36rpx;
			text-align: center;
			margin-top: 24rpx;
			font-weight: 500;
		}

		.paymentBox-box-qrcode {
			margin-top: 35rpx;
		}

		.paymentBox-box-tool {
			margin-top: 32rpx;

			.paymentBox-box-tool-txt {
				color: #283F65;
				font-size: 26rpx;
				font-weight: 500;
			}

			.paymentBox-box-tool-line {
				width: 1px;
				height: 43rpx;
				background-color: #DCDCDC;
				margin: 0 100rpx;
			}
		}
	}

	.toolMore {
		width: 100%;
		margin-top: 20rpx;

		.toolMore-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			padding: 30rpx;
			color: #283F65;
			border-radius: 24rpx;
			font-weight: 500;
		}
	}
</style>