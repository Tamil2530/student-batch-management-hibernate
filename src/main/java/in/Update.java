package in;

import java.util.List;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class Update {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Batch b2 = new Batch();
		b2.setBcode("M25");
		b2.setSubject("MT");
		b2.setTrainer("Rokesh");
		b2.setTiming("4:00 pm");
		
		Batch b = em.find(Batch.class, "M22");
		
		et.begin();
		em.persist(b2);
		List<Student> copy = List.copyOf(b2.getStudents());
		for(Student s : b.getStudents()) {
			b2.addStudent(s);
		}
		et.commit();
		System.out.println("Transction completed");
	}
}
