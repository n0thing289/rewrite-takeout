<template>
	<view class="look-orderLayout">
		<view class="pageHeader">
			<NavBar
				NavBarTitle="查看订单"
			></NavBar>
		</view>
		<view class="pageBody">
			<!-- 第一栏 -->
			<view class="statusRow">
				<view class="statusText">
					<text>等待商户接单</text>
				</view>
				<view class="btnGroup">
					<button type="default" size="mini">取消订单</button>
					<button type="primary" size="mini">催单</button>
					<button type="default" size="mini">再来一单</button>
				</view>
			</view>
			<!-- 第二栏购物车盒子 -->
			<OrderShopCastList
				:shopcastList="shopcastList"
			></OrderShopCastList>
			<!-- 联系商家 -->
			<button class="callToShop">
				联系商家
			</button>

			<!-- 期望时间, 配送地址 -->
			<view class="expectBox">
				<view class="item">
					<text>期望时间: </text> <text>{{Date.now()}}</text>
				</view>
				<view class="item">
					<text>配送地址: </text> <text>地址111</text>
				</view>
			</view>
		</view>
		
		<view class="pageFooter">
			<SafeAreaBox bottom></SafeAreaBox>
		</view>
	</view>
</template>

<script setup>
	import { onBeforeMount,ref } from 'vue';
	const shopcastList = ref([]);
	onBeforeMount(()=>{
		shopcastList.value = uni.getStorageSync('shopcastList');
	})
</script>

<style lang="scss" scoped>
	@import '../../common/style/CommonStyle.scss';
	.look-orderLayout{
		height: 100vh;
		width:100vw;
		display: flex;
		flex-direction: column;
		.pageHeader{}
		.pageBody{
			flex:1;
			.statusRow{
				@extend .publicStyle;
				padding:20rpx 100rpx;
				margin-top: 20rpx;
				.statusText{
					text-align: center;
					padding-bottom: 20rpx;
					font-weight: bold;
					font-size: large;
				}
				.btnGroup{
					display: flex;
					justify-content: space-evenly;
					align-items: center;
					button:first-child, button:last-child{
						background-color: white !important;
						// border: 1px solid rgba(0, 0, 0, 0.2) !important;
					}
				}
			}
			.callToShop{
				@extend .publicStyle;
				margin: 20rpx auto;
				background-color: white !important;
			}
			.expectBox{
				@extend .publicStyle;
				padding: 40rpx 20rpx;
				
				.item{
					display: flex;
					flex-direction: row;
					column-gap: 40rpx;
					margin-bottom: 20rpx;
				}
				.item:last-child{
					margin-bottom: 0;
				}
			}
		}
		.pageFooter{}
	}
</style>