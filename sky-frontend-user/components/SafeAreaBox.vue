<template>
	<view :style="{
			height:getWindowInfo().bottom + 'px',
			width:'100%',
			}">
	</view>
</template>

<script setup>
	//deprecated
	function getSafeArea() {
		const systemInfo = uni.getSystemInfoSync();
		const {
			safeAreaInsets
		} = systemInfo;
		// console.log("顶部安全距离:", safeAreaInsets.top);
		// console.log("底部安全距离:", safeAreaInsets.bottom);
		
		return safeAreaInsets;
	}
	//新写法
	function getWindowInfo(){
		let windowInfo = uni.getWindowInfo();
		let {safeAreaInsets} = windowInfo;
		// console.log("顶部安全距离:", safeAreaInsets.top);
		// console.log("底部安全距离:", safeAreaInsets.bottom);
		return safeAreaInsets;
	}
// let info = wx.getWindowInfo();
// console.log("info:", info);
// let systemInfo = uni.getSystemInfoSync();
// console.log("systemInfo：", systemInfo);
// let windowInfo = uni.getWindowInfo();
// console.log("windowInfo：", windowInfo);

defineProps({
	bottom:{//底部空盒子
		type:Boolean,
		default: false
	},
	statusBar:{//状态栏空盒子
		type:Boolean,
		default: false
	}
})
</script>

<style lang="scss" scoped>

</style>