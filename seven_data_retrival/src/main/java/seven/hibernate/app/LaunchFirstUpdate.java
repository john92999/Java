package seven.hibernate.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import seven.hibernate.model.Student;

public class LaunchFirstUpdate {

	public static void main(String[] args) 
	{
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
		Session session =  null;
		try 
		{
			session = sessionFactory.openSession();
			//Student student = session.get(Student.class, 1);
			//Student student = session.load (Student.class, 1);
			Student student = session.getReference(Student.class, 1);
			System.out.println(student);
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
			session.close();
			sessionFactory.close();
		}
	}

}
