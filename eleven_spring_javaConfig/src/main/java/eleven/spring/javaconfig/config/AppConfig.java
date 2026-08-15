package eleven.spring.javaconfig.config;

import eleven.spring.javaconfig.Alien;
import eleven.spring.javaconfig.Computer;
import eleven.spring.javaconfig.Desktop;
import eleven.spring.javaconfig.Laptop;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.*;

@Configuration
@ComponentScan("eleven.spring.javaconfig")
public class AppConfig
{
//    @Bean
//    public Alien alien(@Qualifier("desktop1") Computer com)
//    {
//        Alien obj = new Alien();
//        obj.setAge(25);
//        obj.setCom(com); //Here we are making tight coupling
//        return new Alien();
//    }
//
//    @Bean
//    public Laptop laptop()
//    {
//        return new Laptop();
//    }
//
//    @Bean
//    @Primary
//    public Desktop desktop()
//    {
//        return new Desktop();
//    }
}
