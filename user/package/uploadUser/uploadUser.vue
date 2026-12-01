<template>
	<view>
		<view class="title">
			{{pageTitle}}
		</view>
		<view class="nameInp flex align-center justify-center">
			<view class="nameInp-box flex align-center justify-between">
				<up-input :placeholder="placeholder" border="none" v-model="name"></up-input>
				<view @click="clearName" class="nameInp-box-icon">
					<up-icon name="close-circle-fill" color="#9BA5B8" size="28"></up-icon>
				</view>
			</view>
		</view>
		<view class="saveBtn flex align-center justify-center">
			<view @click="submitUserInfo()" class="saveBtn-box flex align-center justify-center">
				保存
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
	const name = ref('');
	const type = ref(-1);
	//输入框提示
	const placeholder = ref('');
	//标题
	const pageTitle = ref('');
	//userId
	onLoad(option => {
		if (option.name) {
			name.value = option.name
		}
		if (option.type) {
			type.value = Number(option.type)
			switch (type.value) {
				case 1: //修改昵称
					uni.setNavigationBarTitle({
						title: '修改昵称'
					})
					placeholder.value = '请输入昵称'
					pageTitle.value = '修改昵称'
					break;
				case 2: //修改个性签名
					uni.setNavigationBarTitle({
						title: '修改个性签名'
					})
					placeholder.value = '请输入个性签名'
					pageTitle.value = '修改个性签名'
					break;
				default:
					break;
			}
		}
	});
	const submitUserInfo = () => {
		if (!name.value) {
			uni.showToast({
				title: '请输入后保存',
				icon: 'none'
			})
			return
		}

		uni.showModal({
			title: '提示',
			content: '确认保存吗？',
			complete: (ret) => {
				if (ret.confirm) {
					let data = {
						userId: uni.getStorageSync('userId')
					}
					if (type.value === 1) {
						data.userName = name.value
					}
					if (type.value === 2) {
						data.signature = name.value
					}
					uni.showLoading({
						title: '保存中...'
					})
					proxy.$http.postJson('/app/base/user/update', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已保存'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						} else {
							uni.hideLoading()
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};
	const clearName = () => {
		name.value = '';
	};
	const leftClick = () => {
		uni.navigateBack()
	};
</script>

<style lang="scss">
	page {
		background-color: #ffffff;
	}

	.topRight {
		background-color: #4286fa;
		border-radius: 8rpx;
		color: #ffffff;
		font-size: 24rpx;
		padding: 12rpx 30rpx;
	}

	.title {
		width: 100%;
		text-align: center;
		color: #283F65;
		font-size: 36rpx;
		font-weight: bold;
		margin-top: 100rpx;
	}

	.nameInp {
		width: 100%;
		height: 140rpx;
		margin-top: 36rpx;

		.nameInp-box {
			width: 660rpx;
			height: 100%;
			background-color: #F6FAFF;
			border-radius: 24rpx;
			padding: 0 20rpx;

			image {
				width: 100rpx;
				height: 100rpx;
				border-radius: 24rpx;
				margin-right: 20rpx;
			}

			.nameInp-box-icon {
				margin-left: 20rpx;
			}
		}
	}

	.saveBtn {
		width: 100%;
		height: auto;
		position: absolute;
		left: 0;
		bottom: 200rpx;

		.saveBtn-box {
			width: 200rpx;
			height: 88rpx;
			background-color: #4286fa;
			color: #ffffff;
			border-radius: 16rpx;
		}

	}
</style>