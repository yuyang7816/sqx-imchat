<template>
	<view>
		<view class="lists flex align-center justify-center">
			<view class="lists-box">
				<view
					@click="goNav('/package/setting/helpContont?title='+item.helpWordTitle+'&helpWordId='+item.helpWordId)"
					class="lists-box-item flex align-center justify-between" v-for="(item,index) in list" :key="index">
					<view class="lists-box-item-l">
						<view class="lists-box-item-title">
							{{item.helpWordTitle}}
						</view>
						<view class="lists-box-item-contont">
							{{item.helpWordContent}}
						</view>
					</view>
					<up-icon name="arrow-right" color="#999999" size="18"></up-icon>

				</view>
			</view>
		</view>
		<empty v-if="list.length == 0" />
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
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	const list = reactive([]);
	onLoad(option => {
		getList()
	});
	onPullDownRefresh(() => {
		page.value = 1
		getList()
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getList()
		}
	});
	const goNav = (url) => {
		uni.navigateTo({
			url: url
		})
	};
	//使用正则去掉html标签
	const stripHtmlTags = (html) => {
		return html ? html.replace(/<[^>]+>/g, '') : ''
	};
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value
		}
		proxy.$http.postJson('/app/helpWord/page', data).then(res => {
			uni.stopPullDownRefresh()
			if (res.code == 0) {
				pages.value = res.data.pages
				res.data.records.map(item => {
					if (item.helpWordContent) {
						item.helpWordContent = stripHtmlTags(item.helpWordContent)
					}
				})
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.records)
				} else {
					list.push(...res.data.records)
				}
			}
		})
	};
</script>

<style lang="scss">
	.lists {
		width: 100%;
		height: auto;

		.lists-box {
			width: 686rpx;
			height: 100%;
		}

		.lists-box-item {
			width: calc(100% - 40rpx);
			padding: 20rpx;
			background-color: #ffffff;
			border-radius: 24rpx;
			margin-bottom: 20rpx;
		}

		.lists-box-item-l {
			width: 90%;
		}

		.lists-box-item-title {
			font-weight: bold;
		}

		.lists-box-item-contont {
			color: #999999;
			margin-top: 10rpx;
			overflow: hidden;
			text-overflow: ellipsis;
			-webkit-line-clamp: 2;
			display: -webkit-box;
			-webkit-box-orient: vertical;
		}
	}
</style>