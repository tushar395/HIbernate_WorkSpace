package com;



import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;

@Entity
@Table(name="empherarchyyyyyyyyy")
@Inheritance(strategy=InheritanceType.JOINED)
//@DiscriminatorColumn(name="emptype")
//@DiscriminatorValue(value="E")




public abstract class employee {
	
	
	@Id
	@Column(name="id")
	int id ;
	@Column(name="Name")
	String Name;
	@Column(name="salary")
	double salary;
	
	public employee() {
		// TODO Auto-generated constructor stub
	}

	public employee(int id, String name, double salary) {
		super();
		this.id = id;
		Name = name;
		this.salary = salary;
	}
	

}
