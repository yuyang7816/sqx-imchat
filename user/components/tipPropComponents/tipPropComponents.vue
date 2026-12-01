<template>
	<view>
		<view class="topRight">
			<image class="topRightImg" src="/static/image/index/indexTopAddIcon.png" mode=""></image>
			<view class="topRight-tipjiantou" :class="showTopRight?'visibleTipsBox':'hidenTipsBox'">

			</view>
			<view class="topRight-tipBox flex justify-center" :class="showTopRight?'visibleTipsBox':'hidenTipsBox'">
				<view @click="goNav('/package/group/userList')" class="topRight-tipBox-item flex align-center">
					<image src="/static/image/index/crowdIcon.png" mode=""></image>
					<text>发起群聊</text>
				</view>
				<view @click="goNav('/package/friend/addFriend')" class="topRight-tipBox-item flex align-center"
					style="margin-top: 36rpx;">
					<image src="/static/image/index/addFriendIcon.png" mode=""></image>
					<text>添加好友</text>
				</view>
				<!-- #ifndef H5 -->
				<view @click="scanCode()" class="topRight-tipBox-item flex align-center" style="margin-top: 36rpx;">
					<image src="/static/image/index/scanCode.png" mode=""></image>
					<text>扫一扫</text>
				</view>
				<!-- #endif -->
				<!-- /package/wallet/paymentCode -->
				<view @click="goNav('/package/wallet/getPaymentCode')" class="topRight-tipBox-item flex align-center"
					style="margin-top: 36rpx;">
					<image src="/static/image/index/moneyCode.png" mode=""></image>
					<text>收款码</text>
				</view>
			</view>
		</view>
		<!-- 遮罩，用于关闭顶部操作弹窗 -->
		<view class="overlayBox" v-if="showTopRight" @click.stop="showHideTopRight(false)"></view>
	</view>
</template>

<script setup>
	import {
		watch,
		defineEmits,
		ref
	} from 'vue';
	// 修改 emit 名称与 v-model 规范一致
	const emit = defineEmits(['update:showTopRight'])
	const props = defineProps({
		showTopRight: {
			type: Boolean,
			default: false
		},
	});
	// 完全由父组件控制
	const showHideTopRight = (data) => {
		// 直接通知父组件状态变更
		emit('update:showTopRight', data)
	};
	//扫一扫
	const scanCode = () => {
		showHideTopRight(false)
		uni.scanCode({
			onlyFromCamera: false,
			scanType: 'qrCode',
			success(ret) {
				if (!ret.result) {
					uni.showToast({
						title: '扫码失败，请重试',
						icon: 'none'
					})
					return
				}
				console.log(ret)
				let ress = decodeURIComponent(ret.result)
				console.log(ress)
				let indexs = ress.indexOf('IM用户客户端')
				if (indexs != -1) { //扫描了个人二维码
					//解码获得用户id
					let byUserId = ress.substring(0, indexs)
					//跳转付款页面
					uni.navigateTo({
						url: '/package/friend/newFriend?byUserId=' + byUserId
					})
					return
				}
				let indexs2 = ress.indexOf('payMoney')
				if (indexs2 != -1) { //扫了收款款码
					let qrCodeArr = ress.split('-')
					//对方的userId
					let reciprocalUserId = qrCodeArr[0];
					//对方要收的金额
					let amount = qrCodeArr[1]
					uni.navigateTo({
						url: '/package/wallet/paymentUser?reciprocalUserId=' + reciprocalUserId +
							'&amount=' + amount
					})
					return
					console.log(qrCodeArr)
				}
				let indexs3 = ress.indexOf('getQrCode')
				if (indexs3 != -1) { //扫了群二维码
					let qrCodeArr = ress.split('-')
					//群聊的id
					let targetId = qrCodeArr[0];
					//跳转加入群聊页面
					uni.navigateTo({
						url: '/package/group/addGroup?targetId=' + targetId
					})
					return
				}

			}
		})
	};
	//跳转
	const goNav = (url) => {
		showHideTopRight(false)
		setTimeout(() => {
			uni.navigateTo({
				url
			})
		}, 50)
	};
</script>

<style lang="scss">
	.topRight {
		padding-right: 10rpx;
		position: relative;

		.topRightImg {
			width: 50rpx;
			height: 50rpx;
			border-radius: 50%;

		}

		.topRight-tipjiantou {
			width: 0;
			height: 0;
			border-left: 20rpx solid transparent;
			border-right: 20rpx solid transparent;
			border-bottom: 20rpx solid #4C4C4C;
			position: absolute;
			right: 14rpx;
			top: 62rpx;
			z-index: 120;
		}

		.topRight-tipBox {
			width: 325rpx;
			// height: 310rpx;
			padding: 30rpx 0;
			border-radius: 16rpx;
			background-color: #4C4C4C;
			position: absolute;
			top: 44px;
			right: 0;
			z-index: 120;
			flex-direction: column;

			.topRight-tipBox-item {
				margin-left: 40rpx;

				image {
					width: 56rpx;
					height: 56rpx;
					margin-right: 30rpx;
				}

				text {
					color: #FFFFFF;
					font-size: 32rpx;
					font-weight: 500;
				}
			}
		}
	}

	.hidenTipsBox {
		/* 初始隐藏状态 */
		opacity: 0;
		visibility: hidden;
		/* 添加过渡动画 */
		transition: all 0.5s ease-in-out;
	}

	.visibleTipsBox {
		opacity: 1;
		visibility: visible;
		// transform: scale(1);
		transition: all 0.5s ease-in-out;
		/* 可选：添加放大效果 */
	}

	.overlayBox {
		position: fixed;
		top: 0;
		left: 0;
		width: 100%;
		height: 100vh;
		z-index: 10;
	}
</style>