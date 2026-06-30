class Student<T> {
    T obj;

    Student(T obj) {
        this.obj = obj;
    }

    public void disp() {
        System.out.println("Type of data passed here T : " + obj.getClass().getName());
    }

    public T getObj() {
        return obj;
    }
}

public class one_need_of_generics {
    public static void main(String[] args) {

        Student<Integer> st = new Student<>(10);
        st.disp();
        System.out.println(st.getObj());

        Student<String> st1 = new Student<>("java");
        st.disp();
        System.out.println(st.getObj());
    }
}

/*

I have to store names of certain students but at a time a variable can hold only one value
if we think of array array can hold only one type of data
or else we can use Array List but if we use Arraylist without specifying types the variables will be of type object and if we want to use we need to implicitly type cast it to use it.
if we use the Arraylist<String> with type it is called generics or type safety

when we are working on Array list we can apply ArrayList<Student> list = new ArrayList<>(); and this generics but can we do it apart from Collections in a class.
To use it we need to apply the T behind the class which means any type of data we can pass, T obj menas any type of object

*/