package ten.spring.lazyinit;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;


public class App
{
    public static void main( String[] args )
    {
        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");
        Alien obj1 = context.getBean("alien1", Alien.class);
        //here instead of typecasting it as (Alien) we will use Alien.class to get the Alien object
        System.out.println(obj1.getAge());
        obj1.code();

        Desktop obj2 = context.getBean(Desktop.class);
    }
}
