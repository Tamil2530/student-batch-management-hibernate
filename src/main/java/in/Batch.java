package in;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

@Entity
public class Batch {

	@Id
	private String bcode;
	private String subject;
	private String trainer;
	private String timing;
//	private int noOfStudent;
	
	@OneToMany(mappedBy = "batch",cascade = CascadeType.ALL,orphanRemoval = true)
	private List<Student> students = new ArrayList<>();
	
	

	public String getBcode() {
		return bcode;
	}
	public void setBcode(String bcode) {
		this.bcode = bcode;
	}
	public String getSubject() {
		return subject;
	}
	public void setSubject(String subject) {
		this.subject = subject;
	}
	public String getTrainer() {
		return trainer;
	}
	public void setTrainer(String trainer) {
		this.trainer = trainer;
	}
	public String getTiming() {
		return timing;
	}
	public void setTiming(String timing) {
		this.timing = timing;
	}
	public List<Student> getStudents() {
		return students;
	}
	public void setStudents(List<Student> students) {
		this.students = students;
	}
	public void addStudent(Student s) {
		students.add(s);
		s.setBatch(this);
	}
	public void removeStudent(Student s) {
		students.remove(s);
		s.setBatch(null);
	}
	public int getNoOfStudent() {
		return students.size();
	}
	@Override
	public String toString() {
		return "Batch [bcode=" + bcode + ", subject=" + subject + ", trainer=" + trainer + ", timing=" + timing + "]";
	}
	
	

	
	
}
