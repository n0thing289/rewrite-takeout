<template>
	<view class="OrderShopCastListLayout">
		<!-- 展示购物车 -->
		<view class="shopcastBox">
			<view class="title">
				苍穹餐厅
				<view class="borderBox"></view>
			</view>

			<uni-list class="unilist">
				<!-- 展开更多的完全页面 -->
				<view v-if="isExpandMore">
					<uni-list-item class="item" v-for="item in shopcastList" :key="item" :thumb="item.imgUrl" thumbSize="lg"
						:title="item.name" :note="item.favor + 'x1'">
						<template #footer>
							<view class="footer">
								<text class="rightText">${{item.price}}</text>
							</view>
						</template>
					</uni-list-item>
				</view>
				<!-- 没点击展开更多的省略页面 -->
				<view v-else>
					<uni-list-item class="item" v-for="item in short_shopcastList" :key="item" :thumb="item.imgUrl" thumbSize="lg"
						:title="item.name" :note="item.favor + 'x1'">
						<template #footer>
							<view class="footer">
								<text class="rightText">${{item.price}}</text>
							</view>
						</template>
					</uni-list-item>
				</view>

				<!-- 处于展开更多 -->
				<uni-list-item v-if="isExpandMore">
					<template #body>
						<view class="clickMore" @click="onClickExpandMore(false)">
							{{'收起'}}
							<uni-icons class="icon" type="up" size="15"></uni-icons>
						</view>
					</template>
				</uni-list-item>
				<!-- 处于省略 -->
				<uni-list-item v-else-if="!isExpandMore && shopcastList.length > 3">
					<template #body>
						<view class="clickMore" @click="onClickExpandMore(true)">
							{{'展开更多'}}
							<uni-icons class="icon" type="down" size="15"></uni-icons>
						</view>
					</template>
				</uni-list-item>

				<uni-list-item>
					<template #header>
						<view class="">
							打包费
						</view>
					</template>
					<template #footer>
						<view class="">
							$4
						</view>
					</template>
				</uni-list-item>
				<uni-list-item>
					<template #header>
						<view class="">
							配送费
						</view>
					</template>
					<template #footer>
						<view class="">
							$10
						</view>
					</template>
				</uni-list-item>

				<!-- 分割线 -->
				<uni-list-item>
					<template #body>
						<view class="seperateLine"></view>
					</template>
				</uni-list-item>
				<!-- 合计金额 -->
				<uni-list-item>
					<template #footer>
						<view class="totalMenoy">
							<text>合计￥</text>
							<text>999</text>
						</view>
					</template>
				</uni-list-item>
			</uni-list>
		</view>
	</view>
</template>

<script setup>
	import {
		computed,
		ref
	} from 'vue'
	//接收的数据
	const props = defineProps({
		shopcastList: {
			type: Array,
			default: []
		}
	})
	//省略显示的购物车
	const shopcastList = computed(()=>props.shopcastList)
	const short_shopcastList = computed(() => {
		//过滤出前三个
		let maxLength = 3;
		let shortList = [];
		for (let i = 0; i < maxLength; i++) {
			if (shopcastList.value[i]) //如果有对象才能加入
				shortList.push(shopcastList.value[i]);
		}
		return shortList;
	});
	//点击展开更多事件
	const isExpandMore = ref(false);
	const onClickExpandMore = (value) => {
		isExpandMore.value = value;
		// console.log(isExpandMore.value);
		// console.log(shopcastList.value);
		// console.log(11,short_shopcastList.value);
	}
</script>

<style lang="scss" scoped>
	@import '../../common/style/CommonStyle.scss';

	.OrderShopCastListLayout {

		//购物车盒子
		.shopcastBox {
			@extend .publicStyle;
			margin: 20rpx auto 0;

			.title {
				padding: 20rpx;

				.borderBox {
					width: 98%;
					border-bottom: 1px #363636 solid;
					margin: 10rpx auto 0;
				}
			}

			.unilist {

				//禁用uni列表组件的边线样式
				:deep(.uni-list--border:after) {
					display: none;
				}

				.item {}

				//展开更多
				.clickMore {
					width: 100%;
					height: 100%;
					// border: 1px red solid;
					text-align: center;
					color: #363636;
					padding: 10rpx 0;
					font-size: small;
				}

				//分割线
				.seperateLine {
					width: 99%;
					border-bottom: 1px #d9d9d9 solid;
					margin: 0 auto;
				}

				//合计金额
				.totalMenoy {
					text:first-child {
						font-weight: bold;
					}

					text:last-child {
						font-weight: bold;
						font-size: larger;
					}
				}
			}
		}
	}
</style>