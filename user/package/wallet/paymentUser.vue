<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center justify-between">
				<view class="topInfo-box-l">
					<view class="topInfo-box-l-name">
						付款给个人
					</view>
					<view class="topInfo-box-l-txt flex align-center">
						{{userName?userName:'IM用户'}}
						<view class="">
							（测试）
						</view>
					</view>
				</view>
				<image class="topInfo-box-r" :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image>
			</view>
		</view>
		<view class="bottomMoney flex align-center justify-center">
			<view class="bottomMoney-box">
				<view class="bottomMoney-box-title">
					金额
				</view>
				<view class="bottomMoney-box-inp">
					<up-input disabledColor="#ffffff" :focus="isFocus" :disabled="isMoney" @focus="inpFocus"
						v-model="amount" fontSize="30" border="bottom">
						<template #prefix>
							<view class="bottomMoney-box-inp-txt">
								¥
							</view>
						</template>
					</up-input>

				</view>
			</view>
		</view>

		<!-- 付款按钮 -->
		<view v-if="isMoney" class="payBtn flex align-center justify-center">
			<view @click="confirmKeyWord" class="payBtn-box flex align-center justify-center">
				付款
			</view>
		</view>

		<!-- 密码输入键盘 -->
		<up-keyboard overlayOpacity="0" @cancel="closeKeyWord" tips="输入金额" @close="closeKeyWord" ref="uKeyboard"
			mode="number" :show="showKeyWord" @change="changeKeyWord" @backspace="backspaceWord"
			@confirm="confirmKeyWord"></up-keyboard>
		<!-- 设置钱包密码组件 -->
		<walletPassWordComponents @passwordSetCompleted="getMyWalletInfo" v-model:showSetPwd="showSetPwd" />
		<!-- 付款组件 -->
		<walletPayMoneyComponents v-model:showPayMoney="showPayMoney" :payMoney="amount"
			:reciprocalUserId="reciprocalUserId" @payMoneyCompleted="payMoneyCompleted" />
	</view>
</template>

<script setup>
	import walletPassWordComponents from '@/components/walletPassWordComponents/walletPassWordComponents.vue'
	import walletPayMoneyComponents from '@/components/walletPayMoneyComponents/walletPayMoneyComponents.vue'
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
	//对方的userId
	const reciprocalUserId = ref('');
	//要付款的钱
	const amount = ref('');
	const showKeyWord = ref(false);
	//收款人是否设置了金额
	const isMoney = ref(false);
	//是否聚焦
	const isFocus = ref(false);
	//通用型
	const avatar = ref('');
	//用户名
	const userName = ref('');
	//是否显示设置钱包密码弹窗
	const showSetPwd = ref(false);
	//自己是否设置了钱包密码
	const isSetMoneyPwd = ref(false);
	//是否显示付款组件
	const showPayMoney = ref(false);
	onLoad(option => {
		getMyWalletInfo();
		if (option.reciprocalUserId) {
			reciprocalUserId.value = option.reciprocalUserId
			getByUserInfo()
		}
		if (option.amount) {
			isMoney.value = true
			amount.value = option.amount
		} else {
			isFocus.value = true
		}
	});
	//支付成功的回掉
	const payMoneyCompleted = () => {
		uni.navigateBack();
	};
	//获取钱包详情
	const getMyWalletInfo = () => {
		proxy.$http.get('/app/wallet/info').then(res => {
			if (res.code == 0) {
				if (res.data.password) {
					isSetMoneyPwd.value = true
				} else {
					isSetMoneyPwd.value = false
				}
			}
		})
	};
	//获取对方的信息
	const getByUserInfo = () => {
		let data = {
			userId: reciprocalUserId.value
		}
		proxy.$http.get('/app/base/user/getUserInfoById', data).then(res => {
			if (res.code == 0) {
				if (res.data.avatar) {
					avatar.value = res.data.avatar
				}
				if (res.data.userName) {
					userName.value = res.data.userName
				}
			} else {
				uni.showModal({
					content: res.msg,
					title: '提示',
					showCancel: false,
					complete(ret) {
						if (ret.confirm) {
							uni.navigateBack()
						}
					}
				})
			}
		})
	};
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
		// 确保 amount.value 是字符串类型
		if (typeof amount.value !== 'string') {
			amount.value = amount.value.toString()
		}
		// 如果当前输入是点(.)
		if (event === '.') {
			// 如果amount为空，先补0
			if (!amount.value) {
				amount.value = '0.'
				return
			}
			// 如果已经存在小数点，不再添加
			if (amount.value.includes('.')) {
				return
			}
			// 直接添加小数点
			amount.value += '.'
			return
		}
		// 如果是数字输入
		if (amount.value.includes('.')) {
			// 检查小数点后的位数
			const decimalPart = amount.value.split('.')[1]
			if (decimalPart && decimalPart.length >= 2) {
				return // 小数点后已经有两位，不再接受输入
			}
		}
		// 如果是首位0且没有小数点，需要处理
		if (amount.value === '0') {
			amount.value = event.toString() // 替换掉0
			return
		}
		// 正常添加数字
		amount.value += event
	};
	//删除
	const backspaceWord = () => {
		// 删除value的最后一个字符
		if (amount.value.length) {
			amount.value = amount.value.substr(0, amount.value.length - 1).toString();
		}
	};
	//进行转账
	const confirmKeyWord = () => {
		if (!amount.value) {
			uni.showToast({
				title: '请输入金额',
				icon: 'none'
			})
			return
		}
		if (isSetMoneyPwd.value === false) {
			showSetPwd.value = true
			return
		}
		//拉起支付组件
		showPayMoney.value = true
	};
</script>

<style lang="scss">
	page {
		background-color: #ffffff;
	}

	.topInfo {
		width: 100%;
		height: auto;
		padding-top: 20rpx;
		padding-bottom: 90rpx;
		background-color: #F6FAFF;

		.topInfo-box {
			width: 686rpx;
			height: 100%;
		}

		.topInfo-box-r {
			width: 120rpx;
			height: 120rpx;
		}

		.topInfo-box-l-name {
			font-weight: bold;
			font-size: 32rpx;
		}

		.topInfo-box-l-txt {
			font-size: 28rpx;
			margin-top: 10rpx;
			color: #999999;
		}
	}

	.bottomMoney {
		width: 100%;
		height: 400rpx;
		background-color: #ffffff;
		border-radius: 32rpx 32rpx 0 0;
		position: relative;
		margin-top: -30rpx;

		.bottomMoney-box {
			width: 686rpx;
			height: 100%;
			padding-top: 100rpx;

		}

		.bottomMoney-box-title {
			font-size: 28rpx;
		}

		.bottomMoney-box-inp-txt {
			font-size: 70rpx;
			font-weight: 800;
		}
	}

	.payBtn {
		position: fixed;
		right: 32rpx;
		bottom: 300rpx;

		.payBtn-box {
			width: 120rpx;
			height: 120rpx;
			background-color: #4689FD;
			border-radius: 24rpx;
			color: #ffffff;
			font-size: 28rpx;
		}
	}
</style>