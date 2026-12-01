<template>
	<view style="text-align: left">
		<view v-if="list.length" v-for="(item, index) in list" :key="index" class="item">
			<view>

				<view style="color: #000000;font-size: 28upx;">
					<view style="margin-bottom: 8upx;"> 类型： {{item.title}}</view>
					<view style="margin-bottom: 8upx"> 内容： {{item.content}}</view>
					<view style="margin-bottom: 8upx"> 时间： {{item.createTime?item.createTime:''}}</view>
					<view style="margin-bottom: 8upx;text-align: right;">
						<!-- 提现金额： -->
						<text v-if="item.type==2" style="color: #448AFD;font-size: 32upx;font-weight: 600"> -
							￥{{item.money}}</text>
						<text v-if="item.type==1" style="color: #448AFD;font-size: 32upx;font-weight: 600">+
							￥{{item.money}}</text>
					</view>
				</view>

			</view>
		</view>
		<empty v-if="list.length == 0" contont="暂无明细" />

	</view>
</template>

<script setup>
	import empty from '@/components/empty/empty.vue'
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
	//记录列表
	const list = reactive([]);
	onLoad(() => {
		getList()
	});
	onPullDownRefresh(() => {
		page.value = 1
		getList();
	});
	onReachBottom(() => {
		if (page.value < pages.value) {
			page.value += 1
			getList();
		}
	});
	//获取记录列表
	const getList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			userId: uni.getStorageSync('userId')
		}
		proxy.$http.getT('/app/wallet/fundDetail', data).then(res => {
			uni.stopPullDownRefresh();
			if (res.code == 0) {
				pages.value = res.data.pages
				if (page.value == 1) {
					list.splice(0, list.length, ...res.data.records)
				} else {
					list.push(...res.data.records)
				}
			}
		})
	};
</script>

<style lang='scss' scoped>
	.item {
		background: white;
		padding: 32rpx;
		margin: 32rpx;
		font-size: 28rpx;
		box-shadow: 7px 9px 34px rgba(0, 0, 0, 0.1);
		border-radius: 16upx;
	}
</style>