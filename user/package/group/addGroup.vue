<template>
	<view>
		<view class="gropImg flex align-center justify-center">
			<view class="gropImg-box flex flex-wrap justify-between">
				<image v-for="(item,index) in userList" :key="index" :src="item?item:'/static/logo.png'"
					mode="aspectFill"></image>
				<view class="" style="width: 65rpx;height: 0;"></view>
			</view>
		</view>
		<view class="gropName">
			{{name}}
		</view>
		<view class="joinBtn flex align-center justify-center">
			<view @click="joinGrop" class="joinBtn-box">
				加入群聊
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance()
	const targetId = ref('');
	const name = ref('');
	const userList = reactive([]);
	onLoad(option => {
		if (option.targetId) {
			targetId.value = option.targetId
			getGroupInfo();
		}
	});
	//获取群聊信息
	const getGroupInfo = () => {
		let data = {
			groupId: targetId.value
		}
		proxy.$http.getT('/app/group/info', data).then(res => {
			if (res.code == 0) {
				name.value = res.data.name
				userList.splice(0, userList.length, ...res.data.avatarList)
			}
		})
	};
	const joinGrop = () => {
		uni.showModal({
			title: '提示',
			content: '确认加入该群聊吗？',
			confirmText: '加入',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						userId: uni.getStorageSync('userId'),
						groupId: targetId.value
					}
					proxy.$http.postJson('/app/group/addGroup', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已加入',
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
	}
</script>

<style lang="scss">
	.gropImg {
		width: 100%;
		padding-top: 100rpx;

		.gropImg-box {
			width: 200rpx;
			height: 200rpx;
			background-color: #cccccc;
			border-radius: 10rpx;
			padding: 10rpx;

			image {
				width: 65rpx;
				height: 65rpx;
			}
		}
	}

	.gropName {
		margin-top: 30rpx;
		text-align: center;
	}

	.joinBtn {
		width: 100%;
		height: auto;
		position: fixed;
		left: 0;
		bottom: 200rpx;

		.joinBtn-box {
			padding: 20rpx 100rpx;
			background-color: #4286fa;
			color: #ffffff;
			border-radius: 20rpx;
		}
	}
</style>