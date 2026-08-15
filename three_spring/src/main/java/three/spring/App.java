package three.spring;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext();
        Alien obj = (Alien) context.getBean("alien");
//        Alien obj = new Alien();
//        obj.code();
    }
}
