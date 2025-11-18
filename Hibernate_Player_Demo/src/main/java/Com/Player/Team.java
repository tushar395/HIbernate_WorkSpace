package Com.Player;

import java.util.Set;

public class Team {
	int teamid;
	String teamName;
	public int getTeamid() {
		return teamid;
	}
	public void setTeamid(int teamid) {
		this.teamid = teamid;
	}
	public String getTeamName() {
		return teamName;
	}
	public void setTeamName(String teamName) {
		this.teamName = teamName;
	}
	public Team(int teamid, String teamName, Set<Player> players) {
		
		this.teamid = teamid;
		this.teamName = teamName;
	}
	 
	

}
