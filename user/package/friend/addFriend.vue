<template>
	<view>
		<view class="search flex align-center justify-center">
			<view class="search-box flex align-center justify-center">
				<up-search :showAction="false" shape="square" inputAlign="left" bgColor="#F6FAFF" placeholder="账号/手机号"
					v-model="searchName" @search="searchInfo"></up-search>
			</view>
		</view>
		<!-- 暂无搜索 -->
		<view v-if="searchName && byUserId==''" class="noUser flex align-center justify-center">
			该用户不存在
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
		onLoad
	} from '@dcloudio/uni-app';

	const {
		proxy
	} = getCurrentInstance();
	const searchName = ref('');
	const byUserId = ref(-1); //对方userId
	//搜索
	const searchInfo = () => {
		if (!searchName.value) {
			uni.showToast({
				title: '请输入账号或者手机号进行搜索!',
				icon: 'none'
			})
			return
		}
		let data = {
			param: searchName.value
		}
		proxy.$http.getT('/app/base/user/findUser', data).then(res => {
			if (res.code == 0) {
				if (res.data && res.data.userId) { //查到了
					// byUserId.value = res.data.userId
					if (res.data.isFriend) { //是好友
						uni.navigateTo({
							url: '/package/msg/byUserInfo?byUserId=' + res.data.userId
						})
					} else { //不是好友
						uni.navigateTo({
							url: '/package/friend/newFriend?byUserId=' + res.data.userId
						})
					}

				} else {
					byUserId.value = ''
				}
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
			}
		})
	};
	//手机号校验
	const isChinesePhoneNumber = (str, strict = true) => {
		// 非严格模式时先清理非数字字符
		if (!strict) str = str.replace(/\D/g, '');

		// 最新号段正则（更新至2023年）
		return /^(?:\+?86)?1(?:(?:3[\d])|(?:4[5-79])|(?:5[0-35-9])|(?:6[5-7])|(?:7[0-8])|(?:8[\d])|(?:9[1-8]))\d{8}$/
			.test(str);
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

	.noUser {
		margin-top: 20rpx;
		width: 100%;
		height: 264rpx;
		color: #999999;
		font-size: 26rpx;
		background-color: #ffffff;
	}
</style>