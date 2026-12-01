<template>
	<view>
		<up-navbar bgColor="#F6FAFF" title="个人信息" placeholder :safeAreaInsetTop="true" @leftClick="leftClick">
			<!-- <template #right>
				<view class="topRight">
					保存
				</view>
			</template> -->
		</up-navbar>
		<view @click="upLoadAvatar()" class="avatar flex align-center justify-center">
			<view class="avatar-box flex align-center justify-between">
				<view class="avatar-box-name">
					头像
				</view>
				<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
			</view>
		</view>
		<view @click="goNav('/package/uploadUser/uploadUser?type=1&name='+userName)" style="margin-top: 20rpx;"
			class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-name">
					昵称
				</view>
				<view class="itemBox-box-right flex align-center">
					{{userName?userName:'IM用户'}}
					<view style="margin-left: 10rpx;">
						<up-icon name="arrow-right" color="#4D6181" size="16"></up-icon>
					</view>

				</view>
			</view>
		</view>
		<view class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-name">
					IMID
				</view>
				<view class="itemBox-box-right flex align-center">
					{{userId?userId:''}}
					<!-- <view style="margin-left: 10rpx;">
						<up-icon name="arrow-right" color="#4D6181" size="16"></up-icon>
					</view> -->

				</view>
			</view>
		</view>
		<view @click="goNav('/package/uploadUser/uploadUser?type=2&name='+signature)"
			class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-name">
					个性签名
				</view>
				<view class="itemBox-box-right flex align-center">
					{{signature?signature:'本人暂无个性签名'}}
					<view style="margin-left: 10rpx;">
						<up-icon name="arrow-right" color="#4D6181" size="16"></up-icon>
					</view>

				</view>
			</view>
		</view>
		<view class="itemBox flex align-center justify-center">
			<view @click="goNav('/pages/my/myQrCode')" class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-name">
					二维码名片
				</view>
				<view class="itemBox-box-right flex align-center">
					<image style="width: 36rpx;" src="/static/image/my/qrCode.png" mode="widthFix"></image>
					<view style="margin-left: 10rpx;">
						<up-icon name="arrow-right" color="#4D6181" size="16"></up-icon>
					</view>

				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import config from '../../common/config.js';
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow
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
	//个性签名
	const signature = ref('');
	onLoad(option => {

	});
	onShow(() => {
		getUserInfo();
	});
	//上传/修改头像
	const upLoadAvatar = () => {
		uni.chooseImage({
			success: (ret) => {
				console.log(ret)
				uni.showLoading({
					title: '修改中...'
				});
				let token = uni.getStorageSync('token');
				uni.uploadFile({
					// url: config.APIHOST + '/alioss/upload', //真实的接口地址
					url: 'https://newwap.dzgqb.com/sqx_fast/alioss/upload', //真实的接口地址
					filePath: ret.tempFilePaths[0],
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						let data = {
							userId: userId.value,
							avatar: url.data
						}
						proxy.$http.postJson('/app/base/user/update', data).then(res => {
							if (res.code == 0) {
								uni.hideLoading()
								getUserInfo()
							} else {
								uni.hideLoading()
								uni.showToast({
									title: res.msg,
									icon: 'none'
								})
							}
						})
					}
				});
			},
		})
	};
	//获取个人信息
	const getUserInfo = () => {
		proxy.$http.getT('/app/base/user/info').then(res => {
			if (res.code == 0 && res.data) {
				userId.value = res.data.userId //userid
				avatar.value = res.data.avatar ? res.data.avatar : ''
				userName.value = res.data.userName ? res.data.userName : ''
				signature.value = res.data.signature ? res.data.signature : ''
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
	const leftClick = () => {
		uni.navigateBack()
	};
</script>

<style lang="scss">
	.topRight {
		background-color: #468AFE;
		border-radius: 8rpx;
		color: #ffffff;
		font-size: 24rpx;
		padding: 12rpx 30rpx;
	}

	.avatar {
		width: 100%;
		height: 184rpx;
		background-color: #ffffff;
		margin-top: 20rpx;

		.avatar-box {
			width: 686rpx;
			height: 100rpx;

			image {
				width: 100rpx;
				height: 100rpx;
				border-radius: 24rpx;
			}

			.avatar-box-name {
				color: #283F65;
				font-size: 32rpx;
				font-weight: 500;
			}
		}
	}

	.itemBox {
		width: 100%;
		height: 100rpx;
		background-color: #ffffff;

		.itemBox-box {
			width: 686rpx;
			height: 100%;
		}

		.itemBox-box-name {
			color: #283F65;
			font-size: 28rpx;
			font-weight: 500;
		}

		.itemBox-box-right {
			color: #9BA5B8;
			font-size: 28rpx;
			font-weight: 500rpx;
		}
	}
</style>