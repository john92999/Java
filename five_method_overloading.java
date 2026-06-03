public class five_method_overloading {
    public static void main(String[] args) {
        Calculator obj = new Calculator();
        int r1 = obj.add(3,4);
        System.out.println(r1);
    }
}

class Calculator{
    public int add(int n1, int n2){ //sometimes when we need to add 3 numbers or sometimes 4 numbers then this is not possible
        return n1+n2;
    }
    public int add(int n1, int n2, int n3){
        return n1+n2+n3;
    }
    public double add( double n1, int n2, int n3){
        return n1+n2+n3;
    }
}

