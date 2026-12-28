
//Pascal naming coventions - AddTwoNumbers(class,abstract,interfaces)
//Camel - addTwoNumbers (variable,methods)
//final float GRAVITATION_PULL = 9.8F;//to give name in a caps for a constants one
//final double PI = 3.14;

import java.util.*;

public class Main{
    public static void main(String args[]){
        //Primitive Datatypes
        int price = 100;
        boolean isActive = true;
        byte age = 28;
        char initial = 'G';
        short numberOfStudents = 33;
        long phoneNumber = 7010992621L;
        float PI = 3.14F;
        double number = 333.555D;
        //shift+alt+down arrow => for duplicate rows
        //ctrl+esc ku keela irukka button for terminal
        System.out.println(price);
        System.out.println(isActive);
        System.out.println(initial);
        System.out.println(age);
        System.out.println(numberOfStudents);
        System.out.println(phoneNumber);
        //non-primitive(String,Array,Linkedlist)
        String studentName = "Mohanapriya";
        System.out.println(studentName);
        
        //Array
        int[] numbers = {1,2,3,4,5};
        System.out.println(numbers);
        System.out.println(Arrays.toString(numbers));

        //LinkedList
        LinkedList<Integer> list = new LinkedList<>();
        LinkedList<Integer> reverse = new LinkedList<>();
        list.add(100);
        list.add(200);
        list.add(300);
        
        Stack <Integer> stack1 = new Stack<>();
        stack1.push(list.removeFirst());
        stack1.push(list.removeFirst());
        stack1.push(list.removeFirst());

        reverse.addLast(stack1.pop());
        reverse.addLast(stack1.pop());
        reverse.addLast(stack1.pop());
        System.out.println(reverse);

        int num1 = 45;//implicit
        int num2 = 55;
        float num3 = 6;
        System.out.println((float)num1/num2);//explicit
        System.out.println(num1>num2);

        //ternary operator
        int mark = 50;
        String result = (mark >= 50) ? "Pass" : "Fail";
        System.out.println(result);

        //another example
        String rain = "yes";
        String finalResult = (rain == "yes") ? "Take an umberella" : "Not required";
        System.out.println(finalResult);

        //for loop
        for(int i=0;i<=10;i++){
            System.out.println(i);
        }

        //while loop
        int i=0;
        while(i<=10){
            System.out.print(i);
            i++;
        }

        //foreach loop
        String[] names = {"Mohanapriya","John","Joseph"};
        for (String name : names){
            System.out.println(name);
        }


    }

}
