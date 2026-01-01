package in;



import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

public class MainClass {

	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		
		Batch b = new Batch();
		b.setBcode("M22");
		b.setSubject("Apti");
		b.setTrainer("Guhan");
		b.setTiming("2:00 pm");
//		b.setNoOfStudent(150);
		
		Student s1 = new Student();
		s1.setName("Tamil");
		s1.setEmail("tamil@gmail.com");
		s1.setPhone(147852);
		s1.setGender("Male");
		b.addStudent(s1);
		
		Student s2 = new Student();
		s2.setName("Yoga");
		s2.setEmail("yoga@gmail.com");
		s2.setPhone(258963);
		s2.setGender("Male");
		b.addStudent(s2);
		
		Student  s3 = new Student();
		s3.setName("Selvan");
		s3.setEmail("selvan@gmail.com");
		s3.setPhone(963852);
		s3.setGender("Male");
		b.addStudent(s3);
		
		
		
		
		
		et.begin();
		em.persist(b);
		et.commit();
		
		System.out.println("Data is creared and Insert");
	}
}
