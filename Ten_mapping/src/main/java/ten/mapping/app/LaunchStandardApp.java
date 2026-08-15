package ten.mapping.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import ten.mapping.model.Answer;
import ten.mapping.model.Question;


public class LaunchStandardApp {

	public static void main(String[] args) {
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		
		config = new Configuration();
		config.configure();
		sessionFactory = config.buildSessionFactory();
		session = sessionFactory.openSession();
		
		Question q1 = new Question();
		q1.setId(1);
		q1.setQuestion("What is hibernate");
		
		Answer answer1 = new Answer();
		answer1.setId(1);
		answer1.setAnswer("Hibernate is an ORM Framework");
		q1.setAnswer(answer1);
		
		Question q2 = new Question();
		q2.setId(2);
		q2.setQuestion("What is hibernate");
		
		Answer answer2 = new Answer();
		answer1.setId(2);
		answer1.setAnswer("It is a specification used to persists");
		
		q2.setAnswer(answer2);
		
		
		try 
		{
			transaction = session.beginTransaction();
			session.persist(q1);
			session.persist(q2);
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
		}	}

}
