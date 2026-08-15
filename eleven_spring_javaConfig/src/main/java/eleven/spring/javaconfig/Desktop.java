package eleven.spring.javaconfig;

import org.springframework.stereotype.Component;

@Component("com2")
public class Desktop implements Computer
{
    public Desktop()
    {
        System.out.println("Desktop object created");
    }

    @Override
    public void compile()
    {
        System.out.println("Compiling in Desktop");
    }
}
