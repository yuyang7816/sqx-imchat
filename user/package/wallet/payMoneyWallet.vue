<template>
	<view>
		<view class="topInfo flex align-center justify-center">
			<view class="topInfo-box flex align-center justify-between">
				<view class="topInfo-box-l flex align-center">
					<view class="topInfo-box-l-name">
						充值方式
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
			</view>
		</view>


		<!-- 付款按钮 -->
		<view class="payBtn flex align-center justify-center">
			<view @click="confirmKeyWord" class="payBtn-box flex align-center justify-center">
				充值
			</view>
		</view>
		<!-- 密码输入键盘 -->
		<up-keyboard overlayOpacity="0" @cancel="closeKeyWord" tips="输入金额" @close="closeKeyWord" ref="uKeyboard"
			mode="number" :show="showKeyWord" @change="changeKeyWord" @backspace="backspaceWord"
			@confirm="confirmKeyWord"></up-keyboard>
		<!-- 提现类型 -->
		<up-picker @confirm="confirmClassify" @cancel="showClassify=false" :show="showClassify" :columns="columns"
			keyName="name"></up-picker>
	</view>
</template>

<script setup>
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
	//要充值的钱
	const amount = ref('');
	const showKeyWord = ref(false);
	//是否聚焦
	const isFocus = ref(true);
	//是否显示提现类型
	const showClassify = ref(false);
	//当前提现类型
	const currentClass = ref(0)
	//提现列表
	const columns = reactive([]);
	onLoad(() => {
		// #ifdef APP
		columns.splice(0, columns.length, [{
			name: '支付宝',
			type: 1
		}, {
			name: '微信',
			type: 2
		}])
		// #endif
		// #ifdef H5
		let ua = navigator.userAgent.toLowerCase();
		if (ua.indexOf('micromessenger') !== -1) {
			columns.splice(0, columns.length, [{
				name: '微信',
				type: 2
			}])
		} else {
			columns.splice(0, columns.length, [{
				name: '支付宝',
				type: 1
			}])
		}

		// #endif
	});
	//确认选择提现方式
	const confirmClassify = (e) => {
		currentClass.value = e.indexs[0]
		showClassify.value = false
	};
	//显示切换提现方式
	const selectGetClassify = () => {
		showClassify.value = true
	}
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
		if (amount.value <= 0) {
			uni.showToast({
				title: '请输入金额',
				icon: 'none'
			})
			return
		}
		let classType = columns[0][currentClass.value].type
		uni.showLoading({
			title: '支付中...'
		})
		if (classType === 1) { //支付宝充值
			let data = {
				businessType: 'recharge',
				redirectUri: '/package/wallet/wallet',
				amount: amount.value,
				aliPayParam: {
					clientId: 'sys_h5_domain'
				},
			}
			// #ifdef H5
			data.tradeType = 'WEB'
			proxy.$http.postJson('/app/base/alipay/wapPay', data).then(res => {
				if (res.code == 0) {
					uni.hideLoading()
					const div = document.createElement('div')
					div.innerHTML = res.data //此处form就是后台返回接收到的数据
					document.body.appendChild(div)
					document.forms[0].submit()
				} else {
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
			// #endif
			// #ifdef APP
			data.tradeType = 'APP'
			proxy.$http.postJson('/app/base/alipay/appPay', data).then(res => {
				if (res.code == 0) {
					isCheckPay(res.code, 'alipay', res.data);
				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
			// #endif

		} else { //微信充值
			let data = {
				businessType: 'recharge',
				redirectUri: '/package/wallet/wallet',
				amount: amount.value,
				wxPayParam: {
					clientId: 'sys_h5_domain'
				},
			}
			// #ifdef H5
			data.wxPayParam.tradeType = 'JSAPI'
			// #endif
			// #ifdef APP
			data.wxPayParam.tradeType = 'APP'
			// #endif
			proxy.$http.postJson('/app/base/wxpay/pay', data).then(res => {
				if (res.code == 0) {
					// #ifdef H5
					callPay(res.data);
					// #endif
					// #ifdef APP
					isCheckPay(res.code, 'wxpay', JSON.stringify(res.data));
					// #endif

				} else {
					uni.hideLoading()
					uni.showToast({
						title: res.msg,
						icon: 'none'
					})
				}
			})
		};
		const callPay = (response) => {
			if (typeof WeixinJSBridge === "undefined") {
				if (document.addEventListener) {
					document.addEventListener('WeixinJSBridgeReady', onBridgeReady(response), false);
				} else if (document.attachEvent) {
					document.attachEvent('WeixinJSBridgeReady', onBridgeReady(response));
					document.attachEvent('onWeixinJSBridgeReady', onBridgeReady(response));
				}
			} else {
				onBridgeReady(response);
			}
		};
		const onBridgeReady = (response) => {
			if (!response.package) {
				return;
			}
			console.log(response, '++++++++')
			WeixinJSBridge.invoke(
				'getBrandWCPayRequest', {
					"appId": response.appid, //公众号名称，由商户传入
					"timeStamp": response.timestamp, //时间戳，自1970年以来的秒数
					"nonceStr": response.noncestr, //随机串
					"package": response.package,
					"signType": response.signType, //微信签名方式：
					"paySign": response.sign //微信签名
				},
				function(res) {
					console.log(res, '/*-/*-/*-')
					if (res.err_msg === "get_brand_wcpay_request:ok") {
						// 使用以上方式判断前端返回,微信团队郑重提示：
						//res.err_msg将在用户支付成功后返回ok，但并不保证它绝对可靠。
						uni.showLoading({
							title: '支付成功'
						});
						setTimeout(function() {
							uni.hideLoading();
							uni.navigateBack()
						}, 1000);
					} else {
						uni.hideLoading();
					}
					WeixinJSBridge.log(response.err_msg);
				}
			);
		};
		const isCheckPay = (status, name, order) => {
			if (status == 0) {
				setPayment(name, order);
			} else {
				uni.hideLoading();
				uni.showToast({
					title: '支付信息有误',
					icon: 'none'
				});
			}
		};
		const setPayment = (name, order) => {
			console.log('*-*-*')
			uni.requestPayment({
				provider: name,
				orderInfo: order, //微信、支付宝订单数据
				success: function(res) {
					console.log(res)
					uni.hideLoading();
					uni.showLoading({
						title: '支付成功'
					});
					setTimeout(() => {
						uni.navigateBack()
					})
				},
				fail: function(err) {
					console.log(err)
					uni.hideLoading();
				},
				complete() {
					uni.hideLoading();
				}
			});
		};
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
</style>