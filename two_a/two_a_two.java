package two_a;

public class two_a_two{
    // int marks = 6;
    public int marks = 6;
    protected String surname = "Wesley";
}

class Launch{
    public void abc(){
        two_a_two obj1 = new two_a_two();
        System.out.println(obj1.surname);
    }
}
