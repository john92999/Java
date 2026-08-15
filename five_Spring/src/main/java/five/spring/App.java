package five.spring;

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
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
//        Alien obj = (Alien) context.getBean("alien");
//        obj.code();
        Alien obj1 = (Alien) context.getBean("alien1");
        obj1.age=21;
        System.out.println(obj1.age);

        Alien obj2 = (Alien) context.getBean("alien1");
        System.out.println(obj2.age);
    }
}
