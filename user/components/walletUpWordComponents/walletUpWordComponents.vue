<template>
	<view>
		<up-popup :closeOnClickOverlay="false" closeable :round="10" :show="showUpPwd" @close="close" mode="bottom">
			<view class="wallets">
				<view class="title">
					{{title}}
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
	const {
		proxy
	} = getCurrentInstance();
	const show = ref(true);
	const showKeyWord = ref(true);
	//输入框
	const current = ref(0);
	const inpBoxList = reactive(['', '', '', '', '', ''])
	// 修改 emit 名称与 v-model 规范一致
	const emit = defineEmits(['update:showUpPwd'])
	const props = defineProps({
		showUpPwd: {
			type: Boolean,
			default: false
		},
	});
	const title = ref('请输入原密码')
	//旧密码是否校验通过
	const isOldPwd = ref(false);
	//关闭
	const close = () => {
		emit('update:showUpPwd', false)
	};
	const change = (event) => {
		if (current.value == 6) {
			return
		}
		inpBoxList[current.value] = event
		current.value += 1
		if (current.value == 6) {
			console.log(isOldPwd.value)
			//校验旧密码
			if (isOldPwd.value === false) {
				verifyPwa()
			} else { //修改新密码
				setWalletMoney();
			}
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
	//校验支付密码
	const verifyPwa = () => {
		let data = {
			password: inpBoxList.join('')
		}
		proxy.$http.postJson('/app/wallet/checkWalletPassword', data).then(res => {
			if (res.code == 0) {
				if (res.data === true) { //校验通过
					isOldPwd.value = true
					title.value = '设置新支付密码'
				} else { //校验不通过
					uni.showToast({
						title: '原密码不正确',
						icon: 'none'
					})
				}
				resetInputState();
			} else {
				uni.showToast({
					title: res.msg,
					icon: 'none'
				})
				resetInputState();
			}
		})
	};
	//设置钱包密码
	const setWalletMoney = () => {
		let data = {
			password: inpBoxList.join('')
		}
		proxy.$http.postJson('/app/wallet/updateWalletPassword', data).then(res => {
			if (res.code == 0) {
				uni.showToast({
					title: '修改成功'
				})
				close();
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