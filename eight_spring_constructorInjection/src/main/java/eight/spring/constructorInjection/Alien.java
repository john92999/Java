package eight.spring.constructorInjection;

import java.beans.ConstructorProperties;

public class Alien
{
    private int age;
    private int salary;
    private Laptop lap = new Laptop();
    public Alien()
    {
        System.out.println("Object Created");
    }

//    public Alien(int age)
//    {
//        System.out.println("Para constructor called");
//        this.age = age;
//    }


//    public Alien(int age, Laptop lap) {
//        this.age = age;
//        this.lap = lap;
//    }


    @ConstructorProperties({"age", "salary", "lap1"})
    public Alien(int age, int salary, Laptop lap) {
        this.age = age;
        this.salary = salary;
        this.lap = lap;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        System.out.println("Setter Called");
        this.age = age;
    }

    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        this.lap = lap;
    }

    public void code()
    {
        System.out.println("Coding");
        lap.compile();
    }
}
