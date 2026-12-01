<template>
	<view>
		<up-navbar bgColor="#F6FAFF" placeholder :titleStyle="titleStyle" :leftIcon="leftIcon" :title="title"
			:safeAreaInsetTop="true" @rightClick="rightClick">
			<template #right>
				<tipPropComponents v-model:showTopRight="showTopRight" />
			</template>
		</up-navbar>

		<up-index-list customNavHeight="44" :index-list="indexList">
			<template #header>
				<view class="search flex align-center justify-center">
					<view @click="goNav('/pages/search/search')" class="search-box flex align-center justify-center">
						<view class="search-box-icon">
							<up-icon name="search" color="#9BA5B8" size="28"></up-icon>
						</view>
						搜索聊天记录
						<!-- <up-search :showAction="false" shape="square" inputAlign="left" bgColor="#F6FAFF"
							placeholder="搜索好友" v-model="searchName"></up-search> -->
					</view>
				</view>
				<!-- 新朋友 -->
				<view class="topAdd flex align-center justify-center">
					<view @click="goNav('/package/msg/newFirde')" class="topAdd-box flex align-center justify-between">
						<view class="flex align-center">
							<image src="/static/image/msg/newFriend.png" mode=""></image>
							新朋友
						</view>
						<view class="" style="margin-right: 50rpx;">
							<up-badge type="error" max="99" :value="newFriendNum"></up-badge>
						</view>

					</view>
				</view>
				<!-- 新群聊 -->
				<view class="topAdd flex align-center justify-center">
					<view @click="goNav('/package/msg/crowdList')" class="topAdd-box flex align-center">
						<image src="/static/image/msg/crowd.png" mode=""></image>
						群聊
					</view>
				</view>
			</template>
			<template v-for="(item, index) in userList">
				<!-- #ifdef APP-NVUE -->
				<up-index-anchor v-if="item.length>0" bgColor="#F6FAFF" :text="indexList[index]"></up-index-anchor>
				<!-- #endif -->

				<up-index-item v-if="item.length>0">
					<!-- #ifndef APP-NVUE -->
					<up-index-anchor :isShowBottom="false" bgColor="#F6FAFF" size="16" height="74rpx"
						:text="indexList[index]"></up-index-anchor>
					<!-- #endif -->
					<view @click="goInfo(cell)" class="listItem flex align-center justify-center"
						v-for="(cell, index) in item">
						<view class="listItem-box flex align-center">
							<image :src="cell.avatar?cell.avatar:'/static/logo.png'" mode="aspectFill"></image>
							<text>{{cell.remark?cell.remark:cell.userName}}</text>
						</view>
					</view>
				</up-index-item>
			</template>
			<template #footer>
				<empty v-if="friendSize==0" contont="暂无好友" />
				<view v-if="friendSize>0" class="listBottom">
					共{{friendSize}}位好友
				</view>
			</template>
		</up-index-list>
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import tipPropComponents from '@/components/tipPropComponents/tipPropComponents.vue'
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow,
		onHide,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const leftIcon = ref('');
	const title = ref('通讯录');
	const titleStyle = reactive({
		fontSize: '32rpx',
		fontWeight: 'bold',
		color: '#283F65'
	});
	const searchName = ref('');
	//侧边检索
	const indexList = ref(['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S',
		'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '#'
	]);
	//好友列表
	const userList = reactive([]);
	//是否显示右上角操作弹窗
	const showTopRight = ref(false);
	//获取好友总数量
	const friendSize = ref(0)
	const newFriendNum = ref(Number(uni.getStorageSync('newFriendNum')));
	const timer = ref(null);
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			if (timer.value) {
				clearInterval(timer.value)
				timer.value = null
			} else {
				timer.value = setInterval(() => {
					newFriendNum.value = Number(uni.getStorageSync('newFriendNum'))
				}, 1000)
			}
		} else {
			clearInterval(timer.value)
			timer.value = null
		}

	});
	onShow(() => {
		getMsgList();
	});
	onPullDownRefresh(() => {

	});
	onReachBottom(() => {

	});
	onHide(() => {
		//页面隐藏的时候把右上角弹窗隐藏
		showTopRight.value = false
	});
	//获取好友列表
	const getMsgList = () => {
		proxy.$http.getT('/app/friend/list').then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				let arr = [];
				res.data.friendList.map(item => {
					arr.push(item.userEntityList)
				})
				userList.splice(0, userList.length, ...arr)
				friendSize.value = res.data.friendSize
			}
		})
	};
	//点击弹出更多选项弹窗
	const rightClick = () => {
		showTopRight.value = true;
	};
	//列表跳转详情
	const goInfo = (info) => {
		uni.navigateTo({
			url: '/package/msg/byUserInfo?byUserId=' + info.userId
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
</script>

<style lang="scss">
	.visibleTipsBox {
		opacity: 1;
		visibility: visible;
		// transform: scale(1);
		transition: all 0.5s ease-in-out;
		/* 可选：添加放大效果 */
	}

	.hidenTipsBox {
		/* 初始隐藏状态 */
		opacity: 0;
		visibility: hidden;
		/* 添加过渡动画 */
		transition: all 0.5s ease-in-out;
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
	}

	.topAdd {
		width: 100%;
		height: 140rpx;
		background-color: #ffffff;

		.topAdd-box {
			width: 686rpx;
			height: 100%;
			color: #283F65;
			font-size: 32rpx;
			font-weight: bold;

			image {
				width: 100rpx;
				height: 100rpx;
				border-radius: 50%;
				margin-right: 20rpx;
			}
		}


	}

	.listItem {
		width: 100%;
		height: 140rpx;
		background-color: #ffffff;

		.listItem-box {
			width: 686rpx;
			height: 95rpx;

			image {
				width: 95rpx;
				height: 95rpx;
				border-radius: 50%;
				margin-right: 25rpx;
			}

			text {
				color: #283F65;
				font-size: 32rpx;
				font-weight: bold;
			}
		}
	}

	.listBottom {
		text-align: center;
		padding: 30rpx 0;
		color: #999999;
	}
</style>