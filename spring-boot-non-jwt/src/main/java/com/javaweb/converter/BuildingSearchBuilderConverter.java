package com.javaweb.converter;

import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.utils.MapUtil;

@Component
public class BuildingSearchBuilderConverter {
/*
 converter chuyen de luan chuyen du lieu
 */
	public BuildingSearchBuilder ToBuildingSearchBuilder(Map<String, Object> params, List<String> typeCode) {
	    BuildingSearchBuilder buildingSearchBuilder = new BuildingSearchBuilder.Builder()
	        .setName(MapUtil.getObject(params, "name", String.class))
	        .setFloorArea(MapUtil.getObject(params, "floorArea", Long.class))
	        .setWard(MapUtil.getObject(params, "ward", String.class))
	        .setStreet(MapUtil.getObject(params, "street", String.class))
	        .setDistrictId(MapUtil.getObject(params, "districtId", Long.class))
	        .setNumberOfBasement(MapUtil.getObject(params, "numberOfBasement", Integer.class))
	        .setTypeCode(typeCode)
	        .setManagerName(MapUtil.getObject(params, "managerName", String.class))
	        .setManagerPhoneNumber(MapUtil.getObject(params, "managerPhoneNumber", String.class))
	        .setRentPriceFrom(MapUtil.getObject(params, "rentPriceFrom", Long.class))
	        .setRentPriceTo(MapUtil.getObject(params, "rentPriceTo", Long.class))
	        .setAreaFrom(MapUtil.getObject(params, "areaFrom", Long.class))
	        .setAreaTo(MapUtil.getObject(params, "areaTo", Long.class))
	        .setStaffId(MapUtil.getObject(params, "staffId", Long.class))
	        .build();
/*
 MapUtil.getObject:la no se nhay vao trong class maputil de check qua ham getObject
 (ham lay dl,"key",kieu dl muon tra neu!null)
 vd:neu ta ghi la String.class thi no se vao maputil nhay vao ham getObject sau do check va ep name pk la string neu !null
 .set,.build():la sau khi ep dl thi no se tra ve class con va dua vao class cha
 .setTypeCode(typeCode):ko can ep vi list ta da mac dinh la string
 */
	    return buildingSearchBuilder;
	}

}
