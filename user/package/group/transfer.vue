<template>
	<view>
		<up-navbar bgColor="#F6FAFF" title="请选择好友" placeholder :safeAreaInsetTop="false" @leftClick="leftClick">
			<template #right>
				<view @click="submit" class="topRight">
					确认
				</view>
			</template>
		</up-navbar>
		<up-radio-group v-model="selectUserId" placement="column">
			<view @click="goInfo(item)" class="listItem flex align-center justify-center"
				v-for="(item, index) in userList">
				<view class="listItem-box flex align-center">
					<up-radio :customStyle="{marginBottom: '8px'}" :name="item.userId" </up-radio>
						<image :src="item.avatar?item.avatar:'/static/logo.png'" mode="aspectFill"></image>
						<text>{{item.remark?item.remark:item.userName}}</text>
				</view>
			</view>
		</up-radio-group>
	</view>
</template>

<script setup>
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
	const userList = reactive([]);
	const checkboxValue = ref([]);
	//好友总数
	const friendSize = ref(0);
	const targetId = ref();

	const myUserId = ref(Number(uni.getStorageSync('userId')))
	const selectUserId = ref(Number(uni.getStorageSync('userId')))
	onLoad(option => {
		if (option.targetId) {
			targetId.value = option.targetId
			getMsgList()
		}
	});
	const submit = () => {
		if (selectUserId.value == myUserId.value) {
			uni.showToast({
				title: '不能转让给自己',
				icon: 'none'
			})
			return
		}
		uni.showModal({
			title: '提示',
			content: '确认转让群主吗？',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						userId: myUserId.value,
						groupId: targetId.value,
						targetUserId: selectUserId.value
					}
					proxy.$http.postJson('/app/group/changeGroupOwner', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已转让',
								duration: 1000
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
	//获取群成员列表
	const getMsgList = () => {
		let data = {
			groupId: targetId.value
		}
		proxy.$http.getT('/app/group/groupUserList', data).then(res => {
			if (res.code == 0) {
				userList.splice(0, userList.length, ...res.data)
			}
		})
	};
	//返回上一页
	const leftClick = () => {
		uni.navigateBack()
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