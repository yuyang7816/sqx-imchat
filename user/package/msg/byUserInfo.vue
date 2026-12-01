<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center">
				<image :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
				<view class="topInfo-box-r">
					<view class="topInfo-box-r-name">
						{{remark?remark:userName}}
					</view>
					<view class="topInfo-box-r-nic">
						昵称:{{userName}}
					</view>
					<view class="topInfo-box-r-wx">
						IM号:{{byUserId}}
					</view>
				</view>
			</view>
		</view>
		<view style="margin-top: 20rpx;" class="setItem flex align-center justify-center">
			<view @click="goNav('/package/msg/setNotes?byUserId='+byUserId+'&remark='+remark+'&avatar='+avatar)"
				class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					设置备注
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view class="setItem flex align-center justify-center">
			<view class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					个性签名
				</view>
				<view class="setItem-box-r">
					{{signature?signature:'本宝宝暂时还没有想到个性的签名'}}
				</view>
			</view>
		</view>
		<view style="margin-top: 20rpx;" class="setItem flex align-center justify-center">
			<view @click="goNav('/package/friendCircle/friendCircle?byUserId='+byUserId)"
				class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					朋友圈
				</view>
				<view v-if="imgUrlList.length>0" class="setItem-box-c flex align-center">
					<image v-for="(item,index) in imgUrlList" :key="index" :src="item" mode="aspectFill"></image>
					<!-- <image src="/static/logo.png" mode=""></image>
					<image src="/static/logo.png" mode=""></image>
					<image src="/static/logo.png" mode=""></image> -->
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view @click="goNav('/package/report/report?byUserId='+byUserId+'&targetType=1')" style="margin-top: 20rpx;"
			class="setItem flex align-center justify-center">
			<view class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					举报
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view @click="deleteUser()" style="margin-top: 20rpx;" class="setItem flex align-center justify-center">
			<view class="setItem-box flex align-center justify-between">
				<view class="setItem-box-l">
					删除
				</view>
				<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
			</view>
		</view>
		<view v-if="!back" class="btnMsg flex align-center justify-center">
			<view @click="goMsg()" class="btnMsg-box flex align-center justify-center">
				<image src="/package/static/msg/msgIcon.png" mode="widthFix"></image>
				发消息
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
	//是否返回上一页
	const back = ref(false);
	//用户备注
	const remark = ref('');
	//用户名称
	const userName = ref('');
	//头像
	const avatar = ref('');
	//签名
	const signature = ref('');
	const byUserId = ref('');
	//最新一条朋友圈照片
	const imgUrlList = reactive([]);
	onLoad(option => {
		if (option.byUserId) {
			byUserId.value = option.byUserId
			getUserInfo();
			getByUserPosts();
		}
		if (option.back) {
			back.value = true
		}

	});
	onShow(() => {
		if (byUserId.value) {
			getUserInfo();
			getByUserPosts();
		}
	});
	//删除好友
	const deleteUser = () => {
		uni.showModal({
			title: '删除联系人',
			content: '删除联系人后将同时删除与该联系人的聊天记录',
			confirmText: '删除',
			confirmColor: 'red',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						deleteUserId: byUserId.value
					}
					proxy.$http.getT('/app/friend/delete', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已删除'
							})
							uni.closeSocket()
							uni.navigateBack({
								delta: 2
							})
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
	//查看用户最新的一条朋友圈
	const getByUserPosts = () => {
		let data = {
			page: 1,
			limit: 1,
			userId: byUserId.value
		}
		proxy.$http.getT('/app/posts/userPosts', data).then(res => {
			if (res.code == 0) {
				if (res.data.records && res.data.records.length > 0) { //拿最新的一条
					//如果有图片则把图片拿出来
					if (res.data.records[0].imgUrlList) {
						imgUrlList.splice(0, imgUrlList.length, ...res.data.records[0].imgUrlList)
					}
				}
			}
		})
	};
	//根据userId获取用户信息
	const getUserInfo = () => {
		let data = {
			userId: byUserId.value
		}
		proxy.$http.getT('/app/friend/info', data).then(res => {
			if (res.code == 0) {
				if (res.data.remark) {
					remark.value = res.data.remark
					uni.setNavigationBarTitle({
						title: res.data.remark
					})
				} else {
					uni.setNavigationBarTitle({
						title: 'IM用户'
					})
				}
				if (res.data.userName) {
					userName.value = res.data.userName
				} else {
					userName.value = 'IM用户'
				}
				if (res.data.avatar) {
					avatar.value = res.data.avatar
				}
				if (res.data.signature) {
					signature.value = res.data.signature
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//聊天
	const goMsg = () => {
		uni.navigateTo({
			url: '/package/msg/msg?byUserId=' + byUserId.value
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
		height: 218rpx;
		background-color: #ffffff;

		.topInfo-box {
			width: 686rpx;
			height: 150rpx;

			image {
				width: 150rpx;
				height: 150rpx;
				border-radius: 18rpx;
			}

			.topInfo-box-r {
				margin-left: 20rpx;
			}

			.topInfo-box-r-name {
				color: #283F65;
				font-size: 38rpx;
				font-weight: bold;
			}

			.topInfo-box-r-nic {
				color: #4D6181;
				font-size: 26rpx;
				margin-top: 6rpx;
			}

			.topInfo-box-r-wx {
				color: #4D6181;
				font-size: 26rpx;
				margin-top: 6rpx;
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
	}

	.btnMsg {
		width: 100%;
		height: 110rpx;
		background-color: #ffffff;
		margin-top: 20rpx;

		.btnMsg-box {
			width: 686rpx;
			color: #283F65;
			font-size: 32rpx;
			font-weight: 500;

			image {
				width: 46rpx;
				margin-right: 14rpx;
			}
		}
	}
</style>