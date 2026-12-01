<template>
	<view>
		<view class="title">
			修改群聊名称
		</view>
		<view class="titles">
			修改群聊名称后，将在群内通知其他成员
		</view>
		<view class="nameInp flex align-center justify-center">
			<view class="nameInp-box flex align-center justify-between">
				<image src="/static/logo.png" mode="aspectFill"></image>
				<up-input placeholder="请输入群聊名称" border="none" v-model="nickName"></up-input>
				<view @click="clearName" class="nameInp-box-icon">
					<up-icon name="close-circle-fill" color="#9BA5B8" size="28"></up-icon>
				</view>
			</view>
		</view>
		<view class="saveBtn flex align-center justify-center">
			<view @click="saveName()" class="saveBtn-box flex align-center justify-center">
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
	const nickName = ref('');
	const clearName = () => {
		nickName.value = '';
	};
	const targetId = ref('');
	onLoad(option => {
		if (option.name) {
			nickName.value = option.name
		}
		if (option.targetId) {
			targetId.value = option.targetId
		}
	});
	const leftClick = () => {
		uni.navigateBack()
	};
	//保存群名称
	const saveName = () => {
		if (!nickName.value) {
			uni.showToast({
				title: '请输入群聊名称',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认修改群聊名称吗？',
			confirmText: '确认修改',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						groupId: targetId.value,
						groupName: nickName.value
					}
					proxy.$http.postJson('/app/group/update', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已修改'
							})
							setTimeout(() => {
								uni.navigateBack()
							}, 1000)
						} else {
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
</script>

<style lang="scss">
	page {
		background-color: #ffffff;
	}

	.topRight {
		background-color: #283F65;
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

	.titles {
		width: 100%;
		text-align: center;
		color: #9BA5B8;
		margin-top: 20rpx;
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