<template>
	<view>
		<view class="paymentBox flex align-center justify-center">
			<view class="paymentBox-box flex align-center justify-center">
				<view class="paymentBox-box-txt">
					二维码收款
				</view>
				<view v-if="money>0" class="paymentBox-box-tips">
					¥{{money}}
				</view>
				<view class="paymentBox-box-qrcode">
					<up-qrcode @result="resultQrCode" :size="180" :val="qrCodeCOntont"></up-qrcode>
				</view>
				<view class="paymentBox-box-tool flex align-center">
					<view v-if="money==0" @click="goNav('/package/wallet/setMoney')" class="paymentBox-box-tool-txt">
						设置金额
					</view>
					<view v-else @click="setNoMoney" class="paymentBox-box-tool-txt">
						重制金额
					</view>
					<view class="paymentBox-box-tool-line"></view>
					<view @click="saveUserImg" class="paymentBox-box-tool-txt">
						保存收款码
					</view>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	import {
		onShow
	} from '@dcloudio/uni-app'
	//首款金额
	const money = ref(0);
	const userId = ref(uni.getStorageSync('userId'));
	const qrCodeCOntont = ref('');
	const qrCodeUrl = ref('');
	onShow(() => {
		uni.$once('money', data => {
			money.value = Number(data)
		})
		qrCodeCOntont.value = userId.value + '-' + money.value + '-payMoney';
	});
	//二维码生成成功的回掉
	const resultQrCode = (event) => {
		// console.log(event)
		qrCodeUrl.value = event
	};
	//保存二维码到本地
	const saveUserImg = () => {
		// #ifdef H5
		uni.showToast({
			title: '请截图保存',
			icon: 'none'
		})
		// #endif
		// #ifndef H5
		uni.downloadFile({
			url: qrCodeUrl.value,
			success: (res) => {
				uni.saveImageToPhotosAlbum({
					filePath: res.tempFilePath,
					success() {
						uni.showToast({
							title: '已保存'
						})
					},
					fail() {
						uni.showToast({
							title: '保存失败',
							icon: 'none'
						})
					}
				})
			}
		})
		// #endif
	};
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
			height: auto;
			padding: 30rpx 0;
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
</style>