<template>
	<view>
		<view class="search flex align-center justify-center">
			<view @click="goNav('/package/friend/addFriend')" class="search-box flex align-center justify-center">
				<view class="search-box-icon">
					<up-icon name="search" color="#9BA5B8" size="28"></up-icon>
				</view>
				账号/手机号
			</view>
		</view>
		<view @click.stop.prevent="goNav('/package/friend/newFriend?byUserId='+item.senderUserId)"
			class="list flex align-center justify-center" v-for="(item,index) in newUserList" :key="index">
			<view class="list-box flex align-center justify-between">
				<view class="list-box-l flex align-center">
					<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"></image>
					<view class="list-box-l-info">
						<view class="list-box-l-info-name">
							{{item.userName?item.userName:'匿名用户'}}
						</view>
						<view v-if="item.message && item.status === 0" class="list-box-l-info-txt">
							{{item.message}}
						</view>
					</view>
				</view>
				<view class="list-box-r flex align-center" v-if="item.status === 0">
					<view @click.stop.prevent="optFriendRequest(2,item.requestId)"
						style="background-color: #FA4242;margin-right: 20rpx;"
						class="list-box-r-btn flex align-center justify-center">
						拒绝
					</view>
					<view @click.stop.prevent="optFriendRequest(1,item.requestId)" style="background-color: #4286FA;"
						class="list-box-r-btn flex align-center justify-center">
						同意
					</view>
				</view>
				<view class="list-box-r flex align-center" style="color: #999999;" v-else>
					{{item.status === 1?'已同意':'已拒绝'}}
				</view>
			</view>
		</view>
		<empty v-if="newUserList.length == 0" contont="暂无好友申请" />
	</view>
</template>

<script setup>
	import empty from '/components/empty/empty';
	import {
		ref,
		reactive,
		getCurrentInstance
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
	const newUserList = reactive([]);
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(20);
	onLoad(option => {
		getNewFirendList()
	});
	onPullDownRefresh(() => {
		page.value = 1
		getNewFirendList()
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getNewFirendList()
		}
	});
	/**
	 * @param {number} type 1:同意 2:拒绝
	 * @param {number} friendRequestId 好友申请id
	 */
	const optFriendRequest = (type, friendRequestId) => {
		let tips = ''
		let data = {
			friendRequestId: friendRequestId
		}
		if (type === 1) {
			tips = '确认同意吗？'
			data.status = 1
		} else {
			tips = '确认拒绝吗？'
			data.status = 2
		}
		uni.showModal({
			title: '提示',
			content: tips,
			complete(ret) {
				if (ret.confirm) {
					proxy.$http.getT('/app/friendRequest/optFriendRequest', data).then(res => {
						if (res.code == 0) {
							if (type === 1) {
								uni.showToast({
									title: '已同意'
								})
							} else {
								uni.showToast({
									title: '已拒绝'
								})
							}
							page.value = 1
							getNewFirendList()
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
	//获取好友请求列表
	const getNewFirendList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		proxy.$http.getT('/app/friendRequest/list', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages
				if (page.value == 1) {
					newUserList.splice(0, newUserList.length, ...res.data.records)
				} else {
					newUserList.push(...res.data.records)
				}
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url: url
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
		// height: 120rpx;
		background-color: #ffffff;
		margin-top: 20rpx;

		.list-box {
			width: 686rpx;
			padding: 10rpx 0;
			// height: 95rpx;
		}

		.list-box-l {
			image {
				width: 95rpx;
				height: 95rpx;
				border-radius: 50%;
			}

			.list-box-l-info {
				margin-left: 25rpx;
				max-width: 300rpx;
			}

			.list-box-l-info-name {
				color: #283F65;
				font-size: 32rpx;
				font-weight: bold;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				-o-text-overflow: ellipsis;

			}

			.list-box-l-info-txt {
				color: #9BA5B8;
				font-size: 26rpx;
				font-weight: 500;
				// overflow: hidden;
				// white-space: nowrap;
				// text-overflow: ellipsis;
				// -o-text-overflow: ellipsis;

			}
		}

		.list-box-r-btn {
			width: 110rpx;
			height: 54rpx;
			border-radius: 4rpx;
			color: #FFFFFF;
			font-size: 24rpx;
			font-weight: 500;
		}
	}
</style>