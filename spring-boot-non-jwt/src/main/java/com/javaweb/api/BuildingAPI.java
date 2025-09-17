package com.javaweb.api;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.javaweb.model.BuildingDTO;
import com.javaweb.service.BuildingService;

@RestController
public class BuildingAPI {
	@Autowired 
	//autowwired de join den interface
	private BuildingService buildingService;
@GetMapping(value="/api/building/")

public List<BuildingDTO> getBuilding(@RequestParam Map<String,Object>params,
		@RequestParam(name="typeCode",required=false)List<String>typeCode )
/* 1 clas khong qua 3 tham so nen ta nhan vao dang map voi key là string 
va value la object de nhan all in doi tuong*/	                              {	
	List<BuildingDTO>result=buildingService.findAll(params,typeCode);
	return result;
}

}	
			