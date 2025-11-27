function getWXStatusHeight() {
	// 获取距上
	const barTop = wx.getSystemInfoSync().statusBarHeight
	// 获取胶囊按钮位置信息
	const menuButtonInfo = wx.getMenuButtonBoundingClientRect()
	// console.log("menuButtonInfo: ",menuButtonInfo);
	// 获取导航栏高度
	const barHeight = menuButtonInfo.height + (menuButtonInfo.top - barTop) * 2
	let barWidth = menuButtonInfo.width
	return {
		barHeight,
		barTop,
		barWidth
	}
}
//获取安全距离边边的距离
function getSafeArea() {
	const systemInfo = uni.getWindowInfo();
	const {
		safeAreaInsets
	} = systemInfo;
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
export {
	getWXStatusHeight,
	getSafeArea,
	getMenuButtonRect
}

// ————————————————
// 版权声明：本文为CSDN博主「Lulu_yo」的原创文章，遵循CC 4.0 BY-SA版权协议，转载请附上原文出处链接及本声明。
// 原文链接：https://blog.csdn.net/Lulu_yo/article/details/133644117