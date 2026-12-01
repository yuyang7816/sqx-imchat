<template>
	<view>
		<view class="title flex align-center justify-center">
			<view class="title-box">
				打招呼内容
			</view>
		</view>
		<view class="box flex align-center justify-center">
			<view class="box-box">
				<up-textarea border="none" v-model="message" placeholder="请输入打招呼内容"></up-textarea>
			</view>
		</view>
		<view class="sendBtn flex align-center justify-center">
			<view @click="senVerifyMsg" class="sendBtn-box flex align-center justify-center">
				发送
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
	const byUserId = ref('');
	const message = ref('');
	//是否正在发送中
	const isSend = ref(false);
	onLoad(option => {
		if (option.byUserId) {
			byUserId.value = option.byUserId
		}
	});
	//发送好友消息校验
	const senVerifyMsg = () => {
		if (isSend.value) {
			return
		}
		let data = {
			message: message.value,
			fromUserId: uni.getStorageSync('userId'),
			toUserId: byUserId.value
		}
		isSend.value = true
		proxy.$http.postJson('/app/friendRequest/add', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '已发送'
				})
				isSend.value = false
				setTimeout(() => {
					uni.navigateBack()
				}, 1000)
			} else {
				isSend.value = false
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
		height: auto;
		padding-top: 40rpx;

		.title-box {
			width: 686rpx;
			height: 100%;
			font-size: 32rpx;
			font-weight: bold;
		}
	}

	.box {
		width: 100%;
		height: auto;
		background-color: #ffffff;
		margin-top: 20rpx;

		.box-box {
			width: 686rpx;
			height: 100%;
			// padding: 20rpx 0;
		}
	}

	.sendBtn {
		width: 100%;
		height: auto;
		margin-top: 100rpx;

		.sendBtn-box {
			width: 300rpx;
			height: 88rpx;
			border-radius: 16rpx;
			background-color: #4286fa;
			color: #ffffff;
		}
	}
</style>