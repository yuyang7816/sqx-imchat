<template>
	<view>
		<view class="title flex align-center justify-center">
			<view class="title-box">
				设置金额
			</view>
		</view>
		<view class="money flex align-center justify-center">
			<view class="money-box flex align-center">
				<text>¥</text>
				<up-input placeholder="" :focus="isFocus" @focus="inpFocus" type="digit" fontSize="44" border="none"
					v-model="money"></up-input>
			</view>
		</view>
		<!-- <view class="submitBtn flex align-center justify-center">
			<view @click="saveMoney" class="submitBtn-box flex align-center justify-center">
				确定
			</view>
		</view> -->
		<!-- 密码输入键盘 -->
		<up-keyboard overlayOpacity="0" @cancel="closeKeyWord" tips="输入金额" @close="closeKeyWord" ref="uKeyboard"
			mode="number" :show="showKeyWord" @change="changeKeyWord" @backspace="backspaceWord"
			@confirm="saveMoney"></up-keyboard>
	</view>
</template>

<script setup>
	import {
		ref,
	} from 'vue';
	import {} from '@dcloudio/uni-app'
	const money = ref('');
	const showKeyWord = ref(false);
	const isFocus = ref(true);
	//输入框聚焦
	const inpFocus = () => {
		//隐藏默认键盘
		uni.hideKeyboard();
		//聚焦的时候显示数字键盘
		showKeyWord.value = true
	};
	//关闭软键盘
	const closeKeyWord = () => {
		showKeyWord.value = false
	};
	//输入
	const changeKeyWord = (event) => {
		// 确保 money.value 是字符串类型
		if (typeof money.value !== 'string') {
			money.value = money.value.toString()
		}
		// 如果当前输入是点(.)
		if (event === '.') {
			// 如果money为空，先补0
			if (!money.value) {
				money.value = '0.'
				return
			}
			// 如果已经存在小数点，不再添加
			if (money.value.includes('.')) {
				return
			}
			// 直接添加小数点
			money.value += '.'
			return
		}
		// 如果是数字输入
		if (money.value.includes('.')) {
			// 检查小数点后的位数
			const decimalPart = money.value.split('.')[1]
			if (decimalPart && decimalPart.length >= 2) {
				return // 小数点后已经有两位，不再接受输入
			}
		}
		// 如果是首位0且没有小数点，需要处理
		if (money.value === '0') {
			money.value = event.toString() // 替换掉0
			return
		}
		// 正常添加数字
		money.value += event
	};
	//删除
	const backspaceWord = () => {
		// 删除value的最后一个字符
		if (money.value.length) {
			money.value = money.value.substr(0, money.value.length - 1).toString();
		}
	};
	const saveMoney = () => {
		if (!money.value || money.value == 0) {
			uni.showToast({
				title: '请设置金额',
				icon: 'none'
			})
			return
		}
		uni.$emit('money', money.value)
		uni.navigateBack()
	};
</script>
<style>
	page {
		background-color: #ffffff;
	}
</style>
<style lang="scss" scoped>
	.title {
		width: 100%;
		height: auto;
		padding-top: 40rpx;

		.title-box {
			width: 686rpx;
			height: 100%;
			font-size: 32rpx;
			font-weight: 500;
		}
	}

	.money {
		width: 100%;
		height: auto;
		margin-top: 40rpx;

		.money-box {
			width: 686rpx;
			height: 100%;
			border-bottom: 1px solid #f5f5f5;
			padding: 10rpx 0;

			text {
				font-size: 50rpx;
				font-weight: 500;
				margin-right: 20rpx;
			}
		}
	}

	.submitBtn {
		width: 100%;
		height: auto;
		margin-top: 50%;

		.submitBtn-box {
			width: 300rpx;
			height: 80rpx;
			border-radius: 16rpx;
			background-color: #4689FD;
			color: #ffffff;
		}
	}
</style>