package com;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="SManagerrrrrrrrrr")
//@DiscriminatorValue(value="SM'

public class SalsesManager extends manager {
	

	@Column(name="commission")
	int commission;
	
	public SalsesManager(int team) {
		super(team);
		// TODO Auto-generated constructor stub
	}
	
	public int getCommission() {
		return commission;
	}

	public void setCommission(int commission) {
		this.commission = commission;
	}
	
	

}
