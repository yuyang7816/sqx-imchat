<template>
	<view>
		<!-- <view class="groupAvatar flex align-center justify-center">
			<view class="groupAvatar-box flex align-start flex-wrap">
				<image src="/static/logo.png" v-for="(item,index) in avatarList" :key="index" mode="aspectFill"></image>
				<image src="/static/logo.png" v-for="(item,index) in avatarList" :key="index" mode="aspectFill"></image>
			</view>

		</view> -->
		<view class="gropImg flex align-center justify-center">
			<view class="gropImg-box flex flex-wrap justify-between">
				<image v-for="(item,index) in avatarList" :key="index" :src="item?item:'/static/logo.png'"
					mode="aspectFill"></image>
				<view class="" style="width: 32rpx;height: 0;"></view>
			</view>
		</view>
		<view class="groupName">
			群聊：{{name}}
		</view>
		<view class="groupQrCode flex align-center justify-center">
			<up-qrcode @result="resultQrCode" :size="220" :val="qrCode" icon="/static/logo.png"></up-qrcode>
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
	const qrCode = ref('');
	const targetId = ref('');
	const name = ref('');
	const qrCodeUrl = ref('');
	const avatarList = ref([]);
	onLoad(option => {
		if (option.targetId) {
			targetId.value = option.targetId
			qrCode.value = targetId.value + '-getQrCode';
			getGroupInfo()
		}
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
	//获取群聊信息
	const getGroupInfo = () => {
		let data = {
			groupId: targetId.value
		}
		proxy.$http.getT('/app/group/info', data).then(res => {
			if (res.code == 0) {
				name.value = res.data.name
				avatarList.value = res.data.avatarList
			}
		})
	};
</script>

<style lang="scss">
	page {
		background-color: #FFFFFF;
	}

	.gropImg {
		width: 100%;
		padding-top: 100rpx;

		.gropImg-box {
			width: 100rpx;
			height: 100rpx;
			background-color: #cccccc;
			border-radius: 5rpx;
			padding: 5rpx;

			image {
				width: 32rpx;
				height: 32rpx;
			}
		}
	}

	// .groupAvatar {
	// 	width: 100%;
	// 	padding-top: 140rpx;

	// 	.groupAvatar-box {
	// 		width: 100rpx;
	// 		min-height: 100rpx;
	// 		border-radius: 14rpx;
	// 		background-color: #cccccc;
	// 		padding: 5rpx;
	// 		// padding: 5rpx;
	// 	}

	// 	image {
	// 		width: 30rpx;
	// 		height: 30rpx;
	// 	}
	// }

	.groupName {
		width: 100%;
		text-align: center;
		color: #283F65;
		font-size: 32rpx;
		margin-top: 20rpx;
	}

	.groupQrCode {
		width: 100%;
		margin-top: 60rpx;
	}
</style>