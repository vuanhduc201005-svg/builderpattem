package com.javaweb.utils;

public class NumberUtil {
	/*vi ben api minh lay staff,typeCode,area,rent la string ne minh can 
	check lai xem value nao la so de fix sang so*/
public static boolean isNumber(String value) {
	try {
		//so dang string co the ep sang so con string dang string thi ko
		Long number=Long.parseLong(value);
	}
	catch(NumberFormatException ex) {
		return false;
	}
	return true;
}

}
