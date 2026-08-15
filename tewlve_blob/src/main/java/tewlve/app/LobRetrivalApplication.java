package tewlve.app;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.FileWriter;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import tewlve.blob.Studentinfo;

public class LobRetrivalApplication {

	public static void main(String[] args) {
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		FileOutputStream fos = null;
		byte[] image = null;
		FileReader reader = null;
		char textfile[] = null;
		
		config = new Configuration();
		config.configure();
		sessionFactory = config.buildSessionFactory();
		session = sessionFactory.openSession();
		Studentinfo studentinfo = session.get(Studentinfo.class, 1);
		
		try 
		{
			fos = new FileOutputStream("Java.jpg");
			FileWriter write = new FileWriter("PersonalInfo.txt");
			fos.write(Studentinfo.getImage());
			writer.write(Studentinfo.getTextFile());
			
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
			fos.close();
			writer.close();
		}

	}

}
