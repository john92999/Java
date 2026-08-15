package nine.spring;

import java.beans.ConstructorProperties;

public class Alien
{
    private int age;
    private Computer com;
    public Alien()
    {
        System.out.println("Object Created");
    }

//    public Alien(int age)
//    {
//        System.out.println("Para constructor called");
//        this.age = age;
//    }


    public Alien(int age, Computer com) {
        this.age = age;
        this.com = com;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Setter Called");
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    public void setCom(Computer com) {
        this.com = com;
    }

    public void code(){
        System.out.println("Coding");
        com.compile();
    }
}
