package twelve.springboot.annotations;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer
{

    public Laptop()
    {
        System.out.println("Laptop computer constructor");
    }

    @Override
    public void compile()
    {
        System.out.println("Compiling in Laptop");
    }
}
