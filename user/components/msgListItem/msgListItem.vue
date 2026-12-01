<template>
	<view class="msgList flex align-center justify-center">
		<view class="msgList-box flex align-center justify-between">
			<view class="msgList-box-l" v-if="item.targetType === 1">
				<image class="msgList-box-l-avatar" :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill">
				</image>
				<up-badge v-if="item.unreadNum>0" absolute :offset="[0,0]" type="error" max="99"
					:value="item.unreadNum"></up-badge>
			</view>
			<view style="background-color: #cccccc;border-radius: 4rpx;padding: 4rpx;width: 90rpx;height: 90rpx;"
				class="msgList-box-l flex flex-wrap" v-else>
				<image class="msgList-box-l-img" v-for="(ite,ind) in item.avatarList" :src="ite?ite:'/static/logo.png'"
					mode="aspectFill">
				</image>
				<up-badge v-if="item.unreadNum>0" absolute :offset="[-5,-5]" type="error" max="99"
					:value="item.unreadNum"></up-badge>
			</view>
			<view class="msgList-box-r">
				<view class="msgList-box-r-top flex align-center justify-between">
					<!-- 好友 -->
					<view class="msgList-box-r-top-name" v-if="item.targetType === 1">
						{{item.remark?item.remark:item.userName}}
					</view>
					<!-- 群聊 -->
					<view class="msgList-box-r-top-name" v-else>
						{{item.groupName?item.groupName:'群聊'}}
					</view>
					<view class="msgList-box-r-top-time">
						{{item.create_time?timeFormat(item.create_time, 'yyyy-mm-dd'):''}}
					</view>
				</view>
				<!-- 文本 -->
				<view class="msgList-box-r-contont" v-if="item.type === 1">
					{{item.content?item.content:''}}
				</view>
				<view class="msgList-box-r-contont" v-if="item.type === 2">
					表情
				</view>
				<view class="msgList-box-r-contont" v-if="item.type === 3">
					图片
				</view>
				<view class="msgList-box-r-contont" v-if="item.type === 4">
					视频
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	// 接收一下父组件的传值
	defineProps({
		item: {
			type: Object,
			default: () => ({})
		},
	})
</script>

<style lang="scss" scoped>
	.msgList {
		width: 100%;
		height: 160rpx;
		background-color: #FFFFFF;

		.msgList-box {
			width: 686rpx;
			height: 100rpx;
		}

		.msgList-box-l {
			width: 100rpx;
			height: 100rpx;
			position: relative;

			.msgList-box-l-avatar {
				width: 100rpx;
				height: 100rpx;
				border-radius: 50%;
			}

			.msgList-box-l-img {
				width: 30rpx;
				height: 30rpx;
			}
		}

		.msgList-box-r {
			width: calc(100% - 120rpx);
		}

		.msgList-box-r-top-name {
			max-width: 70%;
			color: #283F65;
			font-size: 32rpx;
			font-weight: bold;
			overflow: hidden;
			white-space: nowrap;
			text-overflow: ellipsis;
			-o-text-overflow: ellipsis;
		}

		.msgList-box-r-top-time {
			color: #9BA5B8;
			font-size: 24rpx;

		}

		.msgList-box-r-contont {

			color: #9BA5B8;
			font-size: 24rpx;
			margin-top: 10rpx;
			overflow: hidden;
			white-space: nowrap;
			text-overflow: ellipsis;
			-o-text-overflow: ellipsis;

		}
	}
</style>