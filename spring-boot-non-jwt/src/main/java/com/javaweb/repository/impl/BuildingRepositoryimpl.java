package com.javaweb.repository.impl;
import java.lang.reflect.Field;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.javaweb.builder.BuildingSearchBuilder;
import com.javaweb.repository.BuildingRepository;
import com.javaweb.repository.entity.BuildingEntity;
import com.javaweb.utils.ConnectionJDBCUtil;
@Repository
public class BuildingRepositoryimpl implements BuildingRepository{


public static void joinTable(BuildingSearchBuilder buildingSearchBuilder,StringBuilder sql) {
	Long staffId=buildingSearchBuilder.getStaffId();
	if(staffId!=null) {
		//goi StringUtil ra de do phai lap lai
		sql.append("INNER JOIN assignmentbuilding ON b.id=assignmentbuilding.buildingid");
	}
	List<String>typeCode=buildingSearchBuilder.getTypeCode();
	if(typeCode!=null && typeCode.size() !=0) {
		sql.append("INNER JOIN buildingrenttype ON b.id=buildingrenttype.buildingid");
		sql.append("INNER JOIN renttype ON renttype.id=buildingrenttype.renttypeid");
		// neu fe no dua ve khong key||value||key,value thi join de dua tro lai fe du du lieu
	}
	/*String rentAreaTo=(String)params.get("areaTo");
	String rentAreaFrom=(String)params.get("areaFrom");
	// $ tu dau den dau
	if(StringUtil.checkString(rentAreaTo)==true||StringUtil.checkString(rentAreaFrom)==true) {
	sql.append("INNER JOIN rentarea ON rentarea.buildingid=b.id");
	}
	*/
	
}
public static void queryNomal(BuildingSearchBuilder buildingSearchBuilder,StringBuilder where) {
	/*
	for(Map.Entry<String,Object> it:params.entrySet()) {
		if(!it.getKey().equals("staffId")&&!it.getKey().equals("typeCode")&& !it.getKey().startsWith("area")&&!it.getKey().startsWith("rentPrice")) {
			String value=it.getValue().toString();
			//getValue la ham lay value tu map
			if(StringUtil.checkString(value)) {
				if(NumberUtil.isNumber(value)) {
					where.append("AND b."+it.getKey()+"="+value);
				}
				else {
					where.append("AND b."+it.getKey()+"like '%"+value+"%' ");
				}
			}
		}
	}
	
	//nomal là fe search ma chi can db table building ma no join
	//startsWith la bat dau bang
	 
	 */
	//duyet object=java reflection
	try {
		Field[] fields=BuildingSearchBuilder.class.getDeclaredFields();
		/*
		 Lấy tất cả các thuộc tính (field) trong class BuildingSearchBuilder, kể cả private.
         Kết quả trả về một mảng Field[].
		 */
		for (Field item : fields)
		//Duyệt qua từng Field trong mảng vừa lấy.
		{
		    item.setAccessible(true);
		    /*
		     Cho phép truy cập vào field kể cả khi nó là private.
             Nếu không gọi, bạn sẽ bị lỗi IllegalAccessException khi get() giá trị.
		     */
		    String fieldName = item.getName();
		    //Lấy tên của field (ví dụ: "name", "floorArea", "district"…).
		    if (!fieldName.equals("staffId") && !fieldName.equals("typeCode") 
		            && !fieldName.startsWith("area") && !fieldName.startsWith("rentPrice")) {
		        Object value = item.get(buildingSearchBuilder);
/*
 Lấy giá trị của field đó từ đối tượng buildingSearchBuilder.
value sẽ có kiểu Object
 */
		        if (value!=null) {
		            if (item.getType().getName().equals("java.lang.Long")||item.getType().getName().equals("java.lang.Integer")) 
		            /*
		  .getName() → tên của field (vd: "name", "floorArea")
          .getType() → kiểu dữ liệu của field (vd: class java.lang.String, class java.lang.Long)           
		             */
		            {
		                where.append(" AND b." + fieldName + " = " + value);
		            } else if(item.getType().getName().equals("java.lang.String")){
		                where.append(" AND b." + fieldName + " LIKE '%" + value + "%' ");
		            }
		        }
		    }
		}

		
	}
	catch(Exception e) {
		e.printStackTrace();
	}
}
public static void querySpecial(BuildingSearchBuilder buildingSearchBuilder,StringBuilder where) {
	Long staffId = buildingSearchBuilder.getStaffId();
	if(staffId!=null) {
	    where.append(" AND assignmentbuilding.staffid = " + staffId);
	}

	Long rentAreaTo = buildingSearchBuilder.getAreaTo();
	Long rentAreaFrom =buildingSearchBuilder.getAreaFrom();

	if( rentAreaTo!=null||rentAreaFrom!=null ) {
	   // dùng exists thay đoạn /* */ trên
		where.append("AND EXISTS(SELECT * FROM rentarea r WHERE b.id=r.buildingid");
		
		if(rentAreaFrom!=null) {
	  
	    	where.append(" AND r.value >= " + rentAreaFrom);
	    }
	    if(rentAreaTo!=null) {
	        where.append(" AND r.value <= " + rentAreaTo);
	    }
	    where.append(")");
	}
	Long rentPriceTo = buildingSearchBuilder.getRentPriceTo();
	Long rentPriceFrom = buildingSearchBuilder.getRentPriceFrom();

	if( rentPriceTo!=null|| rentPriceFrom!=null) {
	    if(rentPriceFrom!=null) {
	        where.append(" AND b.rentPrice >= " + rentPriceFrom);
	    }
	    if(rentPriceTo!=null) {
	        where.append(" AND b.rentPrice <= " + rentPriceTo);
	    }
	}
	/*
	 java 7
	if(typeCode!=null && typeCode.size() !=0) {
		List<String>code=new ArrayList<>();
		for(String item:typeCode) {
			code.add(","+item+",");
		}
		where.append("AND renttype.code IN("+String.join(",", code)+")");
	}
	*/
	/*
	  trong mysql co in(,,,) thi de tach cac value ra boi phay thi ta dung string.join
	 */
// java 8 voi stream
	List<String>typeCode=buildingSearchBuilder.getTypeCode();
	if(typeCode!=null && typeCode.size() !=0) {
		where.append("AND(");
		String sql=typeCode.stream().map(it->"renttype.code like"+"'%"+it+"%'").collect(Collectors.joining("OR"));
	where.append(sql);
		where.append(")");
		//AND(renttype.code like '%tang-tret%'OR renttype.code like '%Nguyen-can%'
	
	}
	
}
	@Override
	public List<BuildingEntity> findAll( BuildingSearchBuilder buildingSearchBuilder )  {
		StringBuilder sql=new StringBuilder("SELECT b.id, b.name, b.districtid, b.street, b.ward, b.numberofbasement, b.floorarea, b.rentprice,b.managername, b.managerphonenumber, b.servicefee, b.brokeragefee FROM building b");
		joinTable(buildingSearchBuilder,sql);
		StringBuilder where=new StringBuilder("Where 1=1");
		queryNomal(buildingSearchBuilder,where);
		querySpecial(buildingSearchBuilder,where);
		where.append("GROUP BY b.id;");
		//where.append("GROUP BY b.id;"); DE TRANH TRUNG LAP
		sql.append(where);
		List<BuildingEntity> result = new ArrayList<>();
		try(Connection conn=ConnectionJDBCUtil.getConnection();
				Statement stmt=conn.createStatement();
				ResultSet rs=stmt.executeQuery(sql.toString());){
			while(rs.next()) {
				BuildingEntity buildingEntity = new BuildingEntity();

				buildingEntity.setId(rs.getLong("b.id"));
				buildingEntity.setName(rs.getString("b.name"));
				buildingEntity.setWard(rs.getString("b.ward"));
				buildingEntity.setDistrictid(rs.getLong("b.districtid"));
				buildingEntity.setStreet(rs.getString("b.street"));
				buildingEntity.setFloorArea(rs.getLong("b.floorarea"));
				buildingEntity.setRentPrice(rs.getLong("b.rentprice"));
				buildingEntity.setServiceFee(rs.getString("b.servicefee"));
				buildingEntity.setBrokerageFee(rs.getLong("b.brokeragefee"));
				buildingEntity.setManagerName(rs.getString("b.managername"));
				buildingEntity.setManagerPhoneNumber(rs.getString("b.managerphonenumber"));

				result.add(buildingEntity);

			}
			
		} catch (SQLException e) {
		
			e.printStackTrace();
		}
		return null;
	}	
}
