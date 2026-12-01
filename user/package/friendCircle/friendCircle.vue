<template>
	<view>
		<up-navbar bgColor="transparent" leftIconColor="#283F65" :safeAreaInsetTop="true" @leftClick="leftClick">
			<template #right>
				<!-- @click="typeShow = true" -->
				<!-- /package/friendCircle/addFriendCircle -->
				<image v-if="userId == byUserId || !byUserId" @click="typeShow = true" class="topRight"
					src="/package/static/friendCircle/addCircle.png" mode="widthFix">
				</image>
			</template>
		</up-navbar>
		<view class="topImg">
			<image src="/package/static/friendCircle/topBgImg.png" mode="aspectFill"></image>
			<view class="topImg-info flex align-center">
				<text>{{userName?userName:'IM用户'}}</text>
				<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
			</view>
		</view>
		<view class="contont">
			<view @click.stop.prevent="item.userId!=userId?goNav('/package/msg/byUserInfo?byUserId='+item.userId):''"
				class="list flex align-center justify-center" v-for="(item,index) in list" :key="index">
				<view class="list-box">
					<view class="list-box-info flex align-center">
						<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"></image>
						<view class="list-box-info-r">
							<view class="list-box-info-r-name">
								{{item.remark?item.remark:item.userName}}
							</view>
							<view class="list-box-info-r-title">
								{{item.createTime}}
							</view>
						</view>
					</view>
					<view class="list-box-contont">
						{{item.content}}
					</view>
					<view class="list-box-img flex flex-wrap">
						<image @click.stop.prevent="prewImgs(ind,item.imgUrlList)"
							:class="item.imgUrlList.length==1?'imgOne':(item.imgUrlList.length==2 || item.imgUrlList.length==4?'imgTwo':'imgThree')"
							v-for="(ite,ind) in item.imgUrlList" :key="ind" :src="ite" mode="aspectFill">
						</image>
						<view class="" style="width: 190rpx;height: 0;">

						</view>
					</view>
					<view class="list-box-tool flex align-center justify-end">
						<view @click.stop.prevent="dianzan(item)" class="list-box-tool-item flex align-center">
							<image src="/package/static/friendCircle/zan.png" mode=""></image>
							{{!item.imPostsLikeDataList || item.imPostsLikeDataList.length==0?'点赞':item.imPostsLikeDataList.length}}
						</view>
						<view @click.stop.prevent="setContentInpRefFous(item)"
							class="list-box-tool-item flex align-center">
							<image src="/package/static/friendCircle/pl.png" mode=""></image>
							评论
						</view>
					</view>
					<view class="list-box-comment"
						v-if="item.imPostsCommentDataList && item.imPostsCommentDataList.length>0">
						<view class="list-box-comment-item" v-for="(ite,ind) in item.imPostsCommentDataList" :key="ind">
							<text>{{ite.userName?ite.userName:'IM用户'}}</text>：
							{{ite.content}}
						</view>
					</view>
				</view>
			</view>
		</view>
		<empty contont="暂无好友圈" v-if="list.length == 0" />
		<!-- 发布选择 -->
		<up-action-sheet @close="closeType" @select="selectType" :actions="typeList" :show="typeShow" cancelText="取消"
			round="16"></up-action-sheet>
		<!-- 评论弹框 -->
		<view v-if="isShowInp" class="inpPlBox flex align-center justify-center">
			<view class="inpPlBox-box flex align-center">
				<view class="inpPlBox-box-l">
					<up-input :focus="isShowInp" @blur="contontBlur" ref="contentInpRef" placeholder="请输入评论内容"
						border="none" v-model="content"></up-input>
				</view>
				<view @touchend.prevent="sendContont" class="inpPlBox-box-r flex align-center justify-center">
					发送
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import config from '@/common/config';
	import empty from '@/components/empty/empty'
	import {
		ref,
		reactive,
		getCurrentInstance,
		nextTick
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const list = reactive([]);
	//是否显示发布类型
	const typeShow = ref(false);
	// {
	// 	name: '拍摄',
	// 	subname: "照片或视频",
	// 	type: 1
	// }, 
	const typeList = ref([{
		name: '从相册选择',
		type: 2
	}]);
	const avatar = ref('');
	const userName = ref('');
	const content = ref('');
	//获取输入框实例
	const contentInpRef = ref(null);
	const isShowInp = ref(false);
	//动态id
	const postsId = ref('');
	//是否是个人动态(如果有userId，那么就是指定人的动态)
	const byUserId = ref('');
	//自己的userId
	const userId = ref(uni.getStorageSync('userId'));
	onLoad(option => {
		if (option.byUserId) { //查看指定人的动态
			byUserId.value = option.byUserId
		}
		getCircleList();
	});
	onShow(() => {
		getUserInfo();
		page.value = 1;
		getCircleList();
	});
	onPullDownRefresh(() => {
		page.value = 1
		getCircleList()
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getCircleList()
		}
	});
	//发送评论
	const sendContont = () => {
		if (!content.value) {
			uni.showToast({
				title: '请输入评论内容',
				icon: 'none'
			})
			return
		}
		let data = {
			userId: uni.getStorageSync('userId'),
			postsId: postsId.value,
			content: content.value
		}
		proxy.$http.postJson('/app/posts/comment', data).then(res => {
			if (res.code == 0) {
				page.value = 1
				getCircleList();
				nextTick(() => {
					isShowInp.value = false
					content.value = ''
				})
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})


	};
	//失去焦点的时候隐藏输入框
	const contontBlur = () => {
		nextTick(() => {
			isShowInp.value = false
		})
	};
	//手动输入框聚焦
	const setContentInpRefFous = (item) => {
		postsId.value = item.id
		isShowInp.value = true
		nextTick(() => {
			contentInpRef.value.doFocus()
		})
	};
	//点赞/取消点赞
	const dianzan = (item) => {
		let data = {
			userId: uni.getStorageSync('userId'),
			postsId: item.id
		}
		proxy.$http.postJson('/app/posts/like', data).then(res => {
			if (res.code == 0) {
				page.value = 1
				getCircleList()
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//获取朋友圈列表
	const getCircleList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		let url = ''
		if (byUserId.value) { //查看指定人的朋友圈
			data.userId = byUserId.value
			url = '/app/posts/userPosts'
		} else { //查看全部的朋友圈
			url = '/app/posts/viewPosts'
		}
		proxy.$http.getT(url, data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.records)
					console.log(list)
				} else {
					list.push(...res.data.records)
				}
			}
		})
	};
	//获取个人信息
	const getUserInfo = () => {
		let data = {
			userId: byUserId.value ? byUserId.value : uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/base/user/getUserInfoById', data).then(res => {
			if (res.code == 0 && res.data) {
				avatar.value = res.data.avatar ? res.data.avatar : ''
				userName.value = res.data.userName ? res.data.userName : ''
			}
		})
	};
	//预览图片
	const prewImgs = (index, list) => {
		uni.previewImage({
			urls: list,
			current: index
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	const selectType = ({
		type
	}) => {
		if (type === 1) { //打开摄像头
			uni.chooseImage({
				count: 1,
				success(res) {

				},
				fail(res) {
					uni.showToast({
						title: '选择失败，请重试',
						icon: 'none'
					})
				}
			})
		} else { //从相册中选择
			uni.chooseImage({
				count: 1,
				sourceType: ['album'],
				success(res) {
					let token = uni.getStorageSync('token');
					uni.uploadFile({
						// url: config.APIHOST + '/file/upload', //真实的接口地址
						url: 'https://im.xianmaxiong.com/sqx_fast/file/upload', //真实的接口地址
						filePath: res.tempFilePaths[0],
						header: {
							token: token
						},
						name: 'file',
						success: uploadFileRes => {
							uni.hideLoading()
							let url = JSON.parse(uploadFileRes.data);
							uni.navigateTo({
								url: '/package/friendCircle/addFriendCircle?type=1&imgs=' +
									JSON.stringify(url.data.path)
							})
						}
					});
				},
				fail(res) {
					uni.showToast({
						title: '选择失败，请重试',
						icon: 'none'
					})
				}
			})
		}
		console.log(type)
	};
	//关闭选择弹窗
	const closeType = () => {
		typeShow.value = false
	};
	const leftClick = () => {
		uni.navigateBack()
	};
</script>

<style lang="scss">
	.topRight {
		width: 40rpx;

	}

	.topImg {
		width: 100%;
		position: relative;

		image {
			width: 100%;
			height: 400rpx;
		}

		.topImg-info {
			position: absolute;
			right: 40rpx;
			bottom: -20rpx;

			text {
				color: #283F65;
				font-size: 38rpx;
				font-weight: bold;
				margin-bottom: 10rpx;
			}

			image {
				width: 130rpx;
				height: 130rpx;
				border-radius: 24rpx;
				margin-left: 30rpx;
			}
		}
	}

	.contont {
		margin-top: 60rpx;
	}

	.imgOne {
		width: 356rpx;
	}

	.imgTwo {
		width: 210rpx;
		height: 210rpx;
	}

	.imgThree {
		width: 195rpx;
		height: 196rpx;
	}

	.list {
		width: 100%;
		height: auto;
		margin-bottom: 20rpx;

		.list-box {
			width: calc(686rpx - 60rpx);
			height: 100%;
			background-color: #ffffff;
			border-radius: 24rpx;
			padding: 30rpx;
		}

		.list-box-info {
			image {
				width: 74rpx;
				height: 74rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}

			.list-box-info-r-name {
				color: #333333;
				font-size: 26rpx;
				font-weight: bold;
			}

			.list-box-info-r-title {
				color: #9BA5B8;
				font-size: 24rpx;
			}
		}

		.list-box-contont {
			color: #333333;
			font-size: 28rpx;
			margin-top: 30rpx;
		}

		.list-box-img {
			margin-top: 28rpx;

			image {
				margin-bottom: 10rpx;
				margin-right: 10rpx;
				border-radius: 16rpx;
			}
		}

		.list-box-tool {
			margin-top: 20rpx;
		}

		.list-box-comment {
			background-color: #f5f5f5;
			padding: 0 10rpx 10rpx 10rpx;
			border-radius: 10rpx;
			font-size: 26rpx;
			margin-top: 20rpx;

			text {
				color: #283F65;
			}

			.list-box-comment-item {
				padding-top: 10rpx;
			}
		}

		.list-box-tool-item {
			color: #333333;
			font-size: 24rpx;
			margin-left: 150rpx;

			image {
				width: 38rpx;
				height: 38rpx;
				margin-right: 4rpx;
			}
		}
	}

	.inpPlBox {
		width: 100%;
		height: auto;
		background-color: #f5f5f5;
		position: fixed;
		left: 0;
		bottom: 0;

		.inpPlBox-box {
			width: 686rpx;
			height: 100%;
			padding: 20rpx 0;
		}

		.inpPlBox-box-l {
			flex: 1;
			background-color: #ffffff;
			padding: 10rpx;
			border-radius: 10rpx;
		}

		.inpPlBox-box-r {
			width: 100rpx;
			height: 62rpx;
			background-color: #4286fa;
			color: #ffffff;
			font-size: 24rpx;
			border-radius: 10rpx;
			margin-left: 20rpx;
		}
	}
</style>