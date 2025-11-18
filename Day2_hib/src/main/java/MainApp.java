import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class MainApp {
	public static void main(String[] args) {
		Student user= new Student(18, "Virat", "banglore" ,new Addrace("z","X"));
		Student user1= new Student(45, "Rohit", "mumbai");
	
	

		Configuration cfg=new Configuration();
		cfg.configure("Config.xml");
		SessionFactory factory=cfg.buildSessionFactory();
		Session session=factory.openSession();
		Transaction tr=session.beginTransaction();
		session.persist(user1);
		tr.commit();
		session.close();
	}
}
