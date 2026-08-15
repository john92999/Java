package tewlve.app;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import tewlve.blob.Studentinfo;

public class LaunchStandardApp {

	public static void main(String[] args) throws IOException {
		Configuration config = null;
		SessionFactory sessionFactory = null;
		Session session = null;
		Transaction transaction = null;
		boolean flag = false;
		FileInputStream fis = null;
		byte[] image = null;
		FileReader reader = null;
		char textfile[] = null;
		
		config = new Configuration();
		config.configure();
		sessionFactory = config.buildSessionFactory();
		session = sessionFactory.openSession();
		
		try 
		{
			fis = new FileInputStream("C:\\Users\\MSI\\Downloads\\VS--MicrosoftTeamsmeetingMicrosoftTeams.jpg");
			image = new byte	[fis.available()];
			fis.read();
			
			File file = new File("C:\\Users\\MSI\\Downloads\\Dynatrace oneagent Token.txt");
			reader = new FileReader(file);
			textfile = new char[(int)file.length()];
			reader.read(textfile);
		} 
		catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		catch(Exception e) 
		{
			e.printStackTrace();
		}
		
		Studentinfo student = new Studentinfo();
		student.setsName("Rohan");
		student.setScity("London");
		student.setImage(image);
		student.setTextFile(textfile);
		
		try 
		{
			transaction = session.beginTransaction();
			session.persist(student);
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
			fis.close();
			reader.close();
		}
	}

}
