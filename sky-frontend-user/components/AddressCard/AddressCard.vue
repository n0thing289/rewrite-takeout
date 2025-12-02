<template>
	<view class="AddressCardLayout" v-if="!isSimply">
		<view class="row1">
			<view class="col_1" @click="onClickCurrentAddress">
				<view>
					<uni-tag class="tag" :text="data.tagText" :type="data.tagType"></uni-tag>
					<text>{{data.address}}</text>
				</view>
				<view>
					<text>{{data.name}} {{data.sex}} {{data.phone}}</text>
				</view>
			</view>
			<view class="col_2" @click="onClickEditAddress">
				<uni-icons class="icon" type="compose" color="black" size="35"></uni-icons>
			</view>
		</view>
		<view class="row2">
			<radio value="" /><text>设为默认地址</text>
		</view>
		<!-- 消息弹出 -->
		<uni-popup ref="editAddress" type="message">
			<uni-popup-message type="success" message="打开修改地址页面" :duration="2000">
			</uni-popup-message>
		</uni-popup>
	</view>

	<view class="AddressCardLayout simply" v-else>
		<view class="row1">
			<view class="col_1">
				<view>
					<uni-tag class="tag" :text="data.tagText" :type="data.tagType"></uni-tag>
					<text>{{data.address}}</text>
				</view>
				<view>
					<text>{{data.name}} {{data.sex}} {{data.phone}}kk</text>
				</view>
			</view>
		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';
	//跳转编辑地址页面
	const editAddress = ref();
	const onClickEditAddress = () => {
		editAddress.value.open();
	}
	//定义接收
	const prop = defineProps({
		id: {
			type: Number,
			default: 0,
		},
		tagText: {
			type: String,
			default: 'tagText',
		},
		tagType: {
			type: String,
			default: 'error',
		},
		address: {
			type: String,
			default: 'address',
		},
		name: {
			type: String,
			default: 'name',
		},
		sex: {
			type: String,
			default: 'sex',
		},
		phone: {
			type: String,
			default: 'phone',
		},
		//
		data: {
			type: Object,
			default: {}
		},
		//
		onClickCurrentAddress: {
			type: Function,
			default: () => {}
		},
		//
		isSimply: {
			type: Boolean,
			default: false
		},
	})
	const emit = defineEmits();
	//点击col_1获得当前数据
	const onClickCurrentAddress = () => {
		emit('onClickCurrentAddress', prop)
	}
</script>

<style lang="scss" scoped>
	@import '@/common/style/CommonStyle.scss';

	.simply {
		box-shadow: none;
		padding: 0 !important;
	}

	.AddressCardLayout {
		@extend .publicStyle;
		padding: 20rpx;
		line-height: 35px;

		.row1 {
			display: flex;
			justify-content: space-between;
			align-items: center;

			.col_1 {
				.tag {
					margin-right: 20rpx;
				}
			}

			.col_2 {
				flex-basis: 10%;
			}

			.col_1::after {
				content: '';
				display: block;
				width: 100%;
				border-bottom: 1px rgba(23, 23, 23, 1) dashed;

			}
		}

		.row2 {}
	}
</style>