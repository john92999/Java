package five.hibernate.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import five.hibernate.model.Student;

public class LaunchFirstUpdate {

	public static void main(String[] args) 
	{
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		
		try 
		{
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			Student st = new Student();
			st.setSid(2);
			st.setsCity("Mumbai");
			st.setsName("Harsh");
			
			//session.update(st);
			//session.saveOrUpdate(st)
			session.merge(st);
			
			//session.delete(st);
			session.remove(st);
			flag=true;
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
			if (flag==true)
				transaction.commit();
			else
				transaction.rollback();
			session.close();
			sessionFactory.close();
		}
	}

}
