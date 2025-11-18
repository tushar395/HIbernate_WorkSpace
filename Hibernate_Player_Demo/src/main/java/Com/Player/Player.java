package Com.Player;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
@Entity
@Table(name="Player")
public class Player {
	@Id
	@Column(name="Id")
	int id;
	@Column(name="Name")
	String name;
	@Column(name="Age")
	String Team;
	@OneToMany(targetEntity=Player.class,cascade=CascadeType.ALL)

	//	Set<Player> p1

	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getTeam() {
		return Team;
	}
	public void setAge(String Team) {
		this.Team = Team;
	}
	public Player(int id, String name, String string) {
		
		this.id = id;
		this.name = name;
		this.Team = string;
	}
	

}
