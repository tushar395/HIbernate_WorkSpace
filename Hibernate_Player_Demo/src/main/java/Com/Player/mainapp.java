package Com.Player;

import java.util.HashSet;
import java.util.Set;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class mainapp {
	public static void main(String[] args) {
		
		

		Configuration cfg=new Configuration();
		cfg.configure("Configf.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tr=session.beginTransaction();
		
		

        Set<Player>players=new HashSet();       
		Team t1=new Team(1,"mumbai",players);
		Player p1=new Player( 1,"Rohit Shrma","MumbaiIndians");
		players.add(p1);
		
		
		
		session.persist(p1);
		tr.commit();
		session.close();
	}

}
