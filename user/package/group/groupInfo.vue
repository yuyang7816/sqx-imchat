<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex justify-between flex-wrap">
				<view class="topInfo-box-item"
					@click="item.userId !=myUserId?goNav('/package/msg/byUserInfo?back=1&byUserId='+item.userId):''"
					v-for="(item,index) in userList" :key="index">
					<image class="topInfo-box-item-avatar" :src="item.avatar?item.avatar:'/static/logo.png'"
						mode="aspectFill"></image>
					<view class="topInfo-box-item-name">
						{{item.remark?item.remark:item.userName}}
					</view>
				</view>
				<view class="topInfo-box-item" @click="goNav('/package/group/addPeople?type=add&targetId='+targetId)">
					<view class="topInfo-box-item-img flex align-center justify-center">
						<up-icon name="plus" color="#E5E5E5" size="28"></up-icon>
					</view>
				</view>
				<view @click="goNav('/package/group/deletePeople?targetId='+targetId)" class="topInfo-box-item">
					<view class="topInfo-box-item-img flex align-center justify-center">
						<up-icon name="minus" color="#E5E5E5" size="28"></up-icon>
					</view>
				</view>
				<view class="topInfo-box-item" style="visibility: 0;"></view>
				<view class="topInfo-box-item" style="visibility: 0;"></view>
				<view class="topInfo-box-item" style="visibility: 0;"></view>
				<view class="topInfo-box-item" style="visibility: 0;"></view>
			</view>
		</view>
		<view style="margin-top: 20rpx;" class="setItem flex align-center justify-center">
			<view @click="upName()" class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					群聊名称
				</view>
				<view class="setItem-box-r flex align-center">
					<text>{{name}}</text>
					<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
				</view>

			</view>
		</view>
		<view class="setItem flex align-center justify-center">
			<view @click="goNav('/package/group/groupCode?targetId='+targetId)"
				class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					群二维码
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view class="setItem flex align-center justify-center">
			<view @click="goNotice" class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					群公告
				</view>
				<view class="setItem-box-r flex align-center">
					<view class="setItem-box-r-gg">
						{{notice}}
					</view>
					<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
				</view>

			</view>
		</view>
		<view v-if="ownerUserId == myUserId" class="setItem flex align-center justify-center">
			<view @click="goNav('/package/group/transfer?targetId='+targetId)"
				class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					转让群
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view @click="goNav('/package/report/report?targetType=2&byUserId='+targetId)" style="margin-top: 20rpx;"
			class="setItem flex align-center justify-center">
			<view class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					举报
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view v-if="myUserId !=ownerUserId" class="btnMsg flex align-center justify-center">
			<view @click="outMsgGroup()" class="btnMsg-box flex align-center justify-center">
				退出群聊
			</view>
		</view>
		<view v-else class="btnMsg flex align-center justify-center">
			<view @click="closeMsgGroup()" class="btnMsg-box flex align-center justify-center">
				解散群聊
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	// 群人员列表
	const userList = reactive([]);
	//群id
	const targetId = ref('');
	//管理员id
	const ownerUserId = ref('');
	//我的userId
	const myUserId = ref(uni.getStorageSync('userId'));
	//群公告
	const notice = ref('');
	// 群公告图片
	const noticeImg = ref('');
	//群聊名称
	const name = ref('');
	onLoad(option => {

		if (option.targetId) {
			targetId.value = option.targetId
			groupUserList();
			getGroupInfo();
		}
	});
	onShow(() => {
		if (targetId.value) {
			getGroupInfo();
			groupUserList();
		}
	});
	const upName = () => {
		if (myUserId.value == ownerUserId.value) { //不是管理员
			goNav('/package/group/setGroupName?name=' + name.value + '&targetId=' + targetId.value)
		}

	};
	const goNotice = () => {
		if (myUserId.value != ownerUserId.value) { //不是管理员
			if (!noticeImg.value && !notice.value) {
				uni.showToast({
					title: '暂无群公告',
					icon: 'none'
				})
				return
			}
		} else {
			goNav('/package/group/notice?targetId=' + targetId.value + '&ownerUserId=' + ownerUserId.value);
		}
	};
	//获取群聊信息
	const getGroupInfo = () => {
		let data = {
			groupId: targetId.value
		}
		proxy.$http.getT('/app/group/info', data).then(res => {
			if (res.code == 0) {
				name.value = res.data.name
				ownerUserId.value = res.data.ownerUserId
				if (res.data.notice) {
					notice.value = res.data.notice
				}
				if (res.data.noticeImg) {
					noticeImg.value = res.data.noticeImg
				}
			}
		})
	};
	//解散群聊
	const closeMsgGroup = () => {
		uni.showModal({
			title: '提示',
			content: '确认解散群聊吗？',
			confirmText: '确认解散',
			confirmColor: 'red',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						userId: uni.getStorageSync('userId'),
						groupId: targetId.value
					}
					proxy.$http.postJson('/app/group/disbandGroup', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已解散',
								duration: 1000
							})
							setTimeout(() => {
								uni.navigateBack({
									delta: 2
								})
								uni.closeSocket();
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
	//退出群聊
	const outMsgGroup = () => {
		uni.showModal({
			title: '提示',
			content: '确认退出群聊吗？',
			confirmText: '确认退出',
			confirmColor: 'red',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						userId: uni.getStorageSync('userId'),
						groupId: targetId.value
					}
					proxy.$http.postJson('/app/group/leaveGroup', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已退出',
								duration: 1000
							})
							setTimeout(() => {
								uni.navigateBack({
									delta: 2
								})
								uni.closeSocket();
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
	//获取群成员列表
	const groupUserList = () => {
		let data = {
			groupId: targetId.value
		}
		proxy.$http.getT('/app/group/groupUserList', data).then(res => {
			if (res.code == 0) {
				userList.splice(0, userList.length, ...res.data)
				uni.setNavigationBarTitle({
					title: '群信息(' + userList.length + ')'
				})
			}
		})
	};
	//聊天
	const goMsg = () => {
		uni.navigateTo({
			url: '/package/msg/msg'
		})
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
</script>

<style lang="scss">
	.topInfo {
		width: 100%;
		height: auto;
		background-color: #ffffff;

		.topInfo-box {
			width: 686rpx;
			height: 100%;
			padding: 10rpx 0;
		}

		.topInfo-box-item {
			width: 100rpx;
			text-align: center;
			margin: 10rpx 0;

			.topInfo-box-item-img {
				width: 100rpx;
				height: 100rpx;
				border: 1px dashed #E5E5E5;
				border-radius: 24rpx;
			}

			.topInfo-box-item-avatar {
				width: 100rpx;
				height: 100rpx;
				border-radius: 24rpx;
			}

			.topInfo-box-item-name {
				width: 100%;
				text-align: center;
				overflow: hidden;
				white-space: nowrap;
				text-overflow: ellipsis;
				-o-text-overflow: ellipsis;

			}
		}
	}

	.setItem {
		width: 100%;
		padding: 34rpx 0;
		background-color: #ffffff;

		.setItem-box {
			width: 686rpx;
			height: auto;
		}

		.setItem-box-l {
			color: #283F65;
			font-size: 32rpx;
			font-weight: 500;
		}

		.setItem-box-r {
			text {
				margin-right: 10rpx;
				color: #999999;
			}
		}

		.setItem-box-c {
			width: 500rpx;
			overflow: hidden;

			image {
				width: 110rpx;
				height: 110rpx;
				margin-right: 10rpx;
			}
		}

		.setItem-box-r {
			color: #4D6181;
			font-size: 28rpx;
			max-width: 500rpx;
			text-align: right;
		}

		.setItem-box-r-gg {
			width: 400rpx;
			margin-right: 10rpx;
			color: #999999;
			overflow: hidden;
			text-overflow: ellipsis;
			-webkit-line-clamp: 2;
			display: -webkit-box;
			-webkit-box-orient: vertical;

		}
	}

	.btnMsg {
		width: 100%;
		height: 110rpx;
		background-color: #ffffff;
		margin-top: 20rpx;

		.btnMsg-box {
			width: 686rpx;
			color: red;
			font-size: 32rpx;
			font-weight: 500;

		}
	}
</style>