package pojos;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "student_tbl")
public class Student extends BaseEntity {
	
	@Column(length = 50)
	private String name;
	@Column(length = 50,unique = true)
	private String email;
	
	@ManyToOne
	private Course course;
	
	public Student() {
		
	}

	public Student(String name, String email) {
		super();
		this.name = name;
		this.email = email;
	}
	
	

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	
	

	public Course getCourse() {
		return course;
	}

	public void setCourse(Course course) {
		this.course = course;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", email=" + email + "]";
	}
	
	
	

}
