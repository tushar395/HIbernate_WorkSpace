package com.Aggrigation;

public class mainapp {
	public static void main(String[] args) {
		Teacher t1 = new Teacher ("Mr.Natu");//sir can exist without school
		school s1= new school("FBS ", "NatuSir",t1);
		s1.showinfo();
		
	}

}
