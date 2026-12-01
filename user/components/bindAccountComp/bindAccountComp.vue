<template>
	<view>
		<up-popup zIndex="100" :closeOnClickOverlay="false" closeable :round="10" :show="showAccount" @close="close"
			mode="bottom">
			<view class="wallets">
				<view class="title">
					绑定{{accountType===1?'支付宝':'微信'}}账户
				</view>
				<view class="bindForms">
					<up-form labelPosition="left" :model="from" ref="form">
						<up-form-item labelWidth="100" label="账户名称" prop="accountName" :borderBottom="true">
							<up-input v-model="from.accountName" placeholder="请输入账户名称" border="none"></up-input>
						</up-form-item>
						<up-form-item style="margin-top: 40rpx;" v-if="accountType === 1" labelWidth="100" label="账户账号"
							prop="accountNumber" :borderBottom="true">
							<up-input v-model="from.accountNumber" placeholder="请输入账户账号" border="none"></up-input>
						</up-form-item>
					</up-form>
				</view>
				<view v-if="accountType === 2" class="upImgs flex align-center justify-center">
					<view class="upImgs-box flex align-center justify-center">
						<image @click="upLoadImg" :src="qrCode?qrCode:'/package/static/wallet/bingQrCode.png'"
							mode="aspectFill"></image>
					</view>
				</view>
				<view class="submitBten flex align-center justify-center">
					<view v-if="!typeId" @click="saveAccount" class="submitBten-box flex align-center justify-center">
						确认绑定
					</view>
					<view v-if="typeId" @click="updataAccount" class="submitBten-box flex align-center justify-center">
						修改绑定
					</view>
				</view>

			</view>
		</up-popup>

	</view>
</template>

<script setup>
	import {
		reactive,
		ref,
		getCurrentInstance,
		watch
	} from 'vue';
	import config from '../../common/config';
	const {
		proxy
	} = getCurrentInstance();
	// 修改 emit 名称与 v-model 规范一致
	const emit = defineEmits(['update:showAccount'])
	const props = defineProps({
		showAccount: {
			type: Boolean,
			default: false
		},
		//账户类型 1:支付宝 2:微信
		accountType: {
			type: Number,
			default: 1
		},
		//账户信息
		bingAccountInfo: {
			type: Object,
			default: {}
		}
	});
	//表单
	const from = reactive({
		accountName: '', //账户名称
		accountNumber: '', //账号
	});
	//当前已经绑定账户的id
	const typeId = ref('');
	const qrCode = ref('');
	watch(() => props.bingAccountInfo, (newVal) => {
		if (newVal.accountName) {
			from.accountName = newVal.accountName
		}
		if (newVal.accountNumber) {
			if (newVal.type === 1) {
				from.accountNumber = newVal.accountNumber
			} else {
				qrCode.value = newVal.accountNumber
			}
		}
		if (newVal.id) {
			typeId.value = newVal.id
		}
	}, {
		deep: true,
		immediate: true
	});
	//上传图片
	const upLoadImg = () => {
		uni.chooseImage({
			count: 1, //默认9
			sizeType: ['original', 'compressed'], //可以指定是原图还是压缩图，默认二者都有
			sourceType: ['album'], //从相册选择
			success: function(res) {
				uni.showLoading({
					title: '上传中...'
				});
				uni.uploadFile({
					url: config.APIHOST + '/file/upload',
					// url: 'https://jiaoyu.xianmxkj.com/sqx_fast/alioss/upload', //仅为示例，非真实的接口地址
					filePath: res.tempFilePaths[0],
					name: 'file',
					success: uploadFileRes => {
						uni.hideLoading();
						let url = JSON.parse(uploadFileRes.data);
						console.log(url)
						qrCode.value = url.data.path

					}
				});
			}
		});
	};
	//关闭
	const close = () => {
		from.accountName = ''; //账户名称
		from.accountNumber = ''; //账号
		//当前已经绑定账户的id
		typeId.value = '';
		qrCode.value = '';
		emit('update:showAccount', false)
		emit('accountSetCompleted')
	};
	//修改绑定
	const updataAccount = () => {
		if (!from.accountName) {
			uni.showToast({
				title: '请输入账户名称',
				icon: 'none'
			})
			return
		}
		if (props.accountType === 1) {
			if (!from.accountNumber) {
				uni.showToast({
					title: '请输入账户账号',
					icon: 'none'
				})
				return
			}
		} else {
			if (!qrCode.value) {
				uni.showToast({
					title: '请上传微信收款码',
					icon: 'none'
				})
				return
			}
		}
		uni.showModal({
			title: '提示',
			content: '请确认账户名称跟账号正确',
			confirmText: '确认',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						accountName: from.accountName,
						accountNumber: props.accountType === 1 ? from.accountNumber : qrCode.value,
						type: props.accountType,
						id: typeId.value
					}
					uni.showLoading({
						title: '绑定中...'
					})
					proxy.$http.postJson('/app/withdrawalAccount/update', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '修改成功'
							})
							close();
						} else {
							uni.hideLoading()
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})

	};
	//绑定账号
	const saveAccount = () => {
		if (!from.accountName) {
			uni.showToast({
				title: '请输入账户名称',
				icon: 'none'
			})
			return
		}
		if (props.accountType === 1) {
			if (!from.accountNumber) {
				uni.showToast({
					title: '请输入账户账号',
					icon: 'none'
				})
				return
			}
		} else {
			if (!qrCode.value) {
				uni.showToast({
					title: '请上传微信收款码',
					icon: 'none'
				})
				return
			}
		}

		uni.showModal({
			title: '提示',
			content: '请确认账户名称跟账号正确',
			confirmText: '确认',
			complete(ret) {
				if (ret.confirm) {
					let data = {
						accountName: from.accountName,
						accountNumber: props.accountType === 1 ? from.accountNumber : qrCode.value,
						type: props.accountType
					}
					uni.showLoading({
						title: '绑定中...'
					})
					proxy.$http.postJson('/app/withdrawalAccount/save', data).then(res => {
						if (res.code == 0) {
							uni.hideLoading()
							uni.showToast({
								title: '绑定成功'
							})
							close();
						} else {
							uni.hideLoading()
							uni.showToast({
								title: res.msg,
								icon: 'none'
							})
						}
					})
				}
			}
		})
	};
</script>

<style lang="scss" scoped>
	.wallets {
		width: 100%;
		height: auto;
		padding-bottom: 60rpx;
	}

	.title {
		width: 100%;
		font-size: 32rpx;
		font-weight: bold;
		text-align: center;
		margin-top: 30rpx;
	}

	.bindForms {
		padding: 0 120rpx;
		margin-top: 40rpx;
	}

	.submitBten {
		margin-top: 40rpx;

		.submitBten-box {
			width: 500rpx;
			height: 80rpx;
			border-radius: 16rpx;
			background-color: #448AFD;
			color: #ffffff;
		}
	}

	.upImgs {
		margin-top: 40rpx;

		.upImgs-box {
			width: 500rpx;
			height: 500rpx;

			image {
				width: 500rpx;
				height: 500rpx;

			}
		}
	}
</style>