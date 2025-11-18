import org.hibernate.Session;

import jakarta.persistence.Embeddable;


public class ContactDetails  extends Student{
	public ContactDetails(int i, String string, String string2, Addrace addrace) {
		super(i, string, string2, addrace);
		// TODO Auto-generated constructor stub
	}

	int contact;

	public int getContact() {
		return contact;
	}

	public void setContact(int contact) {
		this.contact = contact;
	}

	

}
