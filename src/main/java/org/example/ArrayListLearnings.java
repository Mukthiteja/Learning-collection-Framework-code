package org.example;

import java.util.*;

public class ArrayListLearnings {
    public static void main(String[] args) {
        List<Integer> list = new java.util.ArrayList<>();
        //adding the elements to the array list
        list.add(1);
        list.add(20);
        list.add(40);

        //adding the multiple elements to the array list
        List<Integer> newList = new java.util.ArrayList<>();
        newList.add(30);
        newList.add(50);
        list.addAll(newList);

        //adding the element at the particular index
        list.add(3,100);

        // size of the list
        System.out.println(list.size());

        //geting the element by index and value
        System.out.println(list.get(1));
        System.out.println(list.get(Integer.valueOf(1)));

        //checking the element present or not
        System.out.println(list.contains(30));

        //remove the element by the index and value
        list.remove(1);
        System.out.println(list);
        list.remove(Integer.valueOf(30));
        System.out.println(list);

        //Iterator
        Iterator<Integer> it = list.iterator();
        while(it.hasNext()){
            System.out.println("elements" + it.next());
        }
        System.out.println(list);

    }
}
