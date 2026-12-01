<template>
	<view>
		<view class="search flex align-center justify-center">
			<view @click="goNav('/pages/search/search')" class="search-box flex align-center justify-center">
				<view class="search-box-icon">
					<up-icon name="search" color="#9BA5B8" size="28"></up-icon>
				</view>
				搜索群聊
				<!-- <u-search @search="search" @clear="search" bgColor="transparent" inputAlign="left" placeholder="搜索群聊"
					:showAction="false" v-model="keyword"></u-search> -->
			</view>
		</view>
		<view class="list flex align-center justify-center" @click="goNav('/package/group/msg?targetId='+item.id)"
			v-for="(item,index) in newUserList" :key="index">
			<view class="list-box flex align-center justify-between">
				<view class="list-box-l flex align-center">
					<view
						style="background-color: #cccccc;border-radius: 4rpx;padding: 4rpx;width: 90rpx;height: 90rpx;"
						class="list-box-l-img flex flex-wrap">
						<image style="width: 30rpx;height: 30rpx;" class="list-box-l-imgs"
							v-for="(ite,ind) in item.avatarList" :src="ite?ite:'/static/logo.png'" mode="aspectFill">
						</image>
					</view>

					<view class="list-box-l-info">
						<view class="list-box-l-info-name">
							{{item.name?item.name:'IM用户发起的群聊'}}
						</view>
					</view>
				</view>
			</view>
		</view>
		<empty v-if="newUserList.length == 0" contont="暂无群聊" />
	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty'
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow,
		onPullDownRefresh
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const newUserList = reactive([]);
	const keyword = ref('');
	onShow(() => {
		getCrowdList();
	});
	onPullDownRefresh(() => {
		getCrowdList();
	});
	//搜索
	const search = () => {
		getCrowdList()
	};
	//获取我的群聊列表
	const getCrowdList = () => {
		let data = {
			name: keyword.value
		}
		proxy.$http.getT('/app/group/getMyGroupList', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				newUserList.splice(0, newUserList.length, ...res.data)
			}
		})
	};
	const goNav = (url) => {
		uni.navigateTo({
			url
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
		height: 140rpx;
		background-color: #ffffff;

		.list-box {
			width: 686rpx;
			height: 95rpx;
		}

		.list-box-l {
			image {
				width: 95rpx;
				height: 95rpx;
			}

			.list-box-l-info {
				margin-left: 25rpx;
				max-width: calc(686rpx - 120rpx);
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
		}
	}
</style>