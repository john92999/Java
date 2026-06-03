public class eight_mutable_and_immutable {
    
    public static void main(String[] args) {
        String name = "John";
        name = name + "wesley";
        System.out.println("hello " + name);

        String s1 = "prasanth";
        String s2 = "prasanth";

        System.out.println(s1==s2); //The s1 and s2 key in the stack will reference the same memory point
        /*
        
        In heap we have a small space called the string constant pool
        in line 4 name was referencing to address 101 in heap which has the value John 
        in line 5 name will reference to new address 105 in heap which has the value John wesley
        The value in address 101 will be eligible for garbage collection to get some memory back

        By default strings are immutable so new string will be created in new address the old address willnot change
        */

    }

}
