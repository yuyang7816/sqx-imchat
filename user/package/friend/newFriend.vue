<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center">
				<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
				<view class="topInfo-box-r">
					<view class="topInfo-box-r-name">
						{{userName?userName:''}}
					</view>
					<view class="topInfo-box-r-wx">
						IM号:{{byUserId}}
					</view>
				</view>
			</view>
		</view>
		<view class="setItem flex align-center justify-center">
			<view class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					个性签名
				</view>
				<view class="setItem-box-r">
					{{signature?signature:'暂无'}}
				</view>
			</view>
		</view>
		<view class="btnMsg flex align-center justify-center">
			<view @click="goNav('/package/friend/verifyMsg?byUserId='+byUserId)"
				class="btnMsg-box flex align-center justify-center">
				添加到通讯录
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance()
	const byUserId = ref(''); //对方的userid
	const avatar = ref('');
	const userName = ref('');
	const signature = ref('');
	onLoad(option => {
		if (option.byUserId) {
			byUserId.value = option.byUserId
			getByUserInfo()
		}
		// uni.setNavigationBarTitle({
		// 	title: '满目星辰'
		// })
	});
	//对方的用户信息
	const getByUserInfo = () => {
		let data = {
			userId: byUserId.value
		}
		proxy.$http.getT('/app/base/user/getUserInfoById', data).then(res => {
			if (res.code == 0) {
				avatar.value = res.data.avatar ? res.data.avatar : '';
				userName.value = res.data.userName ? res.data.userName : '';
				signature.value = res.data.signature ? res.data.signature : '';
			} else {
				uni.showModal({
					title: '提示',
					content: res.msg,
					showCancel: false,
					complete() {
						uni.navigateBack()
					}
				})
			}
		})
	};
	//聊天
	const goMsg = () => {
		uni.navigateTo({
			url: '/package/msg/msg'
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
</script>

<style lang="scss">
	.topInfo {
		width: 100%;
		height: 218rpx;
		background-color: #ffffff;

		.topInfo-box {
			width: 686rpx;
			height: 150rpx;

			image {
				width: 150rpx;
				height: 150rpx;
				border-radius: 18rpx;
			}

			.topInfo-box-r {
				margin-left: 20rpx;
			}

			.topInfo-box-r-name {
				color: #283F65;
				font-size: 38rpx;
				font-weight: bold;
			}

			.topInfo-box-r-nic {
				color: #4D6181;
				font-size: 26rpx;
				margin-top: 6rpx;
			}

			.topInfo-box-r-wx {
				color: #4D6181;
				font-size: 26rpx;
				margin-top: 6rpx;
			}
		}
	}

	.setItem {
		width: 100%;
		padding: 34rpx 0;
		background-color: #ffffff;

		.setItem-box {
			width: 686rpx;
			height: auto;
		}

		.setItem-box-l {
			color: #283F65;
			font-size: 32rpx;
			font-weight: 500;
		}

		.setItem-box-c {
			width: 500rpx;
			overflow: hidden;

			image {
				width: 110rpx;
				height: 110rpx;
				margin-right: 10rpx;
			}
		}

		.setItem-box-r {
			color: #4D6181;
			font-size: 28rpx;
			max-width: 500rpx;
			text-align: right;
		}
	}

	.btnMsg {
		width: 100%;
		height: 110rpx;
		background-color: #ffffff;
		margin-top: 20rpx;

		.btnMsg-box {
			width: 686rpx;
			color: #283F65;
			font-size: 32rpx;
			font-weight: 500;

			image {
				width: 46rpx;
				margin-right: 14rpx;
			}
		}
	}
</style>