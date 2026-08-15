package four.hibernate.app;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import four.hibernate.model.Student;

public class LaunchFirstApp {

	public static void main(String[] args) 
	{
		//Step 01 Configuration Object
		Configuration config = new Configuration();
		
		//Step 02 configure hibernate.cfg.xml file to configuration object
		config.configure("hibernate.config.xml");
		
		//Step 03 Create SessionFactory Object
		SessionFactory sessionFactory = config.buildSessionFactory();
		
		//Step 04 Get the session object from the Session Factory
		Session session= sessionFactory.openSession();
		
		//Step 05 Begin the Transaction with the session
		Transaction transaction = session.beginTransaction();
		
		Student student= new Student();
		student.setSid(1);
		student.setsName("Rohan");
		student.setsCity("Bengaluru");
		
		//Step 06 Perform operation
		session.save(student);
		
		//Step 07 Performing Transaction operations
		transaction.commit();
		
		//Step 08 Close the Session
		session.close();
	}

}
