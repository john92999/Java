import two_a.*;

public class two_access_modifiers_one{
    public static void main(String args[]){
        two_a_two obj1 = new two_a_two();

        //System.out.println(obj1.marks);
        System.out.println(obj1.marks);

        two_b_three obj1b = new two_b_three();
        System.out.println(obj1b.number);

        //Launch obj2 = new Launch();
        //System.out.println(obj2);
    }
}

/*
* We have seen public and private access modifier but beyond that we can have more protected and default as well
* If the value is in different package to access it we need to write it in a public or private
* If the value is in the same package to access it we need not make the variable public or private
* This public and private is same for methods too
*
* Private variables will be in the same class they cannot be used outside the class
*
* If we do not write any access modifier then it is default means it can be accessed within the same package
*
* protected works only within the same file it cannot be accessed out.
*/
