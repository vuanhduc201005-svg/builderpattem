package com.javaweb.converter;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.javaweb.model.BuildingDTO;
import com.javaweb.repository.DistrictRepository;
import com.javaweb.repository.RentAreaRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.repository.entity.DistrictEntity;
import com.javaweb.repository.entity.RentAreaEntity;

@Component
//danh dau 1 jv class la 1 bean
public class BuildingDTOConverter {
	@Autowired
	private DistrictRepository districtRepository;
	@Autowired
	private RentAreaRepository rentAreaRepository;
	@Autowired
	private ModelMapper modelMapper;
	
	
	public BuildingDTO toBuildingDTO(BuildingEntity item) {
		BuildingDTO building=modelMapper.map(item,BuildingDTO.class);
		/*
		 thay vi set tu en get ve dto thi ta dung:
		 modelMapper.map(item,BuildingDTO.class)
		 voi item la vt tat cua en va tra ra 1
		 BuildingDTO
		 */
		building.setName(item.getName());
		DistrictEntity districtEntity=districtRepository.findNameById(item.getDistrictid());
		building.setAddress(item.getStreet()+","+item.getWard()+","+districtEntity.getName());
		List<RentAreaEntity> rentAreas=rentAreaRepository.getValueByBuildingId(item.getId());
	//lay vao dang List<RentAreaEntity> nhung DTO can area lay o dang String
	String areaResult=rentAreas.stream().map(it->it.getValue().toString()).collect(Collectors.joining(","));
	/*
	 tu dang list ["":""....] ta chuyen thanh string a,b,c qua 
	 stream-duyet bang map-collect(Collectors.joining(",")) de
	 noi dau phay vao cac it
	 */
		building.setRentArea(areaResult);
		return building;
	
	}
}
