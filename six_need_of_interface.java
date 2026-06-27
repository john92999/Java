// class Laptop{
//     public void code(){
//         System.out.println("Code, compile,");
//     }
// }

// class Developer{
//     public void devApp(){
//         System.out.println("Developer is developing the application");
//     }
// }

// class Desktop{
//     public void code(){
//         System.out.println("Code, compile,: Faster....");
//     }
// }


// abstract class Computer{
//     abstract public void code();
// }

interface Computer{
    abstract public void code();
}


// class Laptop extends Computer{
//     public void code(){
//         System.out.println("Code, compile,");
//     }
// }


class Laptop implements Computer{
    public void code(){
        System.out.println("Code, compile,");
    }
}

// class Desktop extends Computer{
//     public void code(){
//         System.out.println("Code, compile,: Faster....");
//     }
// }

class Desktop implements Computer{
    public void code(){
        System.out.println("Code, compile,: Faster....");
    }
}


// class Developer{
//     public void devApp(Laptop lap){
//         lap.code();
//     }
// }

class Developer{
    public void devApp(Computer lap){
        lap.code();
    }
}


public class six_need_of_interface {
    public static void main(String[] args) {
        // Developer dev = new Developer();
        // dev.devApp();

        Laptop lap = new Laptop();
        Desktop desk = new Desktop();
        Developer dev = new Developer();
        // dev.devApp(lap);
        //dev.devApp(desk); // this will give error because devApp accepts Only Laptop object public void devApp(Laptop lap)

        Computer lap1 = new Laptop();
        Computer desk1 = new Desktop();
        dev.devApp(lap1);
        dev.devApp(desk1);

    }
}

/*

Developer will craete a application but he needs laptop first
Now instaed of laptop they will give you desktop
//dev.devApp(desk); // this will give error because devApp accepts Only Laptop object public void devApp(Laptop lap)
here we are making tight coupling between Developer and laptop
now after making a compueer calss and extending it we can give both Laptop and Desktop to the developer
*/