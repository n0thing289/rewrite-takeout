<template>
	<view class="addAddressLayout">
		<view class="pageHeader">
			<NavBar NavBarTitle="新增收货地址"></NavBar>
		</view>
		<view class="pageBody">
			<uni-forms :model="formData" :rules="formRules">
				<!-- 联系人 -->
				<uni-forms-item label="联系人" name="name">
					<uni-easyinput type="text" v-model="formData.name" placeholder="请输入联系人">
					</uni-easyinput>
				</uni-forms-item>
				<!-- sex -->
				<uni-forms-item label="性别" name="sex">
					<uni-data-checkbox v-model="formData.sex" :localdata="sex"></uni-data-checkbox>
				</uni-forms-item>
				<!-- 手机号 -->
				<uni-forms-item label="手机号" name="phone">
					<uni-easyinput type="number" v-model="formData.phone" placeholder="请输入手机号">
					</uni-easyinput>
				</uni-forms-item>
				<!-- 所在地区 -->
				<uni-forms-item label="所在地区" name="local">
					<uni-data-picker v-model="formData.local" :localdata="localdata" placeholder="请选择地址" popup-title="请选择城市">
					</uni-data-picker>
				</uni-forms-item>
				<!-- 详细地址 -->
				<uni-forms-item name="detailAddress">
					<uni-easyinput v-model="formData.detailAddress" type="textarea" autoHeight placeholder="详细地址：如道路，门牌号">
					</uni-easyinput>
				</uni-forms-item>
				<!-- 标签 -->
				<uni-forms-item label="标签" name="label" class="tagGroup">
					<view class="tag" v-for="tag in tagList" :key="tag.id">
						<uni-tag  :text="tag.text" @click="onClickActiveTag(tag)"
							:type="tag.isActived?'primary':''"></uni-tag>
					</view>
				</uni-forms-item>
			</uni-forms>

			<button class="save">保存地址</button>
		</view>
		<view class="pageFooter">

		</view>
	</view>
</template>

<script setup>
	import {
		ref
	} from 'vue';

	const formData = ref({});
	const sex = [{
		"value": 0,
		"text": "男"
	}, {
		"value": 1,
		"text": "女"
	}]
	const localdata = ref([])
	//表单验证规则
	const formRules = ref({
		user: {
			rules: [{
				required: true,
				errMessage: '请填写联系人'
			}]
		},
		sex: {
			rules: [{
				required: true,
				errMessage: '请选择性别'
			}]
		},
		phone: {
			rules: [{
				required: true,
				errMessage: '请输入手机号',
				maxLength: 11,
				errorMessage: '请输入正确的手机号',
			}]
		},
		local: {
			rules: [{
				required: true,
				errMessage: '请选择地区'
			}]
		},
		detailAddress: {
			rules: [{
				required: true,
				errMessage: '请输入完整的详细地址'
			}]
		}
	});
	//标签值
	const tagList = ref([{
			id: 1,
			text: '公司'
		},
		{
			id: 2,
			text: '学校'
		},
		{
			id: 3,
			text: '家'
		}
	])
	const onClickActiveTag = (tag) => {
		tagList.value = tagList.value.map((tag) => {
			return {
				id: tag.id,
				text: tag.text
			}
		})
		tagList.value.filter(t => t.id == tag.id)[0].isActived = true
		console.log(tagList.value)
	}
</script>

<style lang="scss" scoped>
	.addAddressLayout {
		.pageBody {

			//表格
			:deep(.uni-forms) {
				padding: 20rpx;
				background-color: white;

				.uni-forms-item__content {
					display: flex;
					align-items: center;
				}

				.uni-tag{
					margin-right: 20rpx;
				}
			}


		}

		.save {
			background-color: rgba(255, 194, 0, 1);
		}

	}
</style>