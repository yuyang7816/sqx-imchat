<template>
	<view class="agreement">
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
	const type = ref('');
	const contont = ref();
	onLoad(option => {
		if (option.title) {
			uni.setNavigationBarTitle({
				title: option.title
			})
		}
		if (option.type) {
			type.value = option.type
			getContont();
		}
	});
	//获取协议内容
	const getContont = () => {
		let data = {
			key: type.value
		}
		proxy.$http.postJson('/app/config/info', data).then(res => {
			if (res.code == 0 && res.data.value) {
				contont.value = res.data.value
			}
		})
	};
</script>

<style lang="scss" scoped>
	.agreement {
		padding: 32rpx;
	}
</style>