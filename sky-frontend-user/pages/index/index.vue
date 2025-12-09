<template>
	<view class="indexLayout pageBg">
		<view class="header">
			<view :style="{height: getMenuButtonRect().top + 'px',width:'100%'}"></view>

			<view class="user-center" :style="{height:getMenuButtonRect().height + 'px',width:'100%'}">
				<view @click="onClickGoToMy" style="display: flex;align-items: center;">
					<uni-icons type="contact" size="30"></uni-icons>
					<text>个人中心</text>
				</view>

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
		</view>


		<view class="body">
			<view class="menu">
				<view :class="activeClassify==item.classify?'activeMenuStyle':''" class="item" v-for="item in dishData"
					:key="item.classify" @click="onClickMenuItem(item)">
					{{item.classify}}
				</view>
			</view>

			<view class="dishes">
				<scroll-view class="scroll" scroll-y enable-flex :show-scrollbar="false">
					<view class="dishItem" v-for="item,index in activeDishesList" :key="index">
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
								<button class="btn" type="default" size="mini" hover-class="my-button-hover"
									@click="onOpenSpecPopup(item)">选择规格</button>
							</view>
						</view>
					</view>
					<uni-load-more status="noMore"></uni-load-more>
				</scroll-view>
			</view>
		</view>

		<view class="footer">
			<!-- 购物车结算 -->
			<ShopCast :num="shopcastList.length" :totalPrice="9" :onOpenShopCastPopup="onOpenShopCastPopup"
				:onClickButton="onGoToPay">
			</ShopCast>
			<!-- 底部安全区占位盒子 -->
			<view :style="{height:getSafeArea().bottom + 'px',width:'100%'}">
			</view>
		</view>

		<!-- -------------------------------------------------------------------------- -->
		<!-- 弹出层-选择规格 -->
		<uni-popup ref="specPopup">
			<view class="specBox">
				<view class="top">
					<image :src="activeItem.imgUrl" mode="aspectFill"></image>
					<view class="titleName">
						{{activeItem.name}}
						<view class="slected">
							已选：一人份 、 烧饼、加辣
						</view>
						<view class="menoy">
							￥9.9
						</view>
					</view>
				</view>

				<view class="favor" v-for="item in activeItem.favor" :key="item">
					<view class="name">
						{{item.name}}
					</view>
					<view class="btngroup">
						<!-- <button type="default" v-for="canchooseValue in item.canChooseValues"
						 :key="canchooseValue"
						 @click="onClickFavorBtn(item, canchooseValue)">
							{{canchooseValue}}
						</button> -->

						<radio-group @change="onRadioChange" :value="item.selectedValues">
							<radio v-for="(canchooseValue, index) in item.canChooseValues" :key="index" :value="canchooseValue"
								class="radio-item">
								<view class="radio-text">{{ canchooseValue }}</view>
							</radio>
						</radio-group>
					</view>
				</view>

				<button class="addShopCastBtn" @click="onAddShopCast(activeItem)">加入购物车</button>
			</view>
		</uni-popup>

		<!-- 购物车弹出层 -->
		<uni-popup ref="shopcastPopup" class="shopcastPopup">
			<view class="shopcastBox">
				<view class="title">
					已选菜品/套餐
					$999
				</view>
				<view class="dishes" v-if="shopcastList.length">
					<view class="dishItem" v-for="item in shopcastList" :key="item">
						<view class="left">
							<image :src="item.imgUrl" mode="aspectFill"></image>
						</view>
						<view class="center">
							<view class="title">
								{{item.name}}
							</view>
							<view class="detail">
								<view>{{'已选口味'}}</view>
								<view>${{item.price}}</view>
							</view>
						</view>
						<view class="right">
							<view class="btnBox">
								<view class="minus">
									<uni-icons type="minus" size="30"></uni-icons>
								</view>
								<view class="number">
									1
								</view>
								<view class="plus">
									<uni-icons type="plus-filled" size="30"></uni-icons>
								</view>
							</view>
						</view>

					</view>
				</view>
				<view class="" v-else>
					空空如也
				</view>
			</view>
		</uni-popup>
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
	// console.log(getWXStatusHeight());
	// console.log(getSafeArea());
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
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]


				},
				{
					name: '蒜香烤鱼',
					status: '在售',
					price: 41,
					imgUrl: "/static/myImages/yujie.jpg",
					detail: "原料：鱼+蒜+时蔬",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
				},
				{
					name: '万州烤鱼',
					status: '在售',
					price: 42,
					imgUrl: '/static/logo.png',
					detail: "原料：鱼+蒜+时蔬",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
				},
				{
					name: '水煮鱼',
					status: '在售',
					price: 40,
					imgUrl: '/static/logo.png',
					detail: "原料：鱼+辣椒+时蔬",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]


				},
				{
					name: '蒜香烤鱼',
					status: '在售',
					price: 41,
					imgUrl: "/static/myImages/yujie.jpg",
					detail: "原料：鱼+蒜+时蔬",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
				},
				{
					name: '万州烤鱼',
					status: '在售',
					price: 42,
					imgUrl: '/static/logo.png',
					detail: "原料：鱼+蒜+时蔬",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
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
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
				},
				{
					name: '牛蛙火锅',
					status: '在售',
					price: 52,
					imgUrl: '/static/logo.png',
					detail: "原料：牛蛙",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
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
				favor: [{
					name: '辣度',
					canChooseValues: ['微辣', '中辣', '中辣'],
					selectedValues: []
				}]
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
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
				},
				{
					name: '小白菜',
					status: '在售',
					price: 72,
					imgUrl: '/static/logo.png',
					detail: "原料：白菜",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
				},
				{
					name: '萝卜',
					status: '在售',
					price: 73,
					imgUrl: '/static/logo.png',
					detail: "原料：萝卜",
					monthSales: 0,
					favor: [{
						name: '辣度',
						canChooseValues: ['微辣', '中辣', '中辣'],
						selectedValues: []
					}]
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
					favor: [{
						name: '大小',
						canChooseValues: ['大', '中', '小', '一打'],
						selectedValues: []
					}]
				},
				{
					name: '七喜',
					status: '在售',
					price: 3,
					imgUrl: '/static/logo.png',
					detail: "七喜",
					monthSales: 0,
					favor: [{
						name: '大小',
						canChooseValues: ['大', '中', '小', '一打'],
						selectedValues: []
					}]
				},
				{
					name: '冰红茶',
					status: '在售',
					price: 3,
					imgUrl: '/static/logo.png',
					detail: "冰红茶",
					monthSales: 0,
					favor: [{
						name: '大小',
						canChooseValues: ['大', '中', '小', '一打'],
						selectedValues: []
					}]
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
					favor: [{
						name: '大小',
						canChooseValues: ['大份', '中份', '小份'],
						selectedValues: []
					}]
				},
				{
					name: '客家瘦肉汤',
					status: '在售',
					price: 41,
					imgUrl: '/static/logo.png',
					detail: "客家瘦肉汤",
					monthSales: 0,
					favor: [{
						name: '大小',
						canChooseValues: ['大份', '中份', '小份'],
						selectedValues: []
					}]
				},
				{
					name: '鸡汤来咯',
					status: '在售',
					price: 41,
					imgUrl: '/static/logo.png',
					detail: "鸡汤来咯",
					monthSales: 0,
					favor: [{
						name: '大小',
						canChooseValues: ['大份', '中份', '小份'],
						selectedValues: []
					}]
				},
			]
		},
		{
			classify: '1',
			dishes: []
		},
		{
			classify: '2',
			dishes: []
		}, {
			classify: '3',
			dishes: []
		},

	]);
	//右侧对应菜品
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
	//事件-点击去往个人中心页面
	const onClickGoToMy = () => {
		uni.navigateTo({
			url: '/pages/my/my'
		})
	}
	//弹出层-选择规格
	const specPopup = ref();
	const activeItem = ref({}); //当前点开的菜品/套餐
	const onOpenSpecPopup = (item) => {
		//弹出
		specPopup.value.open('bottom');
		//更新activeItem，弹出层需要用到当前菜品对象
		activeItem.value = item;
		console.log(activeItem.value);
	}
	const seletedSpecList = ref([]);
	const onClickFavorBtn = (item, choseValue) => {
		item.selectedValues = []
		item.selectedValues.push(choseValue);
		let isFind = seletedSpecList.value.find((spec) => {
			return spec.name == item.name
		})
		if (isFind) { //如果找到就给他删去， 同一口味不允许重复添加口味子型
			seletedSpecList.value =
				seletedSpecList.value.filter((spec) => spec.name != item.name)
		}
		seletedSpecList.value.push(item);
		console.log(seletedSpecList.value);
	}
	//弹出层-购物车
	const shopcastList = ref([]);
	const shopcastPopup = ref();
	const onAddShopCast = (item) => {
		//添加当前点开的item到购物车列表中
		shopcastList.value.push(item);
		//关闭选择规格的弹出层
		specPopup.value.close();
	}
	const onOpenShopCastPopup = () => { //打开购物车弹出层
		//弹出
		shopcastPopup.value.open('bottom');
	}
	const onGoToPay = () => { //点击去结算按钮 跳转到结算页面
		uni.navigateTo({
			url: '/pages/order/commit-order',
		})
		//传递购物车数据
		uni.setStorageSync('ShopCastList', shopcastList.value);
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

		.header {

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
				box-shadow: 0px 0px 5px 0px rgba(0, 0, 0, 0.75);
				padding: 20rpx;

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

					.left {
						font-size: small;
						padding-left: 10px;
						line-height: 20px;
					}

					.right {
						width: 90rpx;
						height: 90rpx;
						text-align: center;
						line-height: 90rpx;
						padding-right: 5px;
					}
				}
			}
		}


		//主体内容
		.body {
			flex: 1; //占满剩余高度
			overflow: overlay;
			display: flex;
			margin-top: 10px;

			.menu::-webkit-scrollbar {
				display: none;
			}

			//左侧的菜单样式
			.menu {
				width: fit-content;
				height: 100;
				background-color: rgba(232, 234, 235, 1.0);
				overflow: auto; //滚动条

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
					font-size: small;
					word-break: break-all;
					display: flex;
					justify-content: center;
					align-items: center;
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

					// gap: 10px;//组件原因控不住gap
					.dishItem {
						width: calc(100% - 40rpx);
						// height: 200rpx;
						display: flex;
						justify-content: flex-start;
						align-items: center;
						column-gap: 5px;
						padding: 10rpx;
						// border: 1px aqua solid;
						border-radius: 10px;
						box-shadow: 0px 0px 3px 1px rgba(74, 86, 116, 0.55);
						margin-top: 2px;
						margin-bottom: 10px;

						.left {
							flex: 1;
							display: flex;
							justify-content: center;
							align-items: center;

							image {
								width: 150rpx;
								height: 150rpx;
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

								.my-button-hover {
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

		//选择规格 的弹出层样式
		.specBox {
			width: 100%;
			// height: 50vh;
			// border: 1px red solid;
			background-color: #ffffff;
			border-radius: 20px 20px 0 0;
			padding-bottom: 20rpx;

			.top {
				width: fit-content;
				// height: 190rpx;
				display: flex;
				align-items: center;
				column-gap: 10rpx;
				padding: 20rpx;

				image {
					width: 190rpx;
					height: 190rpx;
					border-radius: 10px;
					overflow: hidden;
				}

				.titleName {
					height: 100%;
					font-weight: bold;
					display: flex;
					flex-direction: column;
					justify-content: flex-start;
					align-items: flex-start;

					.slected {
						font-weight: normal;
						color: #707070;
					}
				}
			}

			.favor {
				padding: 0 20rpx 20rpx;

				.btngroup {
					display: flex;

					/* 隐藏原生 radio 的圆形按钮 */
					:deep(.radio-item) {
						display: none;
					}

					:deep(.uni-radio-input) {
						display: none;
					}

					/* 自定义单选按钮样式 */
					.radio-text {
						padding: 8px 16px;
						border: 1px solid #ccc;
						border-radius: 4px;
						margin-right: 8px;
						font-size: 14px;
					}

					/* 选中状态样式 */
					.radio-item.uni-radio-checked .radio-text {
						background-color: #f8d36b;
						/* 图中黄色背景 */
						border-color: #f8d36b;
					}
				}
			}

			//加入购物车按钮样式
			.addShopCastBtn {
				width: 95%;
				border-radius: 50px;
				background-color: #f8d36b;
				color: white;
				font-weight: bold;
			}
		}

		//购物车 弹出层样式
		.shopcastPopup {
			.shopcastBox {
				background-color: white;

				.title {
					padding: 20rpx;
				}

				.dishes {
					border-top: 1px red solid;

					// padding: 0 20rpx 0;
					.dishItem {
						width: 100%;
						height: 200rpx;
						display: flex;
						justify-content: space-between;
						align-items: center;

						column-gap: 10rpx;

						.left {
							padding-left: 20rpx;

							image {
								width: 150rpx;
								height: 150rpx;
							}
						}

						.center {
							flex: 1;
							height: 100%;

							.title {
								padding-left: 0rpx;
							}
						}

						.right {
							width: fit-content;
							height: 150rpx;
							display: flex;
							justify-content: center;
							align-items: flex-end;
							padding-right: 20rpx;

							.btnBox {
								width: fit-content;
								display: flex;
								justify-content: center;
								align-items: center;
								column-gap: 10rpx;
							}
						}
					}
				}
			}
		}


	}
</style>