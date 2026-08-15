package nine.hibernate.app;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.cfg.Configuration;

import jakarta.persistence.Cacheable;
import nine.hibernate.model.Student;

public class LaunchFirstUpdate {

	public static void main(String[] args) 
	{
		SessionFactory sessionFactory = new Configuration().configure().addAnnotatedClass(Student.class).buildSessionFactory();
		Session session =  null;
		Session session2 = null;
		try 
		{
			session = sessionFactory.openSession();
			Student student = session.get(Student.class, 1);
			System.out.println(student);
			Student student2 = session.get(Student.class, 1);
			System.out.println(student2);
			Student student3 = session2.get(Student.class, 1);
			System.out.println(student3);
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

/*
 * Here When we run twice using the same session object the SQl query will be called only once.
 * This is because based on the ID, Mapping details and Configuration details hibernate will trigger the query and it will create the JDBC environment and based on that it will be able to fetch the details
 * Based on this hibernate will create the object and perform the injections using the setter, all the data will be added into this object and this object behind the scenes will create a level 1 caching
 * 
 * 
 * When we created session2 object there will be one more cache memory within the session2 there will be level1 caching.
 * 
 * 
 * 
 * If we want to have one common cache object for entire session then Level2 caching comes into picture
 * the most common caching is EH cache done by Apache team
 * 
 * When using second level cache we need to use these two in our pom.xml file
 *      <property name="hibernate.cache.region.factory_class">org.hibernate.cache.ehcache.EhCacheRegionFactory</property>
        <property name="hibernate.cache.use_second_level_cache">true</property>
        
        
  Also on table needs to use the cacheable and Cache annotation
  	@Cacheable
	@Cache(usage=CacheConcurrencyStrategy.READ_ONLY)
	
	So after doing this even if we create multiple session objects Session1, Session2 etc if we want to get a particular customer details only once for the entire application will be trigerred
 * */

