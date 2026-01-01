package in;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class AddStudent {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Batch b = em.find(Batch.class, "M22");
		
		Student s4 = new Student();
		s4.setName("Mano");
		s4.setEmail("Mano@gmail.com");
		s4.setPhone(2587946);
		s4.setGender("Male");
		b.addStudent(s4);
		et.begin();
		em.persist(s4);
		et.commit();
		System.out.println("Add the data");
		
	}
}
