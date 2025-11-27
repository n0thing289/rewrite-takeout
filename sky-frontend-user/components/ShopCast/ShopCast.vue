<template>
	<!-- 购物车结算 -->
	<view class="ShopCastLayout">
		<view class="left" @click="onOpenShopCastPopup">
			<uni-badge type='error' :text="num" absolute="rightTop" :max-num='99'>
				<uni-icons type="cart-filled" size="45" color="white"></uni-icons>
			</uni-badge>
		</view>
		<view class="center">
			${{totalPrice}} <br />
			免配送费
		</view>
		<view class="right">
			<button class="goToPayBtn" @click="onClickButton">去结算</button>
		</view>
	</view>
</template>

<script setup>
	defineProps({
		num: { //购物车里的数量
			type: Number,
			default: 0
		},
		totalPrice: { //结算购物车金额
			type: Number,
			default: 0
		},
		onOpenShopCastPopup:{//点击购物车图标，弹出购物车弹出层
			type: Function,
			default: ()=>{console.log('default:onOpenShopCastPopup')}
		},
		onClickButton:{//传入函数给按钮
			type: Function,
			default: ()=>{console.log('default:onClickButton')}
		}
	})
</script>

<style lang="scss" scoped>
	.ShopCastLayout {
		display: flex;
		justify-content: space-between;
		align-items: center;
		// background-color: white;
		padding: 10rpx 0 10rpx;
		background-color: rgba(23, 23, 23,1);
		.left {
			padding-left: 20rpx;
		}

		.center {
			flex: 1;
			padding-left: 40rpx;
			color: whitesmoke;
		}

		.right {
			padding-right: 20rpx;

			.goToPayBtn {
				width: 200rpx;
				background-color: #f8d36b;
				color: white;
				font-weight: normal;
				border-radius: 50px;
				height: 70rpx;
				line-height: 70rpx;
			}
		}
	}
</style>