package com.Aggrigation;

import java.lang.constant.ConstantDesc;

public class school {
	String schoolName;
	Teacher teacher;






	public school(String schoolName, ConstantDesc string, Teacher teacher) {
		
		this.schoolName = schoolName;
		this.teacher = teacher;
	}
	
	void showinfo() {
		System.out.println(schoolName+"Has Teacher"+teacher.name);		
	
	
	}
	
	

	

}
