<template>
	<view class="commit-orderLayout">
		<view class="pageHeader">
			<NavBar
				:NavBarTitle="'提交订单'"
			></NavBar>
		</view>
		<view class="pageBody">
			<!-- 地址栏 -->
			<view class="addressRow">
				<view class="row1" @click="onClickGoToAddressPage">
					<text>请选择收获地址</text>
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
			<view class="shopcastBox">
				<view class="title">
					苍穹餐厅
					<view class="borderBox"></view>
				</view>
				
				<uni-list class="unilist" >
					<!-- 展开更多的完全页面 -->
					<view v-if="isExpandMore">
						<uni-list-item class="item" v-for="item in shopcastList" :key="item" :thumb="item.imgUrl" thumbSize="lg"
							:title="item.name" :note="item.favor + 'x1'">
							<template #footer>
								<view class="footer">
									<text class="rightText">${{item.price}}</text>
								</view>
							</template>
						</uni-list-item>
					</view>
					<!-- 没点击展开更多的省略页面 -->
					<view v-else>
						<uni-list-item class="item" v-for="item in short_shopcastList" :key="item" :thumb="item.imgUrl" thumbSize="lg"
							:title="item.name" :note="item.favor + 'x1'">
							<template #footer>
								<view class="footer">
									<text class="rightText">${{item.price}}</text>
								</view>
							</template>
						</uni-list-item>
					</view>
			
					<!-- 处于展开更多 -->
					<uni-list-item v-if="isExpandMore">
						<template #body>
							<view class="clickMore" @click="onClickExpandMore(false)">
								{{'收起'}}
								<uni-icons class="icon" type="up" size="15"></uni-icons>
							</view>
						</template>
					</uni-list-item>
					<!-- 处于省略 -->
					<uni-list-item v-else-if="!isExpandMore && shopcastList.length>3">
						<template #body>
							<view class="clickMore" @click="onClickExpandMore(true)">
								{{'展开更多'}}
								<uni-icons class="icon" type="down" size="15"></uni-icons>
							</view>
						</template>
					</uni-list-item>
					
					<uni-list-item>
						<template #header>
							<view class="">
								打包费
							</view>
						</template>
						<template #footer>
							<view class="">
								$4
							</view>
						</template>
					</uni-list-item>
					<uni-list-item>
						<template #header>
							<view class="">
								配送费
							</view>
						</template>
						<template #footer>
							<view class="">
								$10
							</view>
						</template>
					</uni-list-item>
					
					<!-- 分割线 -->
					<uni-list-item>
						<template #body>
							<view class="seperateLine"></view>
						</template>
					</uni-list-item>
					<!-- 合计金额 -->
					<uni-list-item>
						<template #footer>
							<view class="totalMenoy">
								<text>合计￥</text>
								<text>999</text>
							</view>
						</template>
					</uni-list-item>
				</uni-list>
			</view>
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
			<ShopCast
				:num="shopcastList.length"
				:totalPrice="999"
				:onClickButton="onGoToPay">
			</ShopCast>
			<view :style="{
				width:'100%',
				height: getSafeArea().bottom + 'px'
			}">
			</view>
		</view>
	
	</view>
</template>

<script setup>
	import {
		computed,
		onBeforeMount,
		ref
	} from 'vue';
	import {
		getWXStatusHeight,
		getSafeArea,
		getMenuButtonRect
	} from '../../common/util.js'
	
	const shopcastList = ref([]);
	const short_shopcastList = computed(() => {
		//过滤出前三个
		let maxLength = 3;
		let shortList = [];
		for (let i = 0; i < maxLength; i++) {
			if (shopcastList.value[i]) //如果有对象才能加入
				shortList.push(shopcastList.value[i]);
		}
		return shortList;
	});
	onBeforeMount(() => {
		//接收上页数据
		shopcastList.value = uni.getStorageSync('ShopCastList');
		console.log(shopcastList.value);
	})
	//点击展开更多事件
	const isExpandMore = ref(false);
	const onClickExpandMore = (value) => {
		isExpandMore.value = value;
		console.log(isExpandMore.value);
		console.log(shopcastList.value);
		console.log(short_shopcastList.value);
	}
	//事件-点击按钮去支付
	const onGoToPay = ()=>{
		
	}
	//事件-点击去选地址页面
	const onClickGoToAddressPage = ()=>{
		uni.navigateTo({
			url:'/pages/address/address'
		})
	}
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
		.pageHeader{

		}
		//页面主体
		.pageBody{
			flex:1;//占满剩余高度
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
			
			//购物车盒子
			.shopcastBox {
				@extend .publicStyle;
				margin: 20rpx auto 0;
			
				.title {
					padding: 20rpx;
			
					.borderBox {
						width: 98%;
						border-bottom: 1px #363636 solid;
						margin: 10rpx auto 0;
					}
				}
			
				.unilist {
					//禁用uni列表组件的边线样式
					:deep(.uni-list--border:after){
						display:none;
					}
					.item {
			
					}
			
					//展开更多
					.clickMore {
						width: 100%;
						height: 100%;
						// border: 1px red solid;
						text-align: center;
						color: #363636;
						padding: 10rpx 0;
						font-size: small;
					}
					
					//分割线
					.seperateLine{
						width:99%;
						border-bottom: 1px #d9d9d9 solid;
						margin:0 auto;
					}
					//合计金额
					.totalMenoy{
						text:first-child{
							font-weight: bold;
						}
						text:last-child{
							font-weight: bold;
							font-size: larger;
						}
					}
				}
			}
			//备注信息栏
			.infoBox{
				@extend .publicStyle;
				margin: 20rpx auto 20rpx;
				
				.footer{
					font-size: small;
					text:first-child{
						padding-right: 10rpx;
					}
				}
			}
		}
		.pageBody::-webkit-scrollbar{
			display: none;
		}
		//页面脚部
		.pageFooter{}
	}
</style>