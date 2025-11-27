<template>
	<view class="addressLayout">
		<view class="pageHeader">
			<NavBar
				:NavBarTitle="'地址管理'"
			></NavBar>
		</view>
		<view class="pageBody">
			<AddressCard></AddressCard>
		</view>
		<view class="pageFooter">
			
		</view>
		
	</view>
</template>

<script setup>
import AddressCard from '@/components/address/AddressCard.vue'
</script>

<style lang="scss" scoped>
.addressLayout{
	
}
</style>
