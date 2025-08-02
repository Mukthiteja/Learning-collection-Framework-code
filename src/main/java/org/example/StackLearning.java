package org.example;

import java.util.Arrays;
import java.util.Stack;

public class StackLearning {
    public static void main(String[] args) {
        int[] array = {20,1,30,40,50};
        Stack<Integer> s = new Stack<>();
        s.push(20);
        s.push(30);
        s.push(25);
        s.push(15);
        s.add(30);// it will works but not recommended
        System.out.println("stack" +s);

        //to get the top element
        System.out.println(s.peek());

        //to get the reverse of the stack
        System.out.println(s.reversed());

        //to check the stack is empty or not
        System.out.println(s.empty());

        //to remove the elements
        s.pop();
        System.out.println("stack"+s);
        System.out.println(s.contains(30));
        //reverse of the array using the stack
        System.out.println(Arrays.toString(array));

        System.out.println(Arrays.toString(reverse(array)));

    }

    public static int[] reverse(int[] array){
        int[] arr = new int[array.length];
        Stack<Integer> s= new Stack<>();
        for(Integer element:array){
            s.push(element);
        }
        for(int i=0;i< array.length;i++){
            arr[i]= s.pop();
        }
        return arr;
    }
}
