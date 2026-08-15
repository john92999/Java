package four.hibernate.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import four.hibernate.model.Student;

public class LaunchSecondApp {

	public static void main(String[] args) 
	{
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		
		config = new Configuration();
		
		config.configure();
		
		sessionFactory=config.buildSessionFactory();
		
		session = sessionFactory.openSession();
		
		Student student = new Student();
		student.setSid(2);
		student.setsName("Rohit");
		student.setsCity("Bengaluru");
		
		try 
		{
			transaction = session.beginTransaction();
			session.persist(student); //instead of save we can use persists
			flag = true;
		}
		catch(HibernateException e)
		{
			e.printStackTrace();
		}
		catch(Exception e)
		{
			e.printStackTrace();
		}
		finally
		{
			if(flag == true) 
			{
				transaction.commit();
			}
			else 
			{
				transaction.rollback();
			}
			session.close();
			sessionFactory.close();
		}
	}

}
