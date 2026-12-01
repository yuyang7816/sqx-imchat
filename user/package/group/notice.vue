<template>
	<view>
		<view v-if="ownerUserId == myUserId">
			<view class="boxContont flex align-center justify-center">
				<view class="boxContont-box">
					<view class="boxContont-box-inp">
						<up-textarea border="none" autoHeight style="min-height: 300rpx;" :maxlength="-1"
							v-model="contont" placeholder="请输入公告内容..."></up-textarea>
					</view>
					<!-- 图片 -->

					<view class="boxContont-box-img flex align-center justify-between flex-wrap">
						<view class="boxContont-box-img-item flex align-center justify-center"
							v-for="(item,index) in imgList" :key="index">
							<image :src="item" mode="aspectFill"></image>
							<view @click="removeImg(index)" class="boxContont-box-img-item-close">
								<up-icon name="close-circle" color="red" size="28"></up-icon>
							</view>

						</view>
						<view @click="chooseImage()" class="boxContont-box-img-item flex align-center justify-center">
							<up-icon name="camera" color="#283F65" size="38"></up-icon>
							<view class="boxContont-box-img-item-txt">添加图片</view>
						</view>
						<view class="boxContont-box-img-item flex align-center justify-center"
							style="visibility: 0;height: 0;">
						</view>
					</view>
					<!-- <up-line margin="40rpx 0" color="#F2F2F2"></up-line>
					<view class="boxContont-box-item flex align-center justify-between">
						添加文件
						<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
					</view> -->
				</view>
			</view>
			<!-- 发布按钮 -->
			<view class="sendBtn flex align-center justify-center">
				<view @click="sendNotice" class="sendBtn-box flex align-center justify-center">
					发布公告
				</view>
			</view>
		</view>
		<view v-else>
			<view class="text flex align-center justify-center">
				<view class="text-box">
					{{contont}}
				</view>
			</view>
			<view class="text flex align-center justify-center">
				<view class="text-box flex flex-wrap">
					<image @click="prewImg(index)" v-for="(item,index) in imgList" :key="index" :src="item"
						mode="widthFix">
					</image>
				</view>
			</view>
		</view>
	</view>


</template>

<script setup>
	import config from "/common/config.js"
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
	} = getCurrentInstance();
	//公告内容
	const contont = ref('');
	//公告图片
	const imgList = reactive([]);
	const targetId = ref('');
	//管理员id
	const ownerUserId = ref('');
	//我的id
	const myUserId = ref(uni.getStorageSync('userId'))
	onLoad(option => {
		if (option.targetId) {
			targetId.value = option.targetId
			getGroupInfo();
		}
		if (option.ownerUserId) {
			ownerUserId.value = option.ownerUserId
		}
	});
	const prewImg = (index) => {
		uni.previewImage({
			urls: imgList,
			current: index
		})
	};
	//移除图片
	const removeImg = (index) => {
		imgList.splice(index, 1)
	};
	//上传图片
	const chooseImage = () => {
		uni.chooseImage({
			success: (ret) => {
				let token = uni.getStorageSync('token');
				uni.uploadFile({
					url: config.APIHOST + '/file/upload', //真实的接口地址
					// url: 'https://newwap.dzgqb.com/sqx_fast/alioss/upload', //真实的接口地址
					filePath: ret.tempFilePaths[0],
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						imgList.push(url.data.path)
					}
				});
			},
		})
	};
	//发布群公告
	const sendNotice = () => {
		if (!contont.value && imgList.length == 0) {
			uni.showToast({
				title: '请输入群公告内容',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认发布群公告吗？',
			confirmText: '发布',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						groupId: targetId.value,
						userId: uni.getStorageSync('userId'),
						notice: contont.value,
						noticeImg: imgList.length > 0 ? imgList.join(',') : ''
					}
					proxy.$http.postJson('/app/group/update', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已发布',
								duration: 1000,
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
	//获取群聊信息
	const getGroupInfo = () => {
		let data = {
			groupId: targetId.value
		}
		proxy.$http.getT('/app/group/info', data).then(res => {
			if (res.code == 0) {
				if (res.data.notice) {
					contont.value = res.data.notice
				}
				if (res.data.noticeImg) {
					let imgArr = res.data.noticeImg.split(',')
					console.log(imgArr)
					imgList.splice(0, imgList.length, ...imgArr)
				}
			}
		})
	};
</script>

<style lang="scss">
	.boxContont {
		width: 100%;
		height: auto;
		padding: 36rpx 0;
		background-color: #ffffff;

		.boxContont-box {
			width: 686rpx;
			height: auto;
		}

		.boxContont-box-inp {
			width: 100%;
		}

		.boxContont-box-img {
			width: 100%;

			.boxContont-box-img-item {
				width: 220rpx;
				height: 220rpx;
				border-radius: 16rpx;
				background-color: #F6FAFF;
				margin-top: 16rpx;
				flex-direction: column;
				position: relative;

				image {
					width: 100%;
					height: 100%;
					border-radius: 16rpx;
				}

				.boxContont-box-img-item-close {
					position: absolute;
					right: 0;
					top: 0;
				}
			}

			.boxContont-box-img-item-txt {
				color: #9BA5B8;
				font-size: 24rpx;
			}
		}

		.boxContont-box-item {
			height: 40rpx;
			color: #283F65;
			font-weight: 500;
		}
	}

	.sendBtn {
		width: 100%;
		height: auto;
		margin-top: 200rpx;

		.sendBtn-box {
			width: 686rpx;
			height: 88rpx;
			border-radius: 16rpx;
			background-color: #4286fa;
			color: #ffffff;
		}
	}

	.text {
		width: 100%;
		height: auto;

		.text-box {
			width: 686rpx;
			height: 100%;

			image {
				width: 100%;
			}
		}
	}
</style>