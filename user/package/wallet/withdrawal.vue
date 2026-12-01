<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center justify-between">
				<view class="topInfo-box-l flex align-center">
					<view class="topInfo-box-l-name">
						提现到
					</view>
					<view @click="selectGetClassify" class="topInfo-box-l-txt flex align-center justify-between">
						{{columns[0][currentClass].name}}
						<up-icon style="margin-left: 40rpx;" name="arrow-right" color="#999999" size="14"></up-icon>
					</view>
				</view>
				<!-- <image class="topInfo-box-r" :src="avatar?avatar:'/static/logo.png'" mode="aspectFill"></image> -->
			</view>
		</view>
		<view class="bottomMoney flex align-center justify-center">
			<view class="bottomMoney-box">
				<view class="bottomMoney-box-title">
					金额
				</view>
				<view class="bottomMoney-box-inp">
					<up-input disabledColor="#ffffff" :focus="isFocus" @focus="inpFocus" v-model="amount" fontSize="30"
						border="bottom">
						<template #prefix>
							<view class="bottomMoney-box-inp-txt">
								¥
							</view>
						</template>
					</up-input>

				</view>
				<view class="bottomMoney-box-money flex align-center">
					当前余额¥{{money}}，
					<view @click.stop.prevent="allMoney">全部提现</view>
				</view>
				<view v-if="withdrawalMoney" class="bottomMoney-box-money flex align-center">
					提现手续费{{withdrawalMoney}}%
				</view>
			</view>
		</view>


		<!-- 付款按钮 -->
		<view class="payBtn flex align-center justify-center">
			<view @click="confirmKeyWord" class="payBtn-box flex align-center justify-center">
				提现
			</view>
		</view>
		<!-- 密码输入键盘 -->
		<up-keyboard overlayOpacity="0" @cancel="closeKeyWord" tips="输入金额" @close="closeKeyWord" ref="uKeyboard"
			mode="number" :show="showKeyWord" @change="changeKeyWord" @backspace="backspaceWord"
			@confirm="confirmKeyWord"></up-keyboard>
		<!-- 付款组件 -->
		<walletGetMoneyComponents v-model:showPayMoney="showPayMoney" :payMoney="amount"
			@payMoneyCompleted="payMoneyCompleted" :type="columns[0][currentClass].type" />

		<!-- 提现类型 -->
		<up-picker @confirm="confirmClassify" @cancel="showClassify=false" :show="showClassify" :columns="columns"
			keyName="name"></up-picker>

		<!-- 绑定账户组件 -->
		<bindAccountComp v-model:showAccount="showAccount" :bingAccountInfo="bingAccountInfo"
			:accountType="columns[0][currentClass].type" @accountSetCompleted="accountSetCompleted" />
	</view>
</template>

<script setup>
	import walletGetMoneyComponents from '@/components/walletGetMoneyComponents/walletGetMoneyComponents.vue'
	import bindAccountComp from '@/components/bindAccountComp/bindAccountComp.vue'
	import {
		ref,
		getCurrentInstance,
		reactive
	} from 'vue';
	import {
		onLoad
	} from '@dcloudio/uni-app';
	const {
		proxy
	} = getCurrentInstance();
	//要付款的钱
	const amount = ref('');
	const showKeyWord = ref(false);
	//是否聚焦
	const isFocus = ref(true);
	//通用型
	const avatar = ref('');
	//用户名
	const userName = ref('');
	//是否显示付款组件
	const showPayMoney = ref(false);
	//我的余额
	const money = ref(0);
	//是否显示提现类型
	const showClassify = ref(false);
	//当前提现类型
	const currentClass = ref(0)
	//提现列表
	const columns = reactive([
		[{
			name: '支付宝',
			type: 1
		}, {
			name: '微信',
			type: 2
		}]

	]);
	//账户信息
	const bingAccountList = reactive([]);
	//是否显示绑定账户组件
	const showAccount = ref(false);
	//账户
	const bingAccountInfo = reactive({});
	//提现手续费比例
	const withdrawalMoney = ref(Number(uni.getStorageSync('withdrawalMoney')) * 100);
	onLoad(option => {
		getMyWalletInfo();
		accountSetCompleted();
	});
	//获取一下当前提现账户
	const accountSetCompleted = () => {
		proxy.$http.postJson('/app/withdrawalAccount/page', {}).then(res => {
			if (res.code == 0) {
				if (res.data.records.length > 0) {
					bingAccountList.splice(0, bingAccountList.length, ...res.data.records)
				}
			}
		})
	};
	//确认选择提现方式
	const confirmClassify = (e) => {
		currentClass.value = e.indexs[0]
		showClassify.value = false
	};
	//显示切换提现方式
	const selectGetClassify = () => {
		showClassify.value = true
	};
	//全部提现
	const allMoney = () => {
		console.log(money.value)
		amount.value = money.value
	};
	//获取我的余额
	const getMyWalletInfo = () => {
		proxy.$http.get('/app/wallet/info').then(res => {
			if (res.code == 0) {
				if (res.data.money) {
					money.value = res.data.money.toFixed(2)
				}
			}
		})
	};
	//支付成功的回掉
	const payMoneyCompleted = () => {
		uni.navigateBack();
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
		if (Number(amount.value) <= 0) {
			uni.showToast({
				title: '请输入金额',
				icon: 'none'
			})
			return
		}
		if (Number(amount.value) > Number(money.value)) {
			uni.showToast({
				title: '提现金额不足',
				icon: 'none'
			})
			return
		}

		let classType = columns[0][currentClass.value].type
		//支付宝提现
		if (classType === 1) {
			//判断是否绑定了账户
			//判断一下有没有当前类型账户的信息
			let indexs = bingAccountList.findIndex(item => item.type === classType)
			if (indexs == -1) {
				closeKeyWord();
				showAccount.value = true
				return
			}
		}
		//微信提现
		if (classType === 2) {
			//判断是否绑定了账户
			//判断一下有没有当前类型账户的信息
			let indexs = bingAccountList.findIndex(item => item.type === classType)
			if (indexs == -1) {
				closeKeyWord();
				showAccount.value = true
				return
			}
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
			color: #999999;
			margin-left: 20rpx;
			flex: 1;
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

	.bottomMoney-box-money {
		margin-top: 20rpx;

		view {
			color: #4689FD;
		}
	}
</style>