<template>
	<view>
		<view class="search flex align-center justify-center">
			<view class="search-box flex align-center justify-center">
				<u-search @search="search" @clear="clearSearch" bgColor="transparent" inputAlign="left"
					placeholder="搜索好友、聊天记录、群聊" :showAction="false" v-model="keyword"></u-search>
			</view>
		</view>
		<view class="list flex align-center justify-center" v-if="userList.length>0">
			<view class="list-box">
				<view class="list-box-title">
					好友
				</view>
				<view class="list-box-list">
					<view style="border-bottom: 1px solid #f5f5f5;" class="msgList flex align-center justify-center"
						v-for="(item,index) in userList" :key="index" @click="goInfo(item)">
						<view class="msgList-box flex align-center justify-between">
							<view class="msgList-box-l">
								<image class="msgList-box-l-avatar" :src="item.avatar?item.avatar:'/static/logo.png'"
									mode="aspectFill">
								</image>
							</view>
							<view class="msgList-box-r">
								<view class="msgList-box-r-top flex align-center justify-between">
									<!-- 好友 -->
									<view class="msgList-box-r-top-name">
										{{item.remark?item.remark:item.userName}}
									</view>
									<!-- <view class="msgList-box-r-top-time">
										{{item.create_time?timeFormat(item.create_time, 'yyyy-mm-dd'):''}}
									</view> -->
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="list flex align-center justify-center" v-if="groupList.length>0">
			<view class="list-box">
				<view class="list-box-title">
					群聊
				</view>
				<view class="list-box-list">
					<view @click="goNav('/package/group/msg?targetId='+item.id)"
						style="border-bottom: 1px solid #f5f5f5;" v-for="(item,index) in groupList" :key="index"
						class="msgList flex align-center justify-center">
						<view class="msgList-box flex align-center justify-between">
							<view
								style="background-color: #cccccc;border-radius: 4rpx;padding: 4rpx;width: 90rpx;height: 90rpx;"
								class="msgList-box-l flex flex-wrap">
								<image class="msgList-box-l-img" v-for="(ite,ind) in item.avatarList"
									:src="ite?ite:'/static/logo.png'" mode="aspectFill">
								</image>
							</view>
							<view class="msgList-box-r">
								<view class="msgList-box-r-top flex align-center justify-between">
									<!-- 群聊 -->
									<view class="msgList-box-r-top-name">
										{{item.name?item.name:'群聊'}}
									</view>
									<view class="msgList-box-r-top-time">
										{{item.createTime?timeFormat(item.createTime, 'yyyy-mm-dd'):''}}
									</view>
								</view>
							</view>
						</view>
					</view>
				</view>
			</view>
		</view>
		<view class="list flex align-center justify-center" v-if="msgList.length>0">
			<view class="list-box">
				<view class="list-box-title">
					聊天记录
				</view>
				<view class="list-box-list">
					<view @click.stop.prevent="goMsg(item)" style="border-bottom: 1px solid #f5f5f5;"
						v-for="(item,index) in msgList" :key="index" class="msgList flex align-center justify-center">
						<view class="msgList-box flex align-center justify-between">
							<view class="msgList-box-l" v-if="item.targetType === 1">
								<image class="msgList-box-l-avatar" :src="item.avatar?item.avatar:'/static/logo.png'"
									mode="aspectFill">
								</image>
							</view>
							<view
								style="background-color: #cccccc;border-radius: 4rpx;padding: 4rpx;width: 90rpx;height: 90rpx;"
								class="msgList-box-l flex flex-wrap" v-else>
								<image class="msgList-box-l-img" v-for="(ite,ind) in item.avatarList"
									:src="ite?ite:'/static/logo.png'" mode="aspectFill">
								</image>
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
				</view>
			</view>
		</view>
		<empty v-if="userList.length==0 && groupList.length==0 && msgList.length == 0" contont="暂无记录" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty';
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
	const keyword = ref('');
	//好友列表
	const userList = reactive([]);
	//群聊
	const groupList = reactive([]);
	//聊天记录列表
	const msgList = reactive([]);
	onLoad(option => {

	});
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
	//列表跳转详情
	const goInfo = (info) => {
		uni.navigateTo({
			url: '/package/msg/byUserInfo?byUserId=' + info.userId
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
	//清除搜索记录
	const clearSearch = () => {
		userList.splice(0, userList.length)
		groupList.splice(0, groupList.length)
		msgList.splice(0, msgList.length)
	};
	const search = () => {
		if (!keyword.value) {
			uni.showToast({
				title: '请输入搜素内容',
				icon: 'none'
			})
			return
		}
		let data = {
			userId: uni.getStorageSync('userId'),
			query: keyword.value
		}
		proxy.$http.postJson('/app/friend/indexSearch', data).then(res => {
			if (res.code == 0) {
				userList.splice(0, userList.length, ...res.data.userEntityList)
				groupList.splice(0, groupList.length, ...res.data.imChatRoomsVoList)
				msgList.splice(0, msgList.length, ...res.data.messageList)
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

		.search-box-icon {
			margin-right: 20rpx;
		}
	}

	.list {
		width: 100%;
		height: auto;
		margin-top: 30rpx;
		background-color: #ffffff;
		padding: 20rpx 0;

		.list-box {
			width: 686rpx;
			height: 100%;
		}

		.list-box-title {
			font-weight: bold;
		}

		.list-box-list {
			width: 100%;
		}
	}

	.msgList {
		width: 100%;
		height: 160rpx;
		background-color: #FFFFFF;

		.msgList-box {
			width: 100%;
			height: 100rpx;
		}

		.msgList-box-l {
			width: 100rpx;
			height: 100rpx;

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