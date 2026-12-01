<template>
	<view>
		<view class="contont flex align-center justify-center">
			<view class="contont-box flex align-center justify-center">
				<view class="contont-box-info flex align-center">
					<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
					<view class="contont-box-info-r">
						<view class="contont-box-info-r-name">
							{{userName?userName:'IM用户'}}
						</view>
						<view class="contont-box-info-r-code">
							IMID：{{userId?userId:''}}
						</view>
					</view>
				</view>
				<view class="contont-box-qrCode">
					<up-qrcode @result="resultQrCode" :size="200" :val="qrCode" icon="/static/logo.png"></up-qrcode>
				</view>
				<view class="contont-box-tips">
					扫一扫上面的二维码图案，加我为朋友
				</view>
				<!-- #ifndef H5 -->
				<view class="contont-box-btn" @click="saveUserImg()">
					保存图片
				</view>
				<!-- #endif -->
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//头像
	const avatar = ref('');
	//id
	const userId = ref('');
	//用户昵称
	const userName = ref('')
	const qrCode = ref('');
	const qrCodeUrl = ref('');
	onLoad(option => {
		getUserInfo();
	});
	//二维码生成成功的回掉
	const resultQrCode = (event) => {
		// console.log(event)
		qrCodeUrl.value = event
	};
	//保存二维码到本地
	const saveUserImg = () => {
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
	};
	//获取个人信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/base/user/info').then(res => {
			if (res.code == 0 && res.data) {
				userId.value = res.data.userId //userid
				qrCode.value = encodeURIComponent(userId.value + 'IM用户客户端')
				avatar.value = res.data.avatar ? res.data.avatar : ''
				userName.value = res.data.userName ? res.data.userName : ''
			}
		})
	};
</script>

<style lang="scss">
	page {
		background-color: #ffffff;
	}

	.contont {
		width: 100%;
		height: auto;
		padding-top: 140rpx;

		.contont-box {
			width: 686rpx;
			height: 100%;
			background-color: #F6FAFF;
			border-radius: 24rpx;
			flex-direction: column;
			padding: 64rpx 0;
		}

		.contont-box-info {
			width: calc(100% - 200rpx);

			image {
				width: 100rpx;
				height: 100rpx;
				border-radius: 24rpx;
				margin-right: 20rpx;
			}

			.contont-box-info-r-name {
				color: #283F65;
				font-size: 32rpx;
				font-weight: bold;
			}

			.contont-box-info-r-code {
				color: #9BA5B8;
				font-size: 24rpx;
			}
		}

		.contont-box-qrCode {
			margin-top: 50rpx;

		}

		.contont-box-tips {
			color: #AAB7CC;
			font-size: 24rpx;
			font-weight: 500;
			margin-top: 50rpx;
		}

		.contont-box-btn {
			color: #448AFD;
			font-size: 26rpx;
			margin-top: 55rpx;
		}
	}
</style>