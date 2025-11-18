package com;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity@Table(name="Developerrrrrrrrrrrrr")
//@DiscriminatorValue(value="D")
public class devloper extends employee {
	@Column(name="id")
	int id;
	@Column(name="Name")
	String Name;
	
	
	
	
public devloper(int id, String name) {
		super();
		this.id = id;
		Name = name;
	}



	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	
	
	

}
