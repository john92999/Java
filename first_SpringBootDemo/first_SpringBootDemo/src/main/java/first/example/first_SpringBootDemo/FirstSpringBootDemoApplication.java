package first.example.first_SpringBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class FirstSpringBootDemoApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(FirstSpringBootDemoApplication.class, args);
		System.out.println("Hello World");

		Alien obj  = context.getBean(Alien.class);
		obj.code();
	}

}
