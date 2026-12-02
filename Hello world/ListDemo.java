package com.kiki;

import java.util.*;

public class ListDemo {

    static void main(String[] args) {
        Comparator<Integer>com=new Comparator<Integer>(){

            @Override
            public int compare(Integer num1, Integer num2) {
                if(num1%10 > num2%10) {
                    return 1;
                }else{
                return -1;}
            }
        };
        List<Integer>list= new ArrayList<>();
        list.add(1);
        list.add(22);
        list.add(63);
        list.add(44);

        Collections.sort(list, Collections.reverseOrder());//sorting starting from the largest
        Iterator<Integer>iterator = list.iterator();

        while(iterator.hasNext()) {
            System.out.println(iterator.next());
        }

    }
}