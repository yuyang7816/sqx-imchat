<template>
	<view>
		<up-navbar bgColor="#ffffff" :title="title" placeholder :safeAreaInsetTop="true" @leftClick="leftClick">
			<template #right>
				<view class="topRight" @click="submitAdd()">
					发表
				</view>
			</template>
		</up-navbar>
		<!-- 文字输入 -->
		<view class="contont flex align-center justify-center">
			<view class="contont-box">
				<up-textarea v-model="contont" placeholder="请输入内容" border="none" style="min-height: 200rpx;flex: 1;"
					autoHeight maxlength="-1"></up-textarea>
			</view>
		</view>
		<!-- 上传图片 -->
		<view class="upImgs flex align-center justify-center">
			<view class="upImgs-box flex align-center justify-between flex-wrap">
				<view @click="pewImg(index)" class="upImgs-box-item flex align-center justify-center"
					v-for="(item,index) in imgList" :key="index">
					<image :src="item" mode="aspectFill"></image>
				</view>
				<view v-if="imgList.length<9" @click="upLoadAvatar"
					class="upImgs-box-item flex align-center justify-center">
					<up-icon name="plus" color="#999999" size="40"></up-icon>
				</view>
				<view class="upImgs-box-item" style="height: 0; visibility: hidden;"></view>
			</view>
		</view>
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
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const title = ref('');
	//内容
	const contont = ref('');
	//图片
	// const imgList = reactive(['/static/logo.png', '/package/static/friendCircle/topBgImg.png']);
	const imgList = reactive([]);
	onLoad(option => {
		if (option.imgs) {
			if (Number(option.type) === 1) { //图片
				imgList.push(JSON.parse(option.imgs))
			}
		}
	});
	onShow(() => {
		uni.$once('deleteImg', index => {
			console.log(index)
			imgList.splice(index, 1)
		})
	});
	//上传图片
	const upLoadAvatar = () => {
		uni.chooseImage({
			count: 9 - imgList.length,
			success: (ret) => {
				console.log(ret)
				uni.showLoading({
					title: '上传中...'
				});
				let token = uni.getStorageSync('token');
				for (let i = 0; i < ret.tempFilePaths.length; i++) {
					uni.uploadFile({
						// url: config.APIHOST + '/file/upload', //真实的接口地址
						url: 'https://im.xianmaxiong.com/sqx_fast/file/upload', //真实的接口地址
						filePath: ret.tempFilePaths[i],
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
				}
			},
		})
	};
	const submitAdd = () => {
		if (!contont.value) {
			uni.showToast({
				title: '请输入内容',
				icon: 'none'
			})
			return
		}
		let data = {
			userId: uni.getStorageSync('userId'),
			content: contont.value,
			imgUrl: imgList.join(','),
			videoUrl: '',
			privacy: 1
		}
		uni.showLoading({
			title: '发表中...'
		})
		proxy.$http.postJson('/app/posts/add', data).then(res => {
			if (res.code == 0) {
				uni.hideLoading()
				uni.showToast({
					title: '已发表'
				})
				uni.navigateBack()
			} else {
				uni.hideLoading()
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	const leftClick = () => {
		uni.navigateBack()
	};
	const pewImg = (index) => {
		let imgInfo = {
			imgList,
			index
		}
		// console.log(imgInfo)
		uni.navigateTo({
			url: '/package/friendCircle/deleteFriendCircle?imgInfo=' + JSON.stringify(imgInfo)
		})
	};
</script>

<style lang="scss">
	page {
		background-color: #ffffff;
	}

	.topRight {
		background-color: #468AFE;
		border-radius: 8rpx;
		color: #ffffff;
		font-size: 24rpx;
		padding: 12rpx 30rpx;
	}

	.contont {
		width: 100%;
		height: auto;
		padding-top: 40rpx;

		.contont-box {
			width: 686rpx;
			height: 100%;
		}
	}

	.upImgs {
		width: 100%;
		height: auto;
		margin-top: 40rpx;

		.upImgs-box {
			width: 686rpx;
			height: 100%;
		}

		.upImgs-box-item {
			width: 214rpx;
			height: 214rpx;
			background-color: #f5f5f5;
			border-radius: 16rpx;
			margin-bottom: 20rpx;

			image {
				width: 100%;
				height: 100%;
				border-radius: 16rpx;
			}
		}
	}
</style>