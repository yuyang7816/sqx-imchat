<template>
	<view>
		<up-navbar bgColor="#ffffff" leftIconColor="#283F65" :title="title" :titleStyle="titleStyle" placeholder
			:safeAreaInsetTop="true" @leftClick="leftClick">
			<template #right>
				<view @click="goNav('/package/msg/byUserInfo?back=1&byUserId='+byUserId)">
					<up-icon name="more-dot-fill" color="#283F65" size="28"></up-icon>
				</view>

			</template>
		</up-navbar>
		<!-- 中间聊天内容 -->
		<view class="recordList flex align-center justify-center">
			<view class="recordList-box">
				<scroll-view :scroll-into-view="'myItem'+scrollIntoView" refresher-enabled
					@refresherrefresh="refresherrefresh" :refresher-triggered="refresherTriggered"
					@touchstart="hideDrawer" scroll-y="true" class="recordList-scroll">
					<view :id=" 'myItem'+item.id" class="recordList-scroll-items" v-for="(item,index) in msgList"
						:key="index">
						<view class="recordList-scroll-time">
							{{item.createTime}}
						</view>
						<!-- 对方的消息 -->
						<view class="recordList-scroll-item flex align-start" v-if="item.targetId ==userId">
							<!-- 头像 -->
							<image @click="goNav('/package/msg/byUserInfo?back=1&byUserId='+byUserId)"
								class="recordList-scroll-item-avatar"
								:src="item.senderAvatar?item.senderAvatar:'/static/logo.png'" mode="aspectFill"></image>
							<!-- 文字 -->
							<view @longpress="copyText(item.content)" v-if="item.type === 1"
								class="recordList-scroll-item-contont">
								{{item.content}}
							</view>
							<!-- 图片 -->
							<image v-if="item.type === 3" @click="prewImg(item.content)"
								style="width: 200rpx;margin: 0 0 0 20rpx;" :src="item.content" mode="widthFix">
							</image>
							<!-- 表情 -->
							<image v-if="item.type === 2" @click="prewImg(item.content)"
								style="width: 8.4vw;height: 8.4vw;;margin: 0 0 0 20rpx;"
								:src="APIEMOJIURL+''+item.content" mode="">
							</image>
						</view>
						<!-- 我的消息 -->
						<view class="recordList-scroll-item flex align-start justify-end" v-else>
							<!-- 文字 -->
							<view @longpress="copyText(item.content)" v-if="item.type === 1"
								class="recordList-scroll-item-contont"
								style="margin: 0 20rpx 0 0;background-color: #4286FA;color: #ffffff;border-radius: 35rpx 35rpx 0rpx 35rpx;">
								{{item.content}}
							</view>
							<!-- 图片 -->
							<image v-if="item.type === 3" @click="prewImg(item.content)"
								style="width: 200rpx;margin: 0 20rpx 0 0;" :src="item.content" mode="widthFix">
							</image>
							<!-- 表情 -->
							<image v-if="item.type === 2" @click="prewImg(item.content)"
								style="width: 8.4vw;height: 8.4vw;;margin: 0 20rpx 0 0;"
								:src="APIEMOJIURL+''+item.content" mode="">
							</image>
							<!-- 头像 -->
							<image class="recordList-scroll-item-avatar"
								:src="item.senderAvatar?item.senderAvatar:'/static/logo.png'" mode="aspectFill"></image>
						</view>
					</view>

				</scroll-view>
			</view>
		</view>
		<!-- 底部聊天 -->
		<!-- <view class="bottomInp flex align-center justify-center">
			<view class="bottomInp-box flex align-center justify-between">
				<image class="bottomInp-box-icon" src="/package/static/msg/video.png" mode="aspectFill"></image>
				<view class="bottomInp-box-inp flex align-center">
					<up-input placeholder="请输入消息..." border="none" v-model="contont" confirmType="send"></up-input>
				</view>
				<image class="bottomInp-box-icon" src="/package/static/msg/emoji.png" mode="aspectFill"></image>
				<image class="bottomInp-box-icon" src="/package/static/msg/moreTool.png" mode="aspectFill"></image>
			</view>
		</view> -->
		<!-- 抽屉栏 -->
		<!-- discard -->
		<view class="popup-layer" :class="popupLayerClass" @touchmove.stop.prevent="">
			<!-- 表情 -->
			<swiper class="emoji-swiper" indicator-active-color="#cccccc" :class="{hidden:hideEmoji}"
				indicator-dots="true" duration="150">
				<swiper-item v-for="(page1,pid) in emojiList" :key="pid">
					<!-- @tap="setChatSave(4,em.url)" -->
					<view @click="sendMsgIcon(2,em.url)" v-for="(em,eid) in page1" :key="eid">
						<!-- <image src="../../static/emoji/100.gif" mode="widthFix"></image> -->
						<image mode="widthFix" :src="APIEMOJIURL+''+em.url"></image>
					</view>
				</swiper-item>
			</swiper>
			<!-- 更多功能 相册-拍照-红包 -->
			<view class="more-layer" :class="{hidden:hideMore}">
				<view class="list" style="color: #000000;">
					<!-- 上传图片 -->
					<view style="margin-bottom: 20rpx;">
						<!-- @click="chooseImage(['album'])" -->
						<view @click="chooseImage" class="box">
							<view class="icon tupian2"></view>
						</view>
						<view style="width: 100%;text-align: center;">上传图片</view>
					</view>
					<!-- #ifdef H5 || APP -->
					<!-- 语音 -->
					<!-- <view style="margin-bottom: 20rpx;">
						<view class="box" @tap="sendCallVideo(1)">
							<image src="../../static/images/voice/audioCall.png" mode=""
								style="width: 76rpx;height: 76rpx;">
							</image>
						</view>
						<view style="width: 100%;text-align: center;">语音</view>
					</view> -->
					<!-- 视频 -->
					<!-- <view style="margin-bottom: 20rpx;">
						<view class="box" @tap="sendCallVideo(2)">
							<image src="../../static/images/voice/videoCall.png" mode=""
								style="width: 76rpx;height: 76rpx;">
							</image>
						</view>
						<view style="width: 100%;text-align: center;">视频</view>
					</view> -->
					<!-- #endif -->
					<!-- 常用语 -->
					<!-- <view style="margin-bottom: 20rpx;">
						<view class="box" @tap="showChangYongSelect">
							<view class="icon jianpan"></view>
						</view>
						<view style="width: 100%;text-align: center;">常用语句</view>
					</view> -->
					<!-- 添加常用语或自动回复内容 -->
					<!-- <view style="margin-bottom: 20rpx;">
						<view class="box" @tap="goAdd">
							<view class="icon add"></view>
						</view>
						<view style="width: 100%;text-align: center;">添加语句</view>
					</view> -->
					<!-- <view style="margin-bottom: 20rpx;">
						<view class="box" @tap="goMapss">
							<image src="/static/logo.png" mode="" style="width: 76rpx;height: 76rpx;">
							</image>
						</view>
						<view style="width: 100%;text-align: center;">发送位置</view>
					</view> -->
					<view>
						<!-- @tap="goHistory" -->
						<view class="box"
							@click="goNav('/package/group/chathistory?targetId='+byUserId+'&targetType=1')">
							<view class="icon chehui"></view>
						</view>
						<view style="width: 100%;text-align: center;">聊天记录</view>
					</view>
				</view>
			</view>
		</view>
		<!-- 底部输入栏 -->
		<!-- discard -->
		<view class="input-box" :class="popupLayerClass" @touchmove.stop.prevent="">
			<!-- H5下不能录音，输入栏布局改动一下 -->
			<!-- #ifndef H5 -->
			<view class="voice">
				<view class="icon" :class="isVoice?'jianpan':'yuyin'" @tap="switchVoice"></view>
			</view>
			<!-- #endif -->
			<view class="textbox">
				<view class="voice-mode" :class="[isVoice?'':'hidden',recording?'recording':'']"
					@touchstart="voiceBegin" @touchmove.stop.prevent="voiceIng" @touchend="voiceEnd"
					@touchcancel="voiceCancel">{{voiceTis}}</view>
				<view class="text-mode" :class="isVoice?'hidden':''">
					<view class="box">
						<!-- @confirm='setChatSave(1)' -->
						<input confirm-type="send" @confirm="sendMsg" style="color: #000000; flex: 1;"
							auto-height="true" v-model="contont" @focus="textareaFocus" />
					</view>
				</view>
			</view>

			<!-- #ifdef H5 -->
			<view class="em" @tap="chooseEmoji">
				<view class="icon biaoqing"></view>
			</view>
			<!-- #endif -->
			<view class="more" @tap="showMore">
				<view class="icon add"></view>
			</view>
			<!-- @tap='setChatSave(1)' -->
			<!-- <view class="send" :class="isVoice?'hidden':''">
				<view class="btn">发送</view>
			</view> -->
		</view>
		<!-- 录音UI效果 -->
		<view class="record" :class="recording?'':'hidden'">
			<view class="ing" :class="willStop?'hidden':''">
				<view class="icon luyin2"></view>
			</view>
			<view class="cancel" :class="willStop?'':'hidden'">
				<view class="icon chehui"></view>
			</view>
			<view class="tis" :class="willStop?'change':''">{{recordTis}}</view>
		</view>
	</view>
