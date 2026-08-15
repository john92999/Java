//If we don't want w=any cloumn to be part of tah table even if it is declared or not declared then we use transient

package six.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import six.model.Employee1;

public class LaunchFirstUpdate {

	public static void main(String[] args) 
	{
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Employee1.class).buildSessionFactory();
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		
		try 
		{
			session = sessionFactory.openSession();
			transaction = session.beginTransaction();
			Employee1 e = new Employee1();
			e.setEage(1);
			e.setEid(1);
			e.setEcity("Rohan");
			e.setEname("BLR");
			session.persist(e);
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
