<template>
	<view>
		<up-navbar bgColor="#ffffff" :title="title" placeholder :safeAreaInsetTop="true" @leftClick="leftClick">
			<template #right>
				<view @click="deleteImgs">
					<up-icon name="trash" color="#999999" size="25"></up-icon>
				</view>
			</template>
		</up-navbar>
		<swiper class="swiperBox" @change="change" :current="current" :indicator-dots="false" :autoplay="false"
			:interval="3000" :duration="1000">
			<swiper-item class="swiperBox-item" v-for="(item,index) in imgInfo" :key="index">
				<image style="width: 100%;" :src="item" mode="widthFix"></image>
			</swiper-item>
		</swiper>
	</view>
</template>

<script setup>
	import {
		ref,
		reactive
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const title = ref('')
	const imgInfo = reactive([]);
	const current = ref(0);
	onLoad(option => {
		if (option.imgInfo) {
			current.value = JSON.parse(option.imgInfo).index
			imgInfo.splice(0, 0, ...JSON.parse(option.imgInfo).imgList)
			title.value = (current.value + 1) + '/' + imgInfo.length
			console.log(imgInfo)
		}
	});
	const leftClick = () => {
		uni.navigateBack()
	};
	const change = ({
		detail
	}) => {
		console.log(detail)
		current.value = detail.current
		title.value = (current.value + 1) + '/' + imgInfo.length
	};
	const deleteImgs = () => {
		uni.showModal({
			title: '提示',
			content: '确认删除这张图片吗？',
			complete(ret) {
				if (ret.confirm) {
					uni.$emit('deleteImg', current.value)
					uni.navigateBack()
				}
			}
		})
	};
</script>

<style lang="scss">
	.swiperBox {
		width: 100%;
		height: calc(100vh - 44px);

		.swiperBox-item {
			width: 100%;

			image {
				width: 100%;
			}
		}
	}
</style>