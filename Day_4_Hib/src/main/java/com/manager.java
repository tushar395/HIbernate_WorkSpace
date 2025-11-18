package com;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name="Managerrrrrr")
//@DiscriminatorValue(value="M")


public class manager  extends employee{
	@Column(name="team")
	int team;
	public manager(int team) {
		super();
		this.team = team;
	}

	public int getTeam() {
		return team;
	}

	public void setTeam(int team) {
		this.team = team;
	}
	

}
