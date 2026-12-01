<template>
	<view>
		<up-navbar bgColor="#F6FAFF" title="请选择好友" placeholder :safeAreaInsetTop="false" @leftClick="leftClick">
			<template #right>
				<view @click="submit" class="topRight">
					确认
				</view>
			</template>
		</up-navbar>
		<view class="search flex align-center justify-center">
			<view class="search-box flex align-center justify-center">
				<up-search :showAction="false" shape="square" inputAlign="left" bgColor="#F6FAFF" placeholder="搜索好友"
					v-model="searchName" @clear="getMsgList" @search="getMsgList"></up-search>
			</view>
		</view>
		<up-checkbox-group shape="circle" activeColor="#468AFE" v-model="checkboxValue" placement="column"
			@change="checkboxChange">
			<view @click="goInfo(item)" class="listItem flex align-center justify-center"
				v-for="(item, index) in userList" :key="index">
				<view class="listItem-box flex align-center">
					<up-checkbox :disabled="item.flag" :customStyle="{marginBottom: '8px'}"
						:name="item.friendInfo.userId">
					</up-checkbox>
					<image :src="item.friendInfo.avatar?item.friendInfo.avatar:'/static/logo.png'" mode="aspectFill">
					</image>
					<view class="flex align-center">
						<text>{{item.friendInfo.userName}}</text>
						<text v-if="item.friendInfo.remark">({{item.friendInfo.remark}})</text>
					</view>

				</view>
			</view>
		</up-checkbox-group>
		<empty v-if="userList.length == 0" contont="暂无记录" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import {
		ref,
		reactive,
		getCurrentInstance,
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const searchName = ref('');
	const userList = reactive([]);
	const checkboxValue = ref([]);
	//好友总数
	const friendSize = ref(0);
	const type = ref('');
	const targetId = ref();
	onLoad(option => {
		if (option.targetId) {
			targetId.value = option.targetId
			getMsgList()
		}
		if (option.type) {
			type.value = option.type
		}
	});
	//确认创建群聊
	const submit = () => {
		if (checkboxValue.value.length == 0) {
			uni.showToast({
				title: '请选择好友',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认邀请选中好友吗？',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						groupId: targetId.value,
						userId: uni.getStorageSync('userId'),
						userIdList: checkboxValue.value
					}
					proxy.$http.postJson('/app/group/inviteAddGroup', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已邀请'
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
	//获取好友列表
	const getMsgList = () => {
		let data = {
			groupId: targetId.value,
			searchKey: searchName.value
		}
		proxy.$http.postJson('/app/friend/groupFriendList', data).then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				// let arr = []
				// res.data.map(item => {
				// 	if (item.flag) {
				// 		arr.push(item.friendInfo.userId)
				// 	}
				// })
				// checkboxValue.value = arr
				userList.splice(0, userList.length, ...res.data)
			}
		})
	};
	//返回上一页
	const leftClick = () => {
		uni.navigateBack()
	};
	//复选框回掉
	const checkboxChange = (event) => {
		checkboxValue.value = event
	};
</script>

<style lang="scss">
	.topRight {
		background-color: #468AFE;
		border-radius: 8rpx;
		color: #ffffff;
		font-size: 24rpx;
		padding: 12rpx 30rpx;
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