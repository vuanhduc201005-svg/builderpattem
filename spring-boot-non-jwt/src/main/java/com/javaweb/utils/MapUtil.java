package com.javaweb.utils;

import java.util.Map;

public class MapUtil {
public static <T> T getObject(Map<String,Object>params,String key,Class<T>tClass){
	/*
	 <T>:dai dien cho 1 class
	 T:dai dien cho 1 object
	 getObject:ten de sau nay goi ra
	 ():tham so day vao
	 	 */
	Object obj=params.getOrDefault(key, null);
	// neu du lieu dua vao la key thi obj la key va lay ra value
	//neu du lieu dua vao !key thi obj la null
	if(obj!=null) {
		if(tClass.getTypeName().equals("java.lang.Long")) {
			obj=obj!=""?Long.valueOf(obj.toString()):null;
		}
		if(tClass.getTypeName().equals("java.lang.Integer")) {
			obj=obj!=""?Integer.valueOf(obj.toString()):null;
		}
		if(tClass.getTypeName().equals("java.lang.String")) {
			obj=obj.toString();
		}
		return tClass.cast(obj);
		//tra ve theo obj
	}
	
	return null;
	
}
/*
 ->lay du lieu tu key va ep cai value cua cai key day
 dang la object sang long,integer,string
 */
}
