<template>
	<view class="indexLayout">
		<view class="bg-img">
			<image class="img" src="/static/myImages/yujie.jpg" mode="scaleToFill"></image>
		</view>
		
		<view class="user-center">
			<uni-icons type="contact" size="30"></uni-icons>
			<text>个人中心</text>
		</view>
		
		<view class="infoBox">
			<view class="row1">
				<view class="left">
					<image src="/static/myImages/mini-logo.png" mode="aspectFill"></image>
				</view>
				<view class="right">
					<view>苍穹外卖休息中</view>
					<view>距离1.5km, 配送费6元，预计市场12min</view>
				</view>
			</view>
			<view class="row2">
				<view class="left">
					<view>苍穹外卖为顾客打造专业的大众化美食外送餐饮</view>
					<view>北京市朝阳区新街大道1号</view>
				</view>
				<view class="right">图标</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		onBeforeMount,
		onMounted,
		ref
	} from 'vue';
	import {
		getWXStatusHeight,
		getSafeArea
	} from '../../common/util.js'
	console.log(getWXStatusHeight());
	// console.log(getSafeArea());
</script>

<style lang="scss" scoped>
	.indexLayout {
		position: relative;
		display: flex;
		justify-content: center;
		.bg-img{
			width: 100%;
			height: 150px;
			.img{
				width: 100%;
				height: 100%;
			}
		}
		.user-center{
			position: absolute;
			top:54px;
			width: 100%;
			padding-left: 20px;
		}
		.infoBox{
			border: 1px rebeccapurple solid;
			background-color: aliceblue;
			position: absolute;
			top:100px;
			width: 360px;
			margin: 0 auto;
			.row1{
				border: 1px red solid;
				display: flex;
				justify-content:space-between;
				align-items: center;
				.left{
					flex: 1;
					display: flex;
					justify-content: center;
					align-items: center;
					image{
						width:90rpx;
						height: 90rpx;
					}
				}
				.right{
					flex:6;
				}
			}
			.row2{
				display: flex;
				justify-content: space-between;
				align-items: center;
			}
		}
	}
</style>