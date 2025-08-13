package com.dsa.intermediate;

import java.util.*;

public class QueueProblems {



    public static void main(String[] args) {
        Queue<Integer> qu = new LinkedList<>();
        qu.offer(1);
        qu.offer(2);
        qu.offer(3);
        qu.offer(4);
        qu.offer(5);

        System.out.println(" item: "+ qu.peek());
        System.out.println(" item: "+ qu.poll());
        System.out.println(" item: "+ qu.peek());
        System.out.println(" item: "+ qu.poll());
        System.out.println(" item: "+ qu.peek());
        System.out.println(" item: "+ qu.poll());
        System.out.println(" item: "+ qu.peek());
        System.out.println(" item: "+ qu.poll());
        System.out.println(" item: "+ qu.peek());
        System.out.println(" item: "+ qu.poll());
        System.out.println(" item: "+ qu.poll());



    }



}
