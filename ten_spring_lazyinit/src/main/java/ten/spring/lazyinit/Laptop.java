package ten.spring.lazyinit;

public class Laptop implements Computer
{
    public Laptop()
    {
        System.out.println("Laptop object created");
    }

    @Override
    public void compile() {
        System.out.println("Compiling using laptop");
    }
}
