<template>
	<view class="NavBarLayout">
		<!-- 头部站位盒子 -->
		<view :style="{height: getMenuButtonRect().top + 'px',width:'100%'}" class="bg"></view>
		<!-- 头部提交订单导航条 -->
		<view class="top bg" :style="{height: getMenuButtonRect().height+'px'}">
			<uni-icons class="icon" type="back" size="30" :color="fontColor" @click="onClickGoBack"></uni-icons>
			<text class="text" :style="{color: fontColor}">{{NavBarTitle}}</text>
			<view class="emptyBox"></view>
		</view>
		<view class="bg" style="width: 100%;height: 5px;">
		</view>
	</view>
</template>

<script setup>
	import {
		getMenuButtonRect
	} from '../../common/util';
	//接收数据
	defineProps({
		NavBarTitle:{
			type: String,
			default: 'default NavBarTitle'
		},
		fontColor:{
			type: String,
			default: 'white'
		}
	})
	//返回上一页的事件
	const onClickGoBack = () => {
		try {
			uni.navigateBack();
		} catch (e) {
			uni.redirectTo({
				url: '/pages/index/index'
			})
		}
	}
</script>

<style lang="scss" scoped>
	.NavBarLayout{
		//背景色
		.bg {
			background-color: rgba(51, 51, 51, 1);
		}
		//头部导航栏样式
		.top {
			// height: fit-content;
			width: 100%;
			color: white;
			display: flex;
			justify-content: space-between;
			align-items: center;
			padding: 20rpx;
		
			.icon {
				flex: 1;
			}
		
			.text {
				flex: 1;
				text-align: center;
				font-size: large;
			}
		
			.emptyBox {
				flex: 1;
			}
		}
	}
</style>