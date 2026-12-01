<template>
	<view>
		<up-navbar bgColor="#F6FAFF" title="请选择好友" placeholder :safeAreaInsetTop="false" @leftClick="leftClick">
			<template #right>
				<view @click="submit" class="topRight">
					确认
				</view>
			</template>
		</up-navbar>
		<up-index-list customNavHeight="44" :index-list="indexList">
			<template #header>
				<view class="search flex align-center justify-center">
					<view class="search-box flex align-center justify-center">
						<up-search :showAction="false" shape="square" inputAlign="left" bgColor="#F6FAFF"
							placeholder="搜索好友" v-model="searchName"></up-search>
					</view>
				</view>
			</template>
			<up-checkbox-group shape="circle" activeColor="#468AFE" v-model="checkboxValue" placement="column"
				@change="checkboxChange">


				<template v-for="(item, index) in userList">
					<!-- #ifdef APP-NVUE -->
					<up-index-anchor v-if="item.length>0" bgColor="#F6FAFF" :text="indexList[index]"></up-index-anchor>
					<!-- #endif -->
					<up-index-item v-if="item.length>0">
						<!-- #ifndef APP-NVUE -->
						<up-index-anchor :isShowBottom="false" bgColor="#F6FAFF" size="16" height="74rpx"
							:text="indexList[index]"></up-index-anchor>
						<!-- #endif -->

						<view class="listItem flex align-center justify-center" v-for="(cell, ind) in item">
							<view class="listItem-box flex align-center">
								<up-checkbox :customStyle="{marginBottom: '8px'}" :name="cell.userId">
								</up-checkbox>
								<image :src="cell.avatar?cell.avatar:'/static/logo.png'" mode="aspectFill"></image>
								<text>{{cell.userName?cell.userName:'IM用户'}}{{cell.userId}}</text>
							</view>
						</view>
					</up-index-item>
				</template>
			</up-checkbox-group>
			<template #footer>
				<view class="listBottom">
					共{{friendSize}}位好友
				</view>
			</template>
		</up-index-list>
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
	const searchName = ref('');
	const indexList = ref(['A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S',
		'T', 'U', 'V', 'W', 'X', 'Y', 'Z', '#'
	]);
	const userList = reactive([]);
	const checkboxValue = ref([]);
	//好友总数
	const friendSize = ref(0);
	const type = ref('');
	onLoad(option => {
		getMsgList()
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
			content: '确认创建群聊吗？',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						userIdList: checkboxValue.value
					}
					proxy.$http.postJson('/app/group/initGroup', data).then(res => {
						if (res.code == 0) {
							uni.showToast({
								title: '已创建'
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
		proxy.$http.getT('/app/friend/list').then(res => {
			uni.stopPullDownRefresh()
			uni.hideLoading()
			if (res.code == 0) {
				let arr = [];
				res.data.friendList.map(item => {
					arr.push(item.userEntityList)
				})
				userList.splice(0, userList.length, ...arr)
				friendSize.value = res.data.friendSize
			}
		})
	};
	//返回上一页
	const leftClick = () => {
		uni.navigateBack()
	};
	//复选框回掉
	const checkboxChange = (event) => {
		console.log(event)
		checkboxValue.value = event
		console.log(checkboxValue.value)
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