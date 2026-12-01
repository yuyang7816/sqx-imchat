<template>
	<view>
		<up-navbar bgColor="#F6FAFF" :placeholder="true" :leftIcon="leftIcon" :title="title" :safeAreaInsetTop="true"
			@rightClick="rightClick">
			<template #left>
				<image class="topLeftImg" src="/static/image/index/indexTopIcon.png" mode="widthFix"></image>
			</template>
			<template #right>
				<tipPropComponents v-model:showTopRight="showTopRight" />
			</template>
		</up-navbar>
		<view class="search flex align-center justify-center">
			<view @click="goNav('/pages/search/search')" class="search-box flex align-center justify-center">
				<view class="search-box-icon">
					<up-icon name="search" color="#9BA5B8" size="28"></up-icon>
				</view>
				搜索聊天记录
				<!-- <u-search @search="search" @clear="search" bgColor="transparent" inputAlign="left" placeholder="搜索聊天记录"
					:showAction="false" v-model="keyword"></u-search> -->
			</view>
		</view>
		<up-swipe-action>
			<up-swipe-action-item @click="huadong(item)" v-for="(item,index) in msgList" :key="index"
				:options="options">

				<msgListItem :item="item" @click.stop.prevent="goMsg(item)" />
			</up-swipe-action-item>
		</up-swipe-action>

		<empty v-if="msgList.length == 0" contont="暂无联系人" />

	</view>
</template>

<script setup>
	import tipPropComponents from '@/components/tipPropComponents/tipPropComponents.vue'
	import {
		ref,
		reactive,
		getCurrentInstance,
		onMounted
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh,
		onReachBottom,
		onHide
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	import msgListItem from '@/components/msgListItem/msgListItem';
	import empty from '@/components/empty/empty'
	const title = ref('');
	const leftIcon = ref('');
	//消息列表
	const msgList = reactive([]);
	//是否显示右上角操作弹窗
	const showTopRight = ref(false);
	const options = reactive([{
		text: '删除',
		style: {
			backgroundColor: 'red'
		}
	}]);
	const userId = ref(uni.getStorageSync('userId'));
	const keyword = ref('');
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			getMsgList();
		}
	});
	onShow(() => {
		getMsgList();
		// uni.setTabBarBadge({
		// 	index: 0,
		// 	text: '10'
		// })
	});
	onPullDownRefresh(() => {
		getMsgList();
	});
	// onReachBottom(() => {
	// 	if (page.value < pages.value) {
	// 		page.value += 1
	// 		getMsgList()
	// 	}
	// });
	onHide(() => {
		//页面隐藏的时候把右上角弹窗隐藏
		showTopRight.value = false
	});
	//搜索
	const search = () => {

	};
	//获取聊天列表
	const getMsgList = () => {
		proxy.$http.post('/app/history/indexHistoryList').then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				if (res.data.allUnreadNum > 0) {
					uni.setStorageSync('msgCount', res.data.allUnreadNum)
					uni.setTabBarBadge({
						index: 0,
						text: res.data.allUnreadNum + ''
					})
				} else {
					uni.removeStorageSync('msgCount')
					uni.removeTabBarBadge({
						index: 0
					})
				}
				msgList.splice(0, msgList.length, ...res.data.voList)
			}
		})
	};
	//去聊天页
	const goMsg = (item) => {
		// console.log(item)
		if (item.targetType === 1) { //用户
			if (item.senderUserId == userId.value) {
				uni.navigateTo({
					url: '/package/msg/msg?byUserId=' + item.targetId
				})
			} else {
				uni.navigateTo({
					url: '/package/msg/msg?byUserId=' + item.senderUserId
				})
			}

		} else { //群聊
			uni.navigateTo({
				url: '/package/group/msg?targetId=' + item.targetId + '&ownerUserId=' + item.ownerUserId
			})
		}

	};
	//滑动操作(删除聊天记录)
	const huadong = (item) => {
		console.log(item)
		uni.showModal({
			title: '提示',
			content: '删除后，将清空该聊天的消息记录',
			confirmText: '删除',
			confirmColor: 'red',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						userId: item.userId,
						type: item.targetType,
						targetId: item.targetType === 1 ? item.userId : item.targetId
					}
					proxy.$http.postJson('/app/history/clear', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已删除'
							})
							getMsgList()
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
	//点击弹出更多选项弹窗
	const rightClick = () => {
		showTopRight.value = true;
	};
	//跳转
	const goNav = (url) => {
		showTopRight.value = false
		setTimeout(() => {
			uni.navigateTo({
				url
			})
		}, 50)
	};
</script>

<style lang="scss">
	.topLeftImg {
		width: 134rpx;
		padding-left: 10rpx;
	}

	.search {
		width: 100%;
		height: 105rpx;
		background-color: #ffffff;

		.search-box {
			width: 686rpx;
			height: 70rpx;
			background-color: #F6FAFF;
			border-radius: 8rpx;
			color: #9BA5B8;
			font-size: 28rpx;
			font-weight: 500rpx;

		}

		.search-box-icon {
			margin-right: 20rpx;
		}
	}
</style>