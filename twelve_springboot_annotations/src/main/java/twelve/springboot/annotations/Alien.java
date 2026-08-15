package twelve.springboot.annotations;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class Alien
{
    @Autowired
    @Qualifier("desktop")
    private Computer com;

    public Alien()
    {
        System.out.println("Object Created");
    }
}
