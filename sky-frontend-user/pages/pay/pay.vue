<template>
	<view class="payLayout">
		<!-- 头部站位盒子 -->
		<view :style="{height: getMenuButtonRect().top + 'px',width:'100%'}"></view>
		支付页面


		<!-- 底部安全区占位盒子 -->
		<view :style="{height:getSafeArea().bottom + 'px',width:'100%'}"></view>
	</view>
</template>

<script setup>
	import {
		getWXStatusHeight,
		getSafeArea,
		getMenuButtonRect
	} from '../../common/util.js'
</script>

<style lang="scss" scoped>

</style>