</template>

<script setup>
	const RECONNECT_INTERVAL = 3000; // 延迟3秒后进行重连
	const HEARTBEAT_INTERVAL = 20000; // 每20秒发送一次心跳消息
	import config from "/common/config.js"
	import {
		ref,
		reactive,
		getCurrentInstance,
		nextTick
	} from 'vue';
	import {
		onShow,
		onLoad,
		onUnload
	} from '@dcloudio/uni-app';
	import emojiData from '/common/emoji.json'
	const {
		proxy
	} = getCurrentInstance();
	const title = ref('');
	const titleStyle = reactive({
		fontSize: '32rpx',
		fontWeight: 'bold',
		color: '#283F65'
	});
	//消息记录
	const msgList = reactive([]);
	//我输入的消息
	const contont = ref('');
	//对方的userId
	const byUserId = ref('');
	//是否录音中
	const recording = ref(false);



	// 抽屉参数
	const popupLayerClass = ref('');
	//表情定义
	const hideEmoji = ref(true);
	const emojiList = reactive(emojiData.emojiList);
	// more参数
	const hideMore = ref(true);
	const isVoice = ref(false);
	const initPoint = reactive({
		identifier: 0,
		Y: 0
	});
	//录音相关参数
	// #ifndef H5
	//H5不能录音
	const RECORDER = ref(uni.getRecorderManager());
	// #endif
	const willStop = ref(false);
	const recordTis = ref('手指上滑 取消发送');
	const voiceTis = ref('按住 说话');
	//是否打开链接
	const isOpen = ref(false);
	//心跳定时器
	const socketTimer = ref(null);
	//分页配置
	const page = ref(1);
	const pages = ref(1);
	const limit = ref(10);
	//我的userid
	const userId = ref(uni.getStorageSync('userId'));
	//当前位置标识
	const scrollIntoView = ref(null);
	//刷新
	const refresherTriggered = ref(false)
	//表情域名前缀
	const APIEMOJIURL = ref(config.APIEMOJI)
	onLoad(option => {
		if (option.byUserId) {
			byUserId.value = option.byUserId
			getByUserInfo()
			getMsgList()
		}

		//链接scoket
		connect();
	});
	onShow(() => {
		if (byUserId.value) {
			getByUserInfo();
			getMsgList()
		}
	});
	onUnload(() => {
		//离开页面的时候关闭scoket，清除定时器
		uni.closeSocket()
		uni.hideLoading()
		clearInterval(socketTimer.value)
		socketTimer.value = null
	});

	//复制消息
	const copyText = (data) => {
		if (!data) {
			return
		}
		uni.setClipboardData({
			data: data,
			success() {
				uni.showToast({
					title: '已复制到剪贴板',
					icon: 'none'
				})
			}
		})
	};
	//预览图片
	const prewImg = (img) => {
		uni.previewImage({
			urls: [img],
			current: 1
		})
	};
	//上传图片
	const chooseImage = () => {
		goInBottom()
		uni.chooseImage({
			success: (ret) => {
				let token = uni.getStorageSync('token');
				uni.uploadFile({
					url: config.APIHOST + '/file/upload', //真实的接口地址
					// url: 'https://newwap.dzgqb.com/sqx_fast/alioss/upload', //真实的接口地址
					filePath: ret.tempFilePaths[0],
					header: {
						token: token
					},
					name: 'file',
					success: uploadFileRes => {
						let url = JSON.parse(uploadFileRes.data);
						sendMsgIcon(3, url.data.path);
					}
				});
			},
		})
	};
	//获取对方的用户信息
	const getByUserInfo = () => {
		let data = {
			userId: byUserId.value
		}
		proxy.$http.getT('/app/friend/info', data).then(res => {
			if (res.code == 0) {
				if (res.data.remark) {
					title.value = res.data.remark
					uni.setNavigationBarTitle({
						title: res.data.remark
					})
				} else if (res.data.userName) {
					title.value = res.data.userName
					uni.setNavigationBarTitle({
						title: res.data.userName
					})
				} else {
					title.value = 'IM用户'
					uni.setNavigationBarTitle({
						title: 'IM用户'
					})
				}
			}
		})
	};
	//加载更多聊天记录
	const refresherrefresh = () => {
		refresherTriggered.value = true
		if (page.value < pages.value) {
			page.value += 1
			getMsgList();
		} else {
			setTimeout(() => {
				refresherTriggered.value = false
			}, 500)

		}
	};
	//滚动到最底部
	const goInBottom = () => {
		page.value = 1
		if (msgList.length > 0) {
			setTimeout(() => {
				scrollIntoView.value = msgList[msgList.length -
						1]
					.id
			}, 100)
		}
	};
	//获取消息记录
	const getMsgList = () => {
		let data = {
			page: page.value,
			limit: limit.value,
			targetType: 1,
			targetId: byUserId.value
		}
		proxy.$http.getT('/app/history/page', data).then(res => {
			if (res.code == 0) {
				pages.value = res.data.pages
				let arr = res.data.records
				arr.reverse();
				if (page.value == 1) {
					msgList.splice(0, msgList.length, ...arr)
					if (msgList.length > 0) {
						nextTick(() => {
							setTimeout(() => {
								scrollIntoView.value = msgList[msgList.length -
										1]
									.id
							}, 100)
						})
					}
				} else {
					//先记录一下当前的id
					let viewId = JSON.parse(JSON.stringify(msgList[0].id))
					// msgList = [...arr, ...msgList]
					msgList.splice(0, msgList.length, ...arr, ...msgList);
					nextTick(() => {
						refresherTriggered.value = false
						scrollIntoView.value = viewId
					})
				}
			}
		})
	};
	/**
	 * 发消息（表情/图片）
	 * @type {type} 2:表情 3:图片
	 */
	const sendMsgIcon = (type, url) => {
		goInBottom();
		let data = {
			targetId: byUserId.value,
			messageType: type,
			targetType: 1,
			content: url
		}
		uni.sendSocketMessage({
			data: JSON.stringify(data),
			success: (res) => {
				setTimeout(() => {
					//隐藏抽屉
					hideDrawer()
					// that.getMyBusinessCardList();
					page.value = 1
					getMsgList();
				}, 50)

			},
			fail(err) {
				console.log(err, '走这里了');
			}
		})

	};
	//发消息（文本）
	const sendMsg = () => {
		if (!contont.value) {
			uni.showToast({
				title: '请输入消息内容',
				icon: 'none'
			})
			return
		}
		let data = {
			targetId: byUserId.value,
			messageType: 1,
			targetType: 1,
			content: contont.value
		}
		uni.sendSocketMessage({
			data: JSON.stringify(data),
			success: (res) => {
				setTimeout(() => {
					console.log('发送了')
					// that.getMyBusinessCardList();
					page.value = 1
					getMsgList();
				}, 50)

			},
			fail(err) {
				console.log(err, '走这里了');
			}
		})
		contont.value = ''
	};
	//链接scoket
	const connect = () => {
		uni.showLoading({
			title: '连接中...'
		})
		uni.connectSocket({
			url: config.WSHOST + '?token=' + uni.getStorageSync('token'),
			data() {
				return {
					msg: 'Hello'
				}
			},
			header: {
				'content-type': 'application/json',
				'token': uni.getStorageSync('token'),
			},
			method: 'GET',
			success(res) {
				// 这里是接口调用成功的回调，不是连接成功的回调，请注意
			},
			fail(err) {
				// 这里是接口调用失败的回调，不是连接失败的回调，请注意
			}
		})
		uni.onSocketOpen((res) => {
			uni.hideLoading()
			isOpen.value = true;
			//开启心跳机制
			startHeartbeat()
		})
		uni.onSocketError((err) => {
			uni.hideLoading()
			//如果连接异常那么把状态设置为false
			isOpen.value = false;
			//并尝试进行重连
			reconnect();
		})
		uni.onSocketMessage((res) => {
			if (res.data == 'ping' || res.data == 'pong') { //如果是心跳回推则不进行处理
				return
			}
			//获取消息
			page.value = 1
			getMsgList();
			// let data = JSON.parse(res.data)
			// console.log(data)
			// if (data.code == 500) {
			// 	uni.showModal({
			// 		title: '提示',
			// 		content: data.message,
			// 		showCancel: false,
			// 		confirmColor: '#3868FF'
			// 	})
			// } else {
			// 	//获取消息
			// 	page.value = 1
			// 	getMsgList();
			// }
			// console.log('onMessage', JSON.parse(res.data).code)
		})
		uni.onSocketClose((res) => {
			uni.hideLoading()
			isOpen.value = false;
			//链接关闭的时候也尝试进行重连
			// that.reconnect();
		})
	};
	//开启心跳机制
	const startHeartbeat = () => {
		// ping 这里是和后端约定好的值，我们发送给后端，后端再把这个值返给我们
		// 目的就是让后端知道我们一直在
		const heartbeatMsg = 'ping';
		const sendHeartbeat = () => {
			if (isOpen.value) {
				console.log('发送HeartBeat')
				uni.sendSocketMessage({
					data: heartbeatMsg,
				}).catch(error => {
					console.log('发送心跳消息失败:', error);
					//发送消息失败则进行重新链接
					connect();
				});
			}
		};
		socketTimer.value = setInterval(sendHeartbeat, HEARTBEAT_INTERVAL);
	};
	// 开始重连
	const reconnect = () => {
		if (!isOpen.value) {
			clearTimeout(socketTimer.value);
			socketTimer.value = setTimeout(() => {
				console.log('开始重连...');
				connect();
			}, RECONNECT_INTERVAL);
		}
	};
	// 选择表情
	const chooseEmoji = () => {
		goInBottom()
		hideMore.value = true;
		if (hideEmoji.value) {
			hideEmoji.value = false;
			openDrawer();
		} else {
			hideDrawer();
		}
	};
	//获取焦点，如果不是选表情ing,则关闭抽屉
	const textareaFocus = () => {
		goInBottom()
		if (popupLayerClass.value == 'showLayer' && hideMore.value == false) {
			hideDrawer();
		}
	};
	// 录音被打断
	const voiceCancel = () => {
		recording.value = false;
		voiceTis.value = '按住 说话';
		recordTis.value = '手指上滑 取消发送'
		willStop.value = true; //不发送录音
		RECORDER.value.stop(); //录音结束
	};
	// 结束录音
	const voiceEnd = (e) => {
		if (!recording.value) {
			return;
		}
		recording.value = false;
		voiceTis.value = '按住 说话';
		recordTis.value = '手指上滑 取消发送'
		RECORDER.value.stop(); //录音结束
	};
	// 录音中(判断是否触发上滑取消发送)
	const voiceIng = (e) => {
		if (!recording.value) {
			return;
		}
		let touche = e.touches[0];
		//上滑一个导航栏的高度触发上滑取消发送
		if (initPoint.Y - touche.clientY >= uni.upx2px(100)) {
			willStop.vlaue = true;
			recordTis.value = '松开手指 取消发送'
		} else {
			willStop.vlaue = false;
			recordTis.value = '手指上滑 取消发送'
		}
	};
	// 录音开始
	const voiceBegin = (e) => {
		if (e.touches.length > 1) {
			return;
		}
		initPoint.Y = e.touches[0].clientY;
		initPoint.identifier = e.touches[0].identifier;
		RECORDER.value.start({
			format: "mp3"
		}); //录音开始,
	};
	//更多功能(点击+弹出)
	const showMore = () => {
		isVoice.value = false;
		hideEmoji.value = true;
		if (hideMore.value) {
			hideMore.value = false;
			openDrawer();
		} else {
			hideDrawer();
		}
	};
	// 切换语音/文字输入
	const switchVoice = () => {
		hideDrawer();
		isVoice.value = isVoice.value ? false : true;
	};
	// 打开抽屉
	const openDrawer = () => {
		popupLayerClass.value = 'showLayer';
	};
	// 隐藏抽屉
	const hideDrawer = () => {
		popupLayerClass.value = '';
		setTimeout(() => {
			hideMore.value = true;
			hideEmoji.value = true;
		}, 150);
	};
	//跳转
	const goNav = (url) => {
		uni.navigateTo({
			url
		})
	};
	//返回
	const leftClick = () => {
		uni.navigateBack()
	};
