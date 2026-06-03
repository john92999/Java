/* 

We have a memory in JVM which is called Stack which follows Lifo if we send 5,6,7 7 will comeout first
Every method will have it's own . each stack column will have key and value in below data is key and 10 is the value in main method stack
The r1 will called add method it will create another stack add. this add stack will have 2 keys n1 and n2 and then r1 value will be 7
obj variable will also be in the main stack and the new object new Calculator will be created in the heap memory
obj variable will also be in the main stack and the new object new Calculator will be created in the heap memory

heap is like a free space which expands, It has two sections the first section will have all the instance variable 
num=5 will be inside the heap as it is instance variable
The heap will also have the defination of add(), the actual area which the add will consume is of stack this will have the address example 101
For obj1 it will create another storage in heap which has num=5 and add() if this addres is 105, The obj1 value in the stack will be 105
In the stack the obj will reference this it has the key as obj and the value will be 101 wihich it will reference the add in the heap memory


Local variable will be inside stack
Instance variable will be in the heap

*/

public class six_stack_and_heap {
    
    public static void main(String[] args) {
        
        int data = 10;
        Calculator obj = new Calculator(); // obj is the reference variable
        Calculator obj1 = new Calculator();
        int r1 = obj.add(3, 4);
        System.out.println(r1);

    }

}

class Calculator{
    int num = 5; // This is called instance variable

    public int add (int n1, int n2){
        return n1+n2;
    }

}
