<template>
	<view class="commited-orderLayout">
		<view class="pageHeader">
			<NavBar NavBarTitle="提交成功"></NavBar>
		</view>
		<view class="pageBody">
			<uni-icons type="checkbox-filled" size="80" color="rgba(75, 233, 162,1)"></uni-icons>
			<text>下单成功</text>
			<view>预计 <uni-dateformat :date="expectFinishTime" format="hh:mm"></uni-dateformat> 送达</view>
			<text>后厨一开始疯狂备餐中，请耐心等待</text>
			<view class="btnRow">
				<button type="default" @click="onClickGoToIndexPage">返回首页</button>
				<button type="primary" @click="onClickGoToLookOrder">查看订单</button>
			</view>

		</view>
		<view class="pageFooter">
		</view>
	</view>
</template>

<script setup>
	
	import { onBeforeMount, ref } from 'vue';
	import { timestampToTime } from '../../common/util.js';
	const expectFinishTime = ref();
	
	//事件-点击返回首页
	const onClickGoToIndexPage = ()=>{
		uni.navigateTo({
			url:'/pages/index/index'
		})
	}
	//事件-点击跳转查看订单
	const onClickGoToLookOrder = ()=>{
		uni.navigateTo({
			url:'/pages/order/look-order'
		})
	}
	onBeforeMount(()=>{
		//预计时间
		let ssTimestamp = 1000 * 60 * 10;
		expectFinishTime.value = Date.now() + ssTimestamp;
	})
</script>

<style lang="scss" scoped>
	.commited-orderLayout {
		height: 100vh;
		width: 100vw;
		.pageHeader {
			
		}
		.pageBody {
			padding-top: 300rpx;
			display: flex;
			flex-direction: column;
			justify-content: center;
			align-items: center;
			row-gap: 20rpx;
			.btnRow{
				display: flex;
				column-gap: 20rpx;
			}
		}

		.pageFooter {}
	}
</style>