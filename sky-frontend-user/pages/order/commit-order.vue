<template>
	<view class="commit-orderLayout">
		<view class="pageHeader">
			<NavBar :NavBarTitle="'提交订单'"></NavBar>
		</view>
		<view class="pageBody">
			<!-- 地址栏 -->
			<view class="addressRow">
				<view class="row1" @click="onClickGoToAddressPage">
					<text v-if="!currentAddress.address">请选择收获地址</text>
					<AddressCard v-else isSimply
						:data="currentAddress"
						>
					</AddressCard>
					<uni-icons class="icon" type="forward" size="15"></uni-icons>
				</view>
				<view class="row2">
					<text>立即送出</text>
					<view>
						<text class="time">21:09送达</text>
						<uni-icons class="icon" type="forward" size="15"></uni-icons>
					</view>
				</view>
			</view>
			<!-- 展示购物车 -->
			<OrderShopCastList
				:shopcastList="shopcastList"
			></OrderShopCastList>
			<!-- 备注信息栏 -->
			<view class="infoBox">
				<uni-list>
					<!-- 第一栏 -->
					<uni-list-item>
						<template #header>
							<text>备注</text>
						</template>
						<template #footer>
							<view class="footer">
								<text>推荐使用无接触配送</text>
								<uni-icons type="forward" size="15"></uni-icons>
							</view>
						</template>
					</uni-list-item>
					<!-- 第二栏 -->
					<uni-list-item>
						<template #header>
							<text>餐具数量</text>
						</template>
						<template #footer>
							<view class="footer">
								<text>已在店选择，无需餐具</text>
								<uni-icons type="forward" size="15"></uni-icons>
							</view>
						</template>
					</uni-list-item>
					<!-- 第三栏 -->
					<uni-list-item>
						<template #header>
							<view class="header">

							</view>
							<text>发票</text>
						</template>
						<template #footer>
							<view class="footer">
								<text>请联系商家提供</text>
							</view>
						</template>
					</uni-list-item>
				</uni-list>
			</view>
		</view>
		<!-- 购物车一栏 同时也是底栏 -->
		<view class="pageFooter">
			<ShopCast :num="shopcastList.length" :totalPrice="999" :onClickButton="onGoToPay">
			</ShopCast>
			<SafeAreaBox bottom></SafeAreaBox>
		</view>

	</view>
</template>

<script setup>
	import {
		computed,
		onBeforeMount,
		onBeforeUnmount,
		ref
	} from 'vue';
	import {
		getWXStatusHeight,
		getSafeArea,
		getMenuButtonRect
	} from '../../common/util.js'
	import {
		onShow
	} from '@dcloudio/uni-app'

	const shopcastList = ref([]);
	// const short_shopcastList = computed(() => {
	// 	//过滤出前三个
	// 	let maxLength = 3;
	// 	let shortList = [];
	// 	for (let i = 0; i < maxLength; i++) {
	// 		if (shopcastList.value[i]) //如果有对象才能加入
	// 			shortList.push(shopcastList.value[i]);
	// 	}
	// 	return shortList;
	// });
	//
	const currentAddress = ref({});
	onBeforeMount(() => {
		//接收上页数据
		shopcastList.value = uni.getStorageSync('ShopCastList');
		// console.log(shopcastList.value);
	})

	// //点击展开更多事件
	// const isExpandMore = ref(false);
	// const onClickExpandMore = (value) => {
	// 	isExpandMore.value = value;
	// 	console.log(isExpandMore.value);
	// 	console.log(shopcastList.value);
	// 	console.log(short_shopcastList.value);
	// }
	//事件-点击按钮去支付
	const onGoToPay = () => {
		uni.showModal({
			title: '提示',
			content: '支付成功',
			success: () => {
				uni.navigateTo({
					url:'/pages/order/commited-order'
				})
			}
		})
	}
	//事件-点击去选地址页面
	const onClickGoToAddressPage = () => {
		uni.navigateTo({
			url: '/pages/address/address',
		})
	}
	//事件-接收地址管理数据
	uni.$on('acceptAddressData', (address) => {
		currentAddress.value = address;
		console.log("接收地址管理数据:", currentAddress.value);
	})
	//声明周期-销毁注销全局事件监听器
	onBeforeUnmount(() => {
		uni.$off('acceptAddressData');
	})
</script>

<style lang="scss" scoped>
	@import '@/common/style/CommonStyle.scss';

	.commit-orderLayout {
		height: 100vh;
		width: 100vw;
		display: flex;
		flex-direction: column;
		justify-content: flex-start;
		align-items: inherit;

		//页面头部
		.pageHeader {}

		//页面主体
		.pageBody {
			flex: 1; //占满剩余高度
			overflow: auto;

			//地址栏样式
			.addressRow {
				// border: 1px red solid;
				@extend .publicStyle;
				margin: 20rpx auto 0;

				.row1,
				.row2 {
					padding: 20rpx;
					display: flex;
					justify-content: space-between;
					align-items: center;
				}

				.row1 {
					font-size: large;
					color: rgba(225, 178, 111, 1);
				}

				.row2 {
					.time {
						color: rgba(225, 178, 111, 1);
					}

					.icon {
						padding-left: 20rpx;
					}
				}
			}

			

			//备注信息栏
			.infoBox {
				@extend .publicStyle;
				margin: 20rpx auto 20rpx;

				.footer {
					font-size: small;

					text:first-child {
						padding-right: 10rpx;
					}
				}
			}
		}

		.pageBody::-webkit-scrollbar {
			display: none;
		}

		//页面脚部
		.pageFooter {}
	}
</style>