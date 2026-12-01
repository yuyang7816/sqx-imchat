<template>
	<view>
		<view class="search flex align-center justify-center">
			<view class="search-box flex align-center justify-center">
				<up-search :showAction="false" shape="square" inputAlign="left" bgColor="#F6FAFF" placeholder="搜索好友"
					v-model="searchName" @clear="cleanSearch" @search="search"></up-search>
			</view>
		</view>
		<view class="recordList flex align-center justify-center">
			<view class="recordList-box">
				<view class="recordList-scroll-items" v-for="(item,index) in msgList" :key="index">
					<view class="recordList-scroll-time">
						{{item.createTime}}
					</view>
					<!-- 对方的消息 -->
					<view class="recordList-scroll-item flex align-start" v-if="item.senderUserId !=userId">
						<!-- 头像 -->
						<image @click="goNav('/package/msg/byUserInfo?back=1&byUserId='+byUserId)"
							class="recordList-scroll-item-avatar"
							:src="item.senderAvatar?item.senderAvatar:'/static/logo.png'" mode="aspectFill"></image>
						<!-- 文字 -->
						<view @longpress="copyText(item.content)" v-if="item.type === 1"
							class="recordList-scroll-item-contont">
							{{item.content}}
						</view>
						<!-- 图片 -->
						<image v-if="item.type === 3" @click="prewImg(item.content)"
							style="width: 200rpx;margin: 0 0 0 20rpx;" :src="item.content" mode="widthFix">
						</image>
						<!-- 表情 -->
						<image v-if="item.type === 2" @click="prewImg(item.content)"
							style="width: 8.4vw;height: 8.4vw;;margin: 0 0 0 20rpx;" :src="APIEMOJIURL+''+item.content"
							mode="">
						</image>
					</view>
					<!-- 我的消息 -->
					<view class="recordList-scroll-item flex align-start justify-end" v-else>
						<!-- 文字 -->
						<view @longpress="copyText(item.content)" v-if="item.type === 1"
							class="recordList-scroll-item-contont"
							style="margin: 0 20rpx 0 0;background-color: #4286FA;color: #ffffff;border-radius: 35rpx 35rpx 0rpx 35rpx;">
							{{item.content}}
						</view>
						<!-- 图片 -->
						<image v-if="item.type === 3" @click="prewImg(item.content)"
							style="width: 200rpx;margin: 0 20rpx 0 0;" :src="item.content" mode="widthFix">
						</image>
						<!-- 表情 -->
						<image v-if="item.type === 2" @click="prewImg(item.content)"
							style="width: 8.4vw;height: 8.4vw;;margin: 0 20rpx 0 0;" :src="APIEMOJIURL+''+item.content"
							mode="">
						</image>
						<!-- 头像 -->
						<image class="recordList-scroll-item-avatar"
							:src="item.senderAvatar?item.senderAvatar:'/static/logo.png'" mode="aspectFill"></image>
					</view>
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
		onLoad,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const msgList = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const targetId = ref('');
	const userId = ref(uni.getStorageSync('userId'));
	const targetType = ref(1);
	//表情域名前缀
	const APIEMOJIURL = ref(config.APIEMOJI);
	const searchName = ref('');
	onLoad(option => {
		if (option.targetId) {
			targetId.value = option.targetId
			if (option.targetType) {
				targetType.value = option.targetType
				getMsgList();
			}

		}
	});
	onPullDownRefresh(() => {
		page.value = 1
		getMsgList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getMsgList();
		}
	});
	const cleanSearch = () => {
		page.value = 1
		getMsgList();
	};
	const search = () => {
		page.value = 1
		getMsgList();
	};
	//获取消息记录
	const getMsgList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			targetType: targetType.value,
			targetId: targetId.value,
			content: searchName.value,
		}
		proxy.$http.getT('/app/history/page', data).then(res => {
			uni.stopPullDownRefresh();
			if (res.code == 0) {
				pages.value = res.data.pages
				let arr = res.data.records
				// arr.reverse();
				if (page.value == 1) {
					msgList.splice(0, msgList.length, ...arr)
				} else {
					msgList.push(...arr)
				}
			}
		})
	};
</script>

<style lang="scss">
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

	.recordList {
		width: 100%;
		height: calc(100vh - 44px - 110rpx);

		.recordList-box {
			width: 686rpx;
			height: 100%;
			// background-color: red;
		}

		.recordList-scroll {
			width: 100%;
			height: 100%;
		}

		.recordList-scroll-items {
			width: 100%;
			margin-top: 20rpx;
		}

		.recordList-scroll-items:last-child {
			margin-bottom: 20rpx;
		}

		.recordList-scroll-time {
			width: fit-content;
			text-align: center;
			background-color: #FFFFFF;
			border-radius: 8rpx;
			padding: 16rpx 20rpx;
			color: #9BA5B8;
			font-size: 24rpx;
			margin: 0 auto;
			margin-bottom: 40rpx;
		}

		.recordList-scroll-item {
			width: 100%;
			height: auto;

			.recordList-scroll-item-avatar {
				width: 80rpx;
				height: 80rpx;
				border-radius: 50%;
			}

			.recordList-scroll-item-contont {
				margin: 0 0 0 20rpx;
				max-width: calc(100% - 100rpx - 52rpx);
				padding: 20rpx 26rpx;
				background-color: #ffffff;
				border-radius: 35rpx 35rpx 35rpx 0rpx;
				word-break: break-all;
				color: #283F65;
			}
		}
	}
</style>