package two.example.two_SpringBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class TwoSpringBootDemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(TwoSpringBootDemoApplication.class, args);
		ApplicationContext context = SpringApplication.run(TwoSpringBootDemoApplication.class, args);
		System.out.println("Hello World");

		Alien obj  = context.getBean(Alien.class);
		obj.code();
	}

}
