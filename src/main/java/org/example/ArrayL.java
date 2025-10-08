package org.example;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class ArrayL {
    public static void main(String[] args) {

        ArrayList<Integer> arrayList = new ArrayList<>();

        List<Integer> listArray = new ArrayList<>();

        System.out.println(arrayList.size());

        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(5);

        System.out.println(arrayList.size());

        arrayList.remove(2);

        System.out.println(arrayList);

        for (int i = 0; i < arrayList.size(); i++){
            System.out.print(arrayList.get(i)+" ");
        }
        System.out.println();

        for(Integer a : arrayList){
            System.out.println(a+" ");
        }

        System.out.println(arrayList.contains(2));

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(3);
        linkedList.add(5);
        linkedList.add(7);
        linkedList.p

        linkedList.add(2, 10);

        System.out.println(linkedList);


    }
}
