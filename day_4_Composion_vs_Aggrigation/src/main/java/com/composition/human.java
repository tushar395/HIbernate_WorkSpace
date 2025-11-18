package com.composition;

public class human {
	private Heart heart;
	
	human(){
		heart = new Heart();
		
	}
	void live () {
		heart.pump();
		System.out.println("Human Is Alive!");
			
			
		
	}
}


