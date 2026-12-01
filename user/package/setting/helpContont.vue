<template>
	<view class="agreement">
		<view v-if="title" class="title">
			{{title}}
		</view>
		<up-parse :content="contont"></up-parse>
	</view>
</template>

<script setup>
	import {
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const helpWordId = ref('');
	const contont = ref();
	const title = ref('');
	onLoad(option => {
		if (option.title) {
			title.value = option.title
			uni.setNavigationBarTitle({
				title: option.title
			})
		}
		if (option.helpWordId) {
			helpWordId.value = option.helpWordId
			getContont();
		}
	});
	//获取协议内容
	const getContont = () => {
		let data = {
			helpWordId: helpWordId.value
		}
		proxy.$http.postJson('/app/helpWord/info', data).then(res => {
			if (res.code == 0) {
				contont.value = res.data.helpWordContent
			}
		})
	};
</script>

<style lang="scss" scoped>
	.agreement {
		padding: 32rpx;
	}

	.title {
		font-size: 32rpx;
		font-weight: bold;
		color: #333333;
		margin-bottom: 30rpx;
	}
</style>