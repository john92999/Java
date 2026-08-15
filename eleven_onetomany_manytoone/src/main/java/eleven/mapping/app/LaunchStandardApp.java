package eleven.mapping.app;

import java.util.ArrayList;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import eleven.mapping.model.Answer;
import eleven.mapping.model.Question;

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
		
//		Question q1 = new Question();
//		q1.setId(1);
//		q1.setQuestion("What is Hibernate");
//		
//		Answer answer1 = new Answer();
//		answer1.setId(1);
//		answer1.setAnswer("Hibernate is an ORM Framework");
//		answer1.setQuestion(q1);
//		
//		Answer answer2 = new Answer();
//		answer2.setId(2);
//		answer2.setAnswer("Hibernate is an Implementation of JPA");
//		answer2.setQuestion(q1);
//		
//		List<Answer> answers = new ArrayList<Answer>();
//		answers.add(answer1);
//		answers.add(answer2);
//		
//		q1.setAnswerList(answers);
		
		Question question = session.get(Question.class, 1);
		System.out.println(question.getQuestion());
		question.getAnswerList().forEach((a) -> System.out.println(a));
		
		
		
		try 
		{
			transaction = session.beginTransaction();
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
