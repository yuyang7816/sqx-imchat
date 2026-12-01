<template>
	<view>
		<up-navbar bgColor="#F6FAFF" placeholder :titleStyle="titleStyle" :leftIcon="leftIcon" :title="title"
			:safeAreaInsetTop="true" @rightClick="rightClick">
			<template #right>
				<tipPropComponents v-model:showTopRight="showTopRight" />
			</template>
		</up-navbar>
		<view @click="goNav('/package/friendCircle/friendCircle')" class="itemBox flex align-center justify-center">
			<view class="itemBox-box flex align-center justify-between">
				<view class="itemBox-box-l flex align-center">
					<image src="/static/image/find/pyq.png" mode=""></image>
					好友圈
				</view>
				<view class="flex align-center">
					<up-badge type="error" max="99" :value="cliceNum"></up-badge>
					<up-icon name="arrow-right" color="#283F65" size="18"></up-icon>
				</view>

			</view>
		</view>
		<!-- 遮罩，用于关闭顶部操作弹窗 -->
		<view class="overlayBox" v-if="showTopRight" @click="showTopRight = false"></view>
	</view>
</template>

<script setup>
	import tipPropComponents from '@/components/tipPropComponents/tipPropComponents.vue'
	import {
		ref,
		reactive,
		getCurrentInstance
	} from 'vue';
	import {
		onLoad,
		onShow,
		onHide,
		onPullDownRefresh,
		onReachBottom
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	const leftIcon = ref('');
	const title = ref('发现');
	const titleStyle = reactive({
		fontSize: '32rpx',
		fontWeight: 'bold',
		color: '#283F65'
	});
	//是否显示右上角操作弹窗
	const showTopRight = ref(false);
	const cliceNum = ref(Number(uni.getStorageSync('cliceNum')));
	const timer = ref(null);
	onLoad(option => {
		if (uni.getStorageSync('token')) {
			if (timer.value) {
				clearInterval(timer.value)
				timer.value = null
			} else {
				timer.value = setInterval(() => {
					cliceNum.value = Number(uni.getStorageSync('cliceNum'))
				}, 1000)
			}
		} else {
			clearInterval(timer.value)
			timer.value = null
		}

	});
	onHide(() => {
		//页面隐藏的时候把右上角弹窗隐藏
		showTopRight.value = false
	});
	//点击弹出更多选项弹窗
	const rightClick = () => {
		showTopRight.value = true;
	};
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
</script>

<style lang="scss">
	.visibleTipsBox {
		opacity: 1;
		visibility: visible;
		// transform: scale(1);
		transition: all 0.5s ease-in-out;
		/* 可选：添加放大效果 */
	}

	.hidenTipsBox {
		/* 初始隐藏状态 */
		opacity: 0;
		visibility: hidden;
		/* 添加过渡动画 */
		transition: all 0.5s ease-in-out;
	}


	.itemBox {
		width: 100%;
		height: 120rpx;
		background-color: #FFFFFF;
		margin-top: 20rpx;

		.itemBox-box {
			width: 686rpx;
			height: 100%;

			.itemBox-box-l {
				image {
					width: 58rpx;
					height: 58rpx;
					border-radius: 50%;
					margin-right: 20rpx;
				}

				color: #283F65;
				font-size: 32rpx;
				font-weight: bold;
			}
		}
	}
</style>