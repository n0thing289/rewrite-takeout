<template>
	<view class="myLayout">
		<view class="pageHeader">
			<NavBar NavBarTitle="个人中心" font-color="black"></NavBar>
		</view>
		<view class="pageBody">
			<!-- 头像信息 -->
			<view class="avatarInfoBox">
				<image class="avatar" src="/static/myImages/yujie.jpg" mode="aspectFill"></image>
				<view class="">
					<view><text>东北雨姐</text></view>
					<view><text>110</text></view>
				</view>
			</view>

			<!-- 功能区 -->
			<view class="unilist">
				<uni-list>
					<!-- 地址管理 -->
					<uni-list-item  clickable @click="onClickGoToAddressPage">
						<template #header>
							<view class="left">
								<uni-icons type="location-filled" size="20" color="rgba(255, 194, 0 ,1)"></uni-icons>
								<text>地址管理</text>
							</view>
						</template>
						<template #footer>
							<view class="right">
								<uni-icons type="right" size="10"></uni-icons>
							</view>
						</template>
					</uni-list-item>
					<!-- 历史订单 -->
					<uni-list-item clickable @click="onClickGoToHistoryOrderPage">
						<template #header>
							<view class="left">
								<uni-icons type="bars" size="20" color="rgba(255, 194, 0 ,1)"></uni-icons>
								<text>历史订单</text>
							</view>
						</template>
						<template #footer>
							<view class="right">
								<uni-icons type="right" size="10"></uni-icons>
							</view>
						</template>
					</uni-list-item>
				</uni-list>
			</view>

		</view>
		<view class="pageFooter">

		</view>
	</view>
</template>

<script setup>
//事件-点击去玩地址管理页面
const onClickGoToAddressPage = ()=>{
	uni.navigateTo({
		url:'/pages/address/address'
	})
}
//事件-点击去往历史订单页面
const onClickGoToHistoryOrderPage = ()=>{
	
}
</script>

<style lang="scss" scoped>
	@import '../../common/style/CommonStyle.scss';

	:deep(.bg) {
		background-color: rgba(255, 194, 0, 1) !important;
	}

	.myLayout {
		width: 100vw;
		height: 100vh;

		.pageBody {

			// 上部
			.avatarInfoBox {
				width: 100%;
				display: flex;
				align-items: flex-end;
				column-gap: 20rpx;
				padding: 40rpx;
				background-color: rgba(255, 194, 0, 1) !important;

				.avatar {
					height: 100rpx;
					width: 100rpx;
					border-radius: 50%;
					overflow: hidden;
				}
			}

			//功能区
			.unilist {
				@extend .publicStyle;
				margin-top: 20rpx;
				.left, .right{
					display: flex;
					align-items: center;
					column-gap: 20rpx;
				}
			}
		}
	}
</style>