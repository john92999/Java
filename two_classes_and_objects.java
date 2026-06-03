class Calculator
{
    int a;

    // public int add() //Method
    // {
    //     System.out.println("In add");
    //     return 0; //here we need to return a intiger as we used public int add() here int is the return type
    // }

    public int add(int n1 , int n2){
        int r = n1 + n2;
        return r;
    }
}

public class two_classes_and_objects {
    public static void main(String[] args) {
        int num1=4, num2=5; // These are called primitive variable
        //int result = num1 + num2; //If we want to use a phone we donot manufacture but we will buy it from some vendor similarly we can call another class to do addition
        //System.out.println(result);

        Calculator calc = new Calculator();//here we are creating variable to type calculator and calc is called reference varaible
        //calc.add(); // This will call the add method

        //int result = calc.add(); //the add method is returning intiger so we store that in return variable
        //System.out.println(result);

        int result = calc.add(num1, num2);
        System.out.println(result);
    }
}