</script>

<style lang="scss">
	@import "../static/msg/css/style.scss";

	.recordList {
		width: 100%;
		height: calc(100vh - 44px - 110rpx);

		.recordList-box {
			width: 686rpx;
			height: 100%;
			// background-color: red;
		}

		.recordList-scroll {
			width: 100%;
			height: 100%;
			padding-bottom: 40rpx;
		}

		.recordList-scroll-items {
			width: 100%;
			margin-top: 20rpx;
		}

		.recordList-scroll-items:last-child {
			margin-bottom: 20rpx;
		}

		.recordList-scroll-time {
			width: fit-content;
			text-align: center;
			background-color: #FFFFFF;
			border-radius: 8rpx;
			padding: 16rpx 20rpx;
			color: #9BA5B8;
			font-size: 24rpx;
			margin: 0 auto;
			margin-bottom: 40rpx;
		}

		.recordList-scroll-item {
			width: 100%;
			height: auto;

			.recordList-scroll-item-avatar {
				width: 80rpx;
				height: 80rpx;
				border-radius: 50%;
			}

			.recordList-scroll-item-contont {
				margin: 0 0 0 20rpx;
				max-width: calc(100% - 100rpx - 52rpx);
				padding: 20rpx 26rpx;
				background-color: #ffffff;
				border-radius: 35rpx 35rpx 35rpx 0rpx;
				word-break: break-all;
				color: #283F65;
			}
		}
	}

	.bottomInp {
		width: 100%;
		height: 110rpx;
		background-color: #ffffff;
		position: fixed;
		left: 0;
		bottom: 0;

		.bottomInp-box {
			width: 686rpx;
			height: 70rpx;

			.bottomInp-box-icon {
				width: 56rpx;
				height: 56rpx;
			}

			.bottomInp-box-inp {
				width: calc(450rpx - 40rpx);
				height: 100%;
				background-color: #F6FAFF;
				border-radius: 8rpx;
				padding: 0 20rpx;
			}
		}
	}
</style>