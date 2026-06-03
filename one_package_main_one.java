import one_tools.*;
import java.util.ArrayList;
import java.lang.*;

public class one_package_main_one{
    public static void main(String args[]){
        one_calc_two obj1 = new one_calc_two();
        int n1 = obj1.add(2,3);
        System.out.println(n1);

        one_advalc_three obj2 = new one_advalc_three();
        int n2 = obj2.division(6,3);
        System.out.println(n2);

        ArrayList list = new ArrayList();
    }
}

/*
* All classes in Java belong to a package and we can import the package
* name and then the class name
* System.out.println belongs to a package java.lang
* By default all the class import java.lang
* If we want to import all classes belonging to a particular file we can use *
*/
