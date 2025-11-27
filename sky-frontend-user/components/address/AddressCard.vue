<template>
	<view class="AddressCardLayout">
		<view class="row1">
			<view class="col_1">
				<view>
					<uni-tag class="tag" text="公司" type="error"></uni-tag> 
					<text>北京市海淀区</text>
				</view>
				<view>
					<text>王小明 男士 1882817199</text>
				</view>
			</view>
			<view class="col_2">
				<uni-icons class="icon" type="compose" color="black" size="35"></uni-icons>
			</view>
		</view>
		<view class="seperateLine"></view>
		<view class="row2">
			<radio value="" /><text>设为默认地址</text>
		</view>
	</view>
</template>

<script setup>

</script>

<style lang="scss" scoped>
@import '@/common/style/CommonStyle.scss';
.AddressCardLayout{
	@extend .publicStyle;
	padding: 20rpx;
	line-height: 35px;
	.row1{
		display: flex;
		justify-content: space-between;
		align-items: center;
		.col_1{
			.tag{
				margin-right: 20rpx;
			}
		}
		.col_2{
			flex-basis: 10%;
		}
	}
	.row2{
		
	}
}
</style>