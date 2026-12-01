<template>
	<view>
		<up-navbar bgColor="#ffffff" leftIconColor="#283F65" :title="title" :titleStyle="titleStyle" placeholder
			:safeAreaInsetTop="true" @leftClick="leftClick">
			<template #right>
				<up-icon name="more-dot-fill" color="#283F65" size="28"></up-icon>
			</template>
		</up-navbar>
		<!-- 中间聊天内容 -->
		<view class="recordList flex align-center justify-center">
			<view class="recordList-box">
				<scroll-view scroll-y="true" class="recordList-scroll">
					<view class="recordList-scroll-items" v-for="(item,index) in msgList" :key="index">
						<view class="recordList-scroll-time">
							{{item.time}}
						</view>
						<!-- 对方的消息 -->
						<view class="recordList-scroll-item flex align-start" v-if="item.userId!=userId">
							<image @click="goNav('/package/msg/byUserInfo?back=1&byUserId='+byUserId)"
								class="recordList-scroll-item-avatar" :src="item.avatar?item.avatar:'/static/logo.png'"
								mode="aspectFill"></image>
							<view class="recordList-scroll-item-contont">
								{{item.contont}}
							</view>
						</view>
						<!-- 我的消息 -->
						<view class="recordList-scroll-item flex align-start justify-end" v-else>
							<view class="recordList-scroll-item-contont"
								style="margin: 0 20rpx 0 0;background-color: #4286FA;color: #ffffff;border-radius: 35rpx 35rpx 0rpx 35rpx;">
								{{item.contont}}
							</view>
							<image class="recordList-scroll-item-avatar"
								:src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"></image>
						</view>
					</view>

				</scroll-view>
			</view>
		</view>
		<!-- 底部聊天 -->
		<view class="bottomInp flex align-center justify-center">
			<view class="bottomInp-box flex align-center justify-between">
				<image class="bottomInp-box-icon" src="/package/static/msg/video.png" mode="aspectFill"></image>
				<view class="bottomInp-box-inp flex align-center">
					<up-input placeholder="请输入消息..." border="none" v-model="contont" confirmType="send"></up-input>
				</view>
				<image class="bottomInp-box-icon" src="/package/static/msg/emoji.png" mode="aspectFill"></image>
				<image class="bottomInp-box-icon" src="/package/static/msg/moreTool.png" mode="aspectFill"></image>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const title = ref('');
	const titleStyle = reactive({
		fontSize: '32rpx',
		fontWeight: 'bold',
		color: '#283F65'
	});
	//自己的userId
	const userId = ref(110)
	//消息记录
	const msgList = reactive([{
			avatar: '/static/logo.png',
			userId: 111,
			contont: '你好',
			time: '6-28 14:24'
		},
		{
			avatar: '/static/logo.png',
			userId: 110,
			contont: '你好',
			time: '6-28 14:24'
		},
		{
			avatar: '/static/logo.png',
			userId: 111,
			contont: '你觉得这款聊天软件怎么样？',
			time: '6-28 14:24'
		},
		{
			avatar: '/static/logo.png',
			userId: 110,
			contont: '我觉得非常nice,nice,nice,nice,nice,nice,nice,nice,nice,nice,nice',
			time: '6-28 14:24'
		}
	]);
	//我输入的消息
	const contont = ref('');
	//对方的userId
	const byUserId = ref('');
	onLoad(option => {
		if (option.byUserId) {
			byUserId.value = option.byUserId
		}
		title.value = '满目星辰'
		uni.setNavigationBarTitle({
			title: '满目星辰'
		})
	});
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
	//返回
	const leftClick = () => {
		uni.navigateBack()
	};
	const wsUrl = 'ws://192.168.0.125:9192/sqx_fast/ws'
</script>

<style lang="scss">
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

	.bottomInp {
		width: 100%;
		height: 110rpx;
		background-color: #ffffff;
		position: fixed;
		left: 0;
		bottom: 0;

		.bottomInp-box {
			width: 686rpx;
			height: 70rpx;

			.bottomInp-box-icon {
				width: 56rpx;
				height: 56rpx;
			}

			.bottomInp-box-inp {
				width: calc(450rpx - 40rpx);
				height: 100%;
				background-color: #F6FAFF;
				border-radius: 8rpx;
				padding: 0 20rpx;
			}
		}
	}
</style>