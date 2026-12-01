<script setup>
	import {
		getCurrentInstance
	} from 'vue';
	const {
		proxy
	} = getCurrentInstance();
	import {
		onLaunch,
		onShow,
		onHide
	} from '@dcloudio/uni-app';

	onLaunch((option) => {
		if (uni.getStorageSync('token')) { //登录了
			if (option.path == 'pages/login/login') {
				uni.reLaunch({
					url: '/pages/index/index'
				})
			}
		} else {
			uni.reLaunch({
				url: '/pages/login/login'
			})
		}
		setInterval(() => {
			if (uni.getStorageSync('token')) {
				//首页未读消息
				proxy.$http.post('/app/history/indexHistoryList').then(res => {
					if (res.code == 0) {
						if (res.data.allUnreadNum > 0) {
							uni.setStorageSync('msgCount', res.data.allUnreadNum)
							uni.setTabBarBadge({
								index: 0,
								text: res.data.allUnreadNum + ''
							})
						} else {
							uni.removeStorageSync('msgCount')
							uni.removeTabBarBadge({
								index: 0
							})
						}
					}
				})
				//新朋友请求
				proxy.$http.getT('/app/index/getFriendNum').then(res => {
					if (res.code == 0) {
						if (res.data > 0) {
							uni.setStorageSync('newFriendNum', res.data)
							uni.setTabBarBadge({
								index: 1,
								text: res.data + ''
							})
						} else {
							uni.removeStorageSync('newFriendNum')
							uni.removeTabBarBadge({
								index: 1
							})
						}
					}
				})
				//好友圈未读
				proxy.$http.getT('/app/index/getPostUnReadNum').then(res => {
					if (res.code == 0) {
						if (res.data > 0) {
							uni.setStorageSync('cliceNum', res.data)
							uni.setTabBarBadge({
								index: 2,
								text: res.data + ''
							})
						} else {
							uni.removeStorageSync('cliceNum')
							uni.removeTabBarBadge({
								index: 2
							})
						}
					}
				})
			} else {
				uni.removeStorageSync('msgCount')
				uni.removeTabBarBadge({
					index: 0
				})
			}
		}, 3000)



		//提现手续费
		proxy.$http.postJson('/app/config/info', {
			key: 'service_fee_rate'
		}).then(res => {
			if (res.code == 0 && res.data.value) {
				uni.setStorageSync('withdrawalMoney', res.data.value)
			}
		})
		// //企业微信客服appid
		// proxy.$http.get('/app/common/type/275').then(res => {
		// 	if (res.code == 0 && res.data.value) {
		// 		uni.setStorageSync('kefuAppId', res.data.value)
		// 	}
		// })
		// //客服类型  328
		// proxy.$http.get('/app/common/type/328').then(res => {
		// 	if (res.code == 0 && res.data.value) {
		// 		uni.setStorageSync('SelKeFu', res.data.value)
		// 	}
		// })
		// //客服电话  329
		// proxy.$http.get('/app/common/type/329').then(res => {
		// 	if (res.code == 0 && res.data.value) {
		// 		uni.setStorageSync('kefuPhone', res.data.value)
		// 	}
		// })
	});
	onShow(() => {
		console.log('onShow')
	});
	onHide(() => {
		console.log('onHide')
	});
</script>

<style lang="scss">
	/*每个页面公共css */
	//uview-plus公共样式
	@import "@/uni_modules/uview-plus/index.scss";
	//自定义公共样式
	@import "@/static/css/main.css";

	page {
		background-color: #F6FAFF;
	}
</style>