import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="Student")
public class Student {
	@Id
	int rollNo;
	@Column(name="SName")
	String name;
	@Column(name = "Addre")
	String add;
	@Embedded
	Addrace
	adrr;
	public Student(int i, String string, String string2, Addrace addrace) {
		// TODO Auto-generated constructor stub
	}
	public Student(int rollNo, String name, String add) {
		super();
		this.rollNo = rollNo;
		this.name = name;
		this.add = add;
	}
	public int getRollNo() {
		return rollNo;
	}
	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAdd() {
		return add;
	}
	public void setAdd(String add) {
		this.add = add;
	}
	
}
