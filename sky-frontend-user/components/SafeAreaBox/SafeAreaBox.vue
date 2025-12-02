<template>
	<!-- 底部站位盒子 -->
	<view v-if="bottom" :style="{
			height:getWindowInfo().bottom + 'px',
			width:'100%',
			}">
	</view>
	<view v-if="statusBar" :style="{
			height:getWindowInfo().top + 'px',
			width:'100%',
			}">
	</view>
	<!-- 屏幕最上边的到胶囊按钮的距离 -->
	<view v-if="topToWxbtn" :style="{
			height:getMenuButtonRect().top + 'px',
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
	//获取微信按钮的各种尺寸
	function getMenuButtonRect(){
		const menuButtonInfo = wx.getMenuButtonBoundingClientRect()
		/**
			{
				bottom: 83
				height: 32
				left: 296
				right: 383
				top: 51 //胶囊按钮距离最上面的边距
				width: 87
			}
		 */
		return menuButtonInfo;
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
	},
	topToWxbtn:{//胶囊按钮距离最上面的边距
		type:Boolean,
		default: false
	}
})
</script>

<style lang="scss" scoped>

</style>