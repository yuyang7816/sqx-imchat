<template>
	<view>
		<up-popup :closeOnClickOverlay="false" closeable :round="10" :show="showPayMoney" @close="close" mode="bottom">
			<view class="wallets">
				<view class="title">
					付款
				</view>
				<view class="money">
					<text>¥</text>
					{{payMoney}}
				</view>
				<view class="inpBox flex align-center justify-between">
					<view class="inpBox-item flex align-center justify-center" v-for="(item,index) in inpBoxList"
						:key="index">
						<!-- {{item}} -->
						{{item!==''?'·':''}}
					</view>
				</view>
				<!-- 自定义输入键盘 -->
				<view class="keword">
					<u-number-keyboard :random="false" @backspace="backspace" @change="change" mode="number"
						:dotDisabled="true"></u-number-keyboard>
				</view>

			</view>
		</up-popup>

	</view>
</template>

<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance
	} from 'vue';
	import {
		amount
	} from '../../uni_modules/uview-plus/libs/function/test';
	const {
		proxy
	} = getCurrentInstance();
	const show = ref(true);
	const showKeyWord = ref(true);
	//输入框
	const current = ref(0);
	const inpBoxList = reactive(['', '', '', '', '', ''])
	// 修改 emit 名称与 v-model 规范一致
	const emit = defineEmits(['update:showPayMoney'])
	const props = defineProps({
		showPayMoney: {
			type: Boolean,
			default: false
		},
		//支付的金额
		payMoney: {
			type: String,
			default: '',
		},
		//对方的userid
		reciprocalUserId: {
			type: String,
			default: '',
		}
	});
	//关闭
	const close = () => {
		emit('update:showPayMoney', false)
		emit('payMoneyCompleted')
	};
	const change = (event) => {
		if (current.value == 6) {
			return
		}
		inpBoxList[current.value] = event
		current.value += 1
		if (current.value == 6) {
			payWalletMoney();
			return
		}
	};
	const backspace = () => {
		if (current.value == 0) {
			return
		}
		inpBoxList[current.value - 1] = ''
		current.value -= 1
		console.log(current.value)
	};
	//进行付款
	const payWalletMoney = () => {
		let data = {
			amount: props.payMoney,
			reciprocalUserId: props.reciprocalUserId,
			password: inpBoxList.join('')
		}
		proxy.$http.postJson('/app/wallet/payWithQrCode', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '支付成功'
				})
				setTimeout(() => {
					close();
				}, 1000)
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
				resetInputState();
			}
		})
	};
	//重置输入的密码
	const resetInputState = () => {
		inpBoxList.splice(0, inpBoxList.length, ...['', '', '', '', '', '']);
		current.value = 0
	};
</script>

<style lang="scss" scoped>
	.wallets {
		width: 100%;
		height: auto;
	}

	.title {
		width: 100%;
		font-size: 32rpx;
		font-weight: bold;
		text-align: center;
		margin-top: 30rpx;
	}

	.money {
		font-size: 60rpx;
		margin-top: 30rpx;
		text-align: center;
		font-weight: bold;

		text {
			font-size: 34rpx;
			font-weight: 500;
		}
	}

	.inpBox {
		height: 100rpx;
		padding: 0 100rpx;
		margin-top: 50rpx;

		.inpBox-item {
			width: 80rpx;
			height: 80rpx;
			background-color: #f5f5f5;
			border-radius: 4rpx;
			font-size: 100rpx;
			font-weight: bold;
		}
	}

	.keword {
		margin-top: 20rpx;
	}
</style>