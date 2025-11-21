<template>
	<view class="indexLayout pageBg">
		<view :style="{height: getMenuButtonRect().top + 'px',width:'100%'}"></view>

		<view class="user-center" :style="{height:getMenuButtonRect().height + 'px',width:'100%'}">
			<uni-icons type="contact" size="30"></uni-icons>
			<text>个人中心</text>
		</view>

		<view class="infoBox">
			<view class="row1">
				<view class="left">
					<image src="/static/myImages/mini-logo.png" mode="aspectFill"></image>
				</view>
				<view class="right">
					<view style="display: flex;align-items: center;">
						<view class="shopName">苍穹外卖</view>
						<text class="status">休息中</text>
					</view>
					<view>距离1.5km, 配送费6元，预计市场12min</view>
				</view>
			</view>
			<view class="row2">
				<view class="left">
					<view>苍穹外卖为顾客打造专业的大众化美食外送餐饮</view>
					<view>北京市朝阳区新街大道1号</view>
				</view>
				<view class="right">
					<uni-icons type="phone-filled" size="30"></uni-icons>
				</view>
			</view>
		</view>

		<view class="body">
			<view class="menu">
				<view :class="activeClassify==item.classify?'activeMenuStyle':''" class="item" v-for="item in dishData"
					:key="item.classify" @click="onClickMenuItem(item)">
					{{item.classify}}
				</view>
			</view>

			<view class="dishes">
				<scroll-view class="scroll" scroll-y enable-flex>
					<view class="dishItem" v-for="item in activeDishesList" :key="item">
						<view class="left">
							<image :src="item.imgUrl" mode="aspectFill"></image>
						</view>
						<view class="right">
							<view class="title">
								{{item.name}}
							</view>
							<view class="detail">
								<view>{{item.detail}}</view>
								<view>月销量{{item.monthSales}}</view>
							</view>
							<view class="footer">
								<text>${{item.price}}</text>
								<button class="btn" type="default" size="mini"
								 hover-class="my-button-hover">选择规格</button>
							</view>
						</view>
					</view>
				</scroll-view>
			</view>
		</view>
		<!-- 底部安全区占位盒子 -->
		<view :style="{height:getSafeArea().bottom + 'px',width:'100%'}"></view>
	</view>
</template>

<script setup>
	import {
		computed,
		onBeforeMount,
		onMounted,
		ref
	} from 'vue';
	import {
		getWXStatusHeight,
		getSafeArea,
		getMenuButtonRect
	} from '../../common/util.js'
	console.log(getWXStatusHeight());
	console.log(getSafeArea());
	//左侧菜单数据
	const dishData = ref([{
			classify: '蜀味烤鱼',
			dishes: [{
					name: '水煮鱼',
					status: '在售',
					price: 40,
					imgUrl: '/static/logo.png',
					detail: "原料：鱼+辣椒+时蔬",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
				{
					name: '蒜香烤鱼',
					status: '在售',
					price: 41,
					imgUrl: "/static/myImages/yujie.jpg",
					detail: "原料：鱼+蒜+时蔬",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
				{
					name: '万州烤鱼',
					status: '在售',
					price: 42,
					imgUrl: '/static/logo.png',
					detail: "原料：鱼+蒜+时蔬",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
			]
		},
		{
			classify: '蜀味牛蛙',
			dishes: [{
					name: '干锅牛蛙',
					status: '在售',
					price: 51,
					imgUrl: "/static/myImages/yujie.jpg",
					detail: "原料：牛蛙",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
				{
					name: '牛蛙火锅',
					status: '在售',
					price: 52,
					imgUrl: '/static/logo.png',
					detail: "原料：牛蛙",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
			]

		},
		{
			classify: '特色蒸菜',
			dishes: [{
				name: '蒸茄子',
				status: '在售',
				price: 61,
				imgUrl: '/static/logo.png',
				detail: "原料：茄子",
				monthSales: 0,
				favor: {
					ladu: ['微辣', '中辣', '中辣']
				}
			}, ]
		},
		{
			classify: '新鲜时蔬',
			dishes: [{
					name: '炒包菜',
					status: '在售',
					price: 71,
					imgUrl: '/static/logo.png',
					detail: "原料：茄子",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
				{
					name: '小白菜',
					status: '在售',
					price: 72,
					imgUrl: '/static/logo.png',
					detail: "原料：白菜",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
				{
					name: '萝卜',
					status: '在售',
					price: 73,
					imgUrl: '/static/logo.png',
					detail: "原料：萝卜",
					monthSales: 0,
					favor: {
						ladu: ['微辣', '中辣', '中辣']
					}
				},
			]
		},
		{
			classify: '传统主食',
			dishes: [{
					name: '米饭',
					status: '在售',
					price: 90,
					imgUrl: '/static/logo.png',
					detail: "原料：米饭",
					monthSales: 0,
				},
				{
					name: '面条',
					status: '在售',
					price: 91,
					imgUrl: '/static/logo.png',
					detail: "原料：面条",
					monthSales: 0,
				},
				{
					name: '馒头',
					status: '在售',
					price: 92,
					imgUrl: '/static/logo.png',
					detail: "原料：馒头",
					monthSales: 0,
				},
			]
		},
		{
			classify: '酒水饮料',
			dishes: [{
					name: '百威啤酒',
					status: '在售',
					price: 5,
					imgUrl: '/static/logo.png',
					detail: "啤酒",
					monthSales: 0,
					favor: {
						size: ['大', '中', '小', '一打']
					}
				},
				{
					name: '七喜',
					status: '在售',
					price: 3,
					imgUrl: '/static/logo.png',
					detail: "七喜",
					monthSales: 0,
					favor: {
						size: ['大', '中', '小', '一打']
					}
				},
				{
					name: '冰红茶',
					status: '在售',
					price: 3,
					imgUrl: '/static/logo.png',
					detail: "冰红茶",
					monthSales: 0,
					favor: {
						size: ['大', '中', '小', '一打']
					}
				},
			]
		},
		{
			classify: '汤类',
			dishes: [{
					name: '紫菜蛋花汤',
					status: '在售',
					price: 41,
					imgUrl: '/static/logo.png',
					detail: "紫菜蛋花汤",
					monthSales: 0,
					favor: {
						size: ['大份', '中份', '小份']
					}
				},
				{
					name: '客家瘦肉汤',
					status: '在售',
					price: 41,
					imgUrl: '/static/logo.png',
					detail: "客家瘦肉汤",
					monthSales: 0,
					favor: {
						size: ['大份', '中份', '小份']
					}
				},
				{
					name: '鸡汤来咯',
					status: '在售',
					price: 41,
					imgUrl: '/static/logo.png',
					detail: "鸡汤来咯",
					monthSales: 0,
					favor: {
						size: ['大份', '中份', '小份']
					}
				},
			]
		},
	]);
	//
	const activeClassify = ref('');
	const activeDishesList = computed(() => {
		let arr = dishData.value.filter((dish => {
			return dish.classify === activeClassify.value
		}));
		if (arr.length != 0) return arr[0].dishes;
		return [];
	});
	const onClickMenuItem = (item) => {
		console.log(item);
		activeClassify.value = item.classify;
		console.log(activeDishesList.value);
	}
</script>

<style lang="scss" scoped>
	.pageBg {
		background-image: url('/static/myImages/yujie.jpg');
		background-repeat: no-repeat;
		background-size: 100% 300rpx;
	}

	.indexLayout {
		width: 100vw;
		height: 100vh;
		display: flex;
		flex-direction: column;
		justify-content: space-between;
		align-content: space-between;
		// background-color: white;
		.bg-img {
			width: 100%;
			height: 200rpx;

			.img {
				width: 100%;
				height: 100%;
			}
		}

		//个人中心
		.user-center {
			// flex:1;
			width: 100%;
			padding-left: 20rpx;
			display: flex;
			justify-content: flex-start;
			align-items: center;
		}

		//信息框
		.infoBox {
			// flex:1;
			background-color: whitesmoke;
			width: 695rpx;
			margin: 10rpx auto 0;
			border-radius: 5px;
			box-shadow:0px 0px 5px 0px rgba(0,0,0,0.75);

			.row1 {
				border-bottom: 2px grey dashed;
				display: flex;
				justify-content: space-between;
				align-items: center;

				.left {
					flex: 1;
					display: flex;
					justify-content: center;
					align-items: center;

					image {
						width: 70rpx;
						height: 70rpx;
					}
				}

				.right {
					flex: 6;

					.shopName {
						font-size: large;
						font-weight: bold;
					}

					.status {
						margin-left: 10px;
						background-color: red;
						border-radius: 10px;
						font-size: small;
						padding: 2px;
						color: yellow;
					}
				}
			}

			.row2 {
				display: flex;
				justify-content: space-between;
				align-items: center;
				.left{
					font-size: small;
					padding-left: 10px;
					line-height: 20px;
				}
				.right{
					width: 90rpx;
					height: 90rpx;
					text-align: center;
					line-height: 90rpx;
					padding-right: 5px;
				}
			}
		}

		//主体内容
		.body {
			flex: 1; //占满剩余高度
			display: flex;
			justify-content: flex-start;
			align-items: flex-start;
			margin-top: 10px;

			//左侧的菜单样式
			.menu {
				width: fit-content;
				height: 100%;
				background-color: rgba(232, 234, 235, 1.0);

				.activeMenuStyle {
					//菜单被选中时的样式
					background-color: white;
				}

				.item {
					//菜单子项
					// border: 1px red solid;
					width: 150rpx;
					height: 130rpx;
					text-align: center;
					line-height: 130rpx;
					font-size: small;
				}



			}

			//右侧菜品样式
			.dishes {
				flex: 1;
				height: 100%;
				// border: 1px red solid;

				.scroll {
					width: 100%;
					height: 100%;
					display: flex;
					flex-direction: column;
					justify-content: flex-start;
					align-items: center;

					// column-gap: 10px;组件原因控不住gap
					.dishItem {
						width: calc(100% - 40rpx);
						height: 200rpx;
						display: flex;
						justify-content: flex-start;
						align-items: center;
						column-gap: 5px;
						padding: 0 5px 0;
						// border: 1px aqua solid;
						border-radius: 10px;
						box-shadow: 0px 0px 1px 1px rgba(74, 86, 116, 0.75);
						margin-top: 2px;
						margin-bottom: 5px;

						.left {
							flex: 1;
							height: 100%;
							display: flex;
							justify-content: center;
							align-items: center;

							image {
								width: 190rpx;
								height: 190rpx;
								border-radius: 10px;
								overflow: hidden;
							}
						}

						.right {
							flex: 2;
							height: 100%;
							display: flex;
							flex-direction: column;
							justify-content: space-around;
							align-items: flex-start;

							.title {
								width: 100%;
								font-weight: bold;
							}

							.detail {
								width: 100%;
								font-size: small;
							}

							.footer {
								width: 100%;
								display: flex;
								justify-content: space-between;
								align-items: center;

								.btn {
									width: fit-content;
									margin: 0;
									color: black;
									background-color: rgba(246, 193, 8, 1);
									border-color: rgba(246, 193, 8, 1);
								}
								
								.my-button-hover{
										color: rgba(246, 193, 8, 1);
										background-color: black;
										border-color: #dfdfdf;
								}

								// .btn:hover {
								// 	color: rgba(246, 193, 8, 1);
								// 	background-color: black;
								// 	border-color: #dfdfdf;
								// }
							}
						}
					}
				}

			}

		}
	}
</style>