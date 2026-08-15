package twelve.springboot.annotations;

import org.springframework.stereotype.Component;

@Component
public class Desktop implements Computer {

    public Desktop()
    {
        System.out.println("Desktop constructor called");
    }

    @Override
    public void compile()
    {
        System.out.println("Compiling in Laptop");
    }
}
