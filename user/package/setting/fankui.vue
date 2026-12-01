<template>
	<view>
		<view class="contont flex align-center justify-center">
			<view class="contont-box">
				<!-- <view class="contont-box-title">
					反馈原因
				</view>
				<view class="contont-box-inp" style="border-bottom: 1px solid #AAB7CC;">
					<up-input @click="getComplaintReason" readonly placeholder="请选择举报类型" border="none"
						v-model="reason"></up-input>
				</view> -->
				<view class="contont-box-title" style="">
					反馈说明
				</view>
				<view class="contont-box-inp" style="background-color: #F6FAFF;border-radius: 8rpx;">
					<up-textarea height="300rpx" border="none" v-model="instruction"
						placeholder="请描述事情经过，并提供相关举证"></up-textarea>
				</view>
			</view>
		</view>
		<view class="imgs flex align-center justify-center">
			<view class="imgs-box">
				<view class="imgs-box-title">
					上传举证
				</view>
				<view class="imgs-box-list flex align-center justify-between flex-wrap">
					<view v-for="(item,index) in imgList" :key="index"
						class="imgs-box-list-item flex align-center justify-center">
						<image :src="item" mode="aspectFill"></image>
						<view @click="removeImg(index)" class="imgs-box-list-item-close">
							<up-icon name="close-circle-fill" color="red" size="18"></up-icon>
						</view>
					</view>
					<view @click="upLoadAvatar" class="imgs-box-list-item flex align-center justify-center">
						<up-icon name="camera" color="#283F65" size="28"></up-icon>
						<text>添加图片</text>
					</view>
					<view class="imgs-box-list-item flex align-center justify-center" style="height: 0;"></view>
					<view class="imgs-box-list-item flex align-center justify-center" style="height: 0;"></view>
				</view>
			</view>
		</view>
		<view class="saveBtn flex align-center justify-center">
			<view @click="submit" class="saveBtn-box flex align-center justify-center">
				提交
			</view>
		</view>
		<up-action-sheet :closeOnClickOverlay="true" :closeOnClickAction="true" :actions="listSelect" :title="title"
			:show="showSelect" @close="showSelect = false" @select="select"></up-action-sheet>
	</view>
</template>

<script setup>
	import config from '../../common/config';
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const title = ref('举报类型');
	const reason = ref('');
	const showSelect = ref(false);
	//举报原因
	const listSelect = reactive([]);
	const instruction = ref('');
	const imgList = reactive([]);
	const byUserId = ref('');
	//目标类型 1用户 2群组 3、反馈
	const targetType = ref(3);
	//是否正在提交
	const isSubmit = ref(false);
	onLoad(option => {
		// if (option.byUserId) {
		// 	byUserId.value = option.byUserId
		// }
		// if (option.targetType) {
		// 	targetType.value = option.targetType
		// }
	});
	const submit = () => {
		if (isSubmit.value == true) {
			return
		}
		// if (!reason.value) {
		// 	uni.showToast({
		// 		title: '请选择原因',
		// 		icon: 'none'
		// 	})
		// 	return
		// }
		if (!instruction.value) {
			uni.showToast({
				title: '请输入说明',
				icon: 'none'
			})
			return
		}
		let data = {
			userId: uni.getStorageSync('userId'),
			// targetId: byUserId.value,
			targetType: targetType.value,
			// reason: reason.value,
			instruction: instruction.value,
			imgUrl: imgList.join(',')
		}
		uni.showLoading({
			title: '提交中...'
		})
		isSubmit.value = true
		proxy.$http.postJson('/app/complaint/save', data).then(res => {
			if (res.code == 0) {
				isSubmit.value = false;
				uni.hideLoading()
				uni.showToast({
					title: '已提交'
				})
				setTimeout(() => {
					uni.navigateBack();
				}, 1000)
			} else {
				isSubmit.value = false
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//上传图片
	const upLoadAvatar = () => {
		uni.chooseImage({
			count: 1,
			success: (ret) => {
				console.log(ret)
				uni.showLoading({
					title: '上传中...'
				});
				let token = uni.getStorageSync('token');
				uni.uploadFile({
					url: config.APIHOST + '/file/upload', //真实的接口地址
					// url: 'https://im.xianmaxiong.com/sqx_fast/file/upload', //真实的接口地址
					filePath: ret.tempFilePaths[0],
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						uni.hideLoading()
						let url = JSON.parse(uploadFileRes.data);
						imgList.push(url.data.path);
					}
				});
			},
		})
	};
	//举报原因
	const getComplaintReason = () => {
		let data = {
			page: 1,
			limit: 999
		}
		proxy.$http.postJson('/app/complaintReason/page', data).then(res => {
			if (res.code == 0) {
				if (res.data.records.length > 0) {
					let arr = []
					res.data.records.map(item => {
						let obj = {
							name: item.reason
						}
						arr.push(obj)
					})
					listSelect.splice(0, listSelect.length, ...arr)
					showSelect.value = true
				} else {
					uni.showToast({
						title: '暂无可选原因',
						icon: 'none'
					})
				}
			}
		})
	};
	const select = (e) => {
		console.log(e.name)
		reason.value = e.name
	};
	//移除图片
	const removeImg = (index) => {
		imgList.splice(index, 1)
	}
</script>

<style lang="scss">
	:deep(.u-textarea) {
		background-color: transparent !important;
	}

	.contont {
		width: 100%;
		height: auto;
		margin-top: 20rpx;

		.contont-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			padding: 30rpx;
			background-color: #ffffff;
			border-radius: 8rpx;
		}

		.contont-box-title {
			color: #283F65;
			font-size: 28rpx;
			font-weight: bold;
		}

		.contont-box-inp {
			margin-top: 20rpx;
			padding-bottom: 20rpx;
		}
	}

	.imgs {
		width: 100%;
		height: auto;
		margin-top: 30rpx;

		.imgs-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 8rpx;
			padding: 30rpx;
		}

		.imgs-box-title {
			color: #283F65;
			font-size: 28rpx;
			font-weight: bold;
		}

		.imgs-box-list {
			width: 100%;

			.imgs-box-list-item {
				width: 150rpx;
				height: 150rpx;
				margin-top: 20rpx;
				background-color: #F6FAFF;
				border-radius: 8rpx;
				flex-direction: column;
				position: relative;

				text {
					color: #9BA5B8;
					font-size: 20rpx;

				}

				image {
					width: 100%;
					height: 100%;
					border-radius: 8rpx;
				}

				.imgs-box-list-item-close {
					position: absolute;
					top: -10rpx;
					right: -10rpx;
				}
			}
		}
	}

	.saveBtn {
		width: 100%;
		height: 88rpx;
		margin-top: 34rpx;

		.saveBtn-box {
			width: 686rpx;
			height: 100%;
			background-color: #468AFE;
			border-radius: 8rpx;
			color: #FFFFFF;

		}
	}
</style>