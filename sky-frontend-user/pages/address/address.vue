<template>
	<view class="addressLayout">
		<view class="pageHeader">
			<NavBar
				:NavBarTitle="'地址管理'"
			></NavBar>
		</view>
		<view class="pageBody">
			
			<AddressCard v-for="card in addressData" :key="card.id"
				:id="card.id"
				:tagText="card.tagText"
				:tagType='card.tagType'
				:address='card.address'
				:name='card.name'
				:sex='card.sex'
				:phone='card.phone'
				:data="card"
				@onClickCurrentAddress="onClickCurrentAddress(card)"
			></AddressCard>

			
			<view class="addAddressBox">
				<button type="primary">新增收货地址</button>
			</view>
		</view>
		<view class="pageFooter">
			<SafeAreaBox bottom></SafeAreaBox>
		</view>
		
	</view>
</template>

<script setup>
	import { ref } from 'vue';
const addressData = ref([
	{
		id:1,
		tagText:'公司',
		tagType: 'error',
		address: '广东省佛山市高明区荷城街道学府路8号广东职业技术学院',
		name: '王小明',
		sex: '男',
		phone: '1231234123'
	},
	{
		id:2,
		tagText:'公司2',
		tagType: 'error',
		address: '2广东省佛山市高明区荷城街道学府路8号广东职业技术学院',
		name: '2王小明',
		sex: '2男',
		phone: '1231234123'
	},
	{
		id:3,
		tagText:'公司3',
		tagType: 'error',
		address: '3广东省佛山市高明区荷城街道学府路8号广东职业技术学院',
		name: '3王小明',
		sex: '3男',
		phone: '1231234123'
	},
	{
		id:4,
		tagText:'公司4',
		tagType: 'error',
		address: '4广东省佛山市高明区荷城街道学府路8号广东职业技术学院',
		name: '4王小明',
		sex: '4男',
		phone: '1231234123'
	},
	{
		id:5,
		tagText:'公司5',
		tagType: 'error',
		address: '5广东省佛山市高明区荷城街道学府路8号广东职业技术学院',
		name: '5王小明',
		sex: '5男',
		phone: '1231234123'
	},
	{
		id:6,
		tagText:'公司6',
		tagType: 'error',
		address: '6广东省佛山市高明区荷城街道学府路8号广东职业技术学院',
		name: '6王小明',
		sex: '6男',
		phone: '1231234123'
	},
]);
//
const onClickCurrentAddress = (card)=>{
	// uni.setStorageSync('getCurrentAddress', card);
	//传给提交订单当前选择的地址
	uni.$emit('acceptAddressData',card);
	uni.navigateBack({
		url:'/pages/order/commit-order'
	})
}
</script>

<style lang="scss" scoped>
.addressLayout{
	height:100vh;
	width: 100vw;
	display: flex;
	flex-direction: column;
	.pageBody{
		flex:1;
		overflow: overlay;
		padding: 20rpx 0;
		display: flex;
		flex-direction: column;
		row-gap: 20rpx;
		
		.addAddressBox{
			padding:0 20rpx;
		}
	}
	.pageBody::-webkit-scrollbar{
		display: none;
	}
}
</style>
