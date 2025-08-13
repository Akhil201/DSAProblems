package com.dsa.intermediate;

import java.util.*;
import java.util.stream.Collectors;

public class StackProblems {

    String bracesExpression = "{([])}";
    char[] expChars = bracesExpression.toCharArray();
    List<Character> openBraces = List.of('(','{','[');
    Stack<Character> stk = new Stack<>();

    public static void main(String[] args) {
        StackProblems sp = new StackProblems();
        System.out.println("Result is " + sp.makeStringGreat("s"));
//        Boolean bl = sp.validStringExpression();
//        System.out.println("This string is " + (bl ? "valid" : "invalid")+ " string");
    }

    public String makeStringGreat(String input) {

        String str = input;
        char[] expChars = input.toCharArray();
        Stack<Character> retnStk = new Stack<>();
        for(int i=0; i < expChars.length; i++) {
            System.out.println("char is : " + expChars[i]);
            if(!retnStk.empty()) {
                char peekItem = retnStk.peek();
                System.out.println("peek is :" + retnStk.peek() + " and char is : " + expChars[i]);
                if (Character.toUpperCase(peekItem) == expChars[i]) {
                    System.out.println("poping item: " + retnStk.peek());
                    retnStk.pop();
                } else {
                    retnStk.push(expChars[i]);
                }
            } else {
                retnStk.push(expChars[i]);
            }

        }
        return retnStk.stream()
                .map(String::valueOf)
                .collect(Collectors.joining());
    }



    public Boolean validStringExpression() {
        Boolean isValidString = true;
        for(int i=0; i < expChars.length; i++) {
            System.out.println("char is : " + expChars[i]);
            if(openBraces.contains(expChars[i])) {
                stk.push(expChars[i]);
            } else {
                if(!stk.empty()) {
                    char topChar = stk.peek();
                    if(!((topChar == '(' && expChars[i] == ')')
                    || (topChar == '{' && expChars[i] == '}')
                    || (topChar == '[' && expChars[i] == ']'))
                    ) {
                        System.out.println("peek is :" + stk.peek() + " and char is : " + expChars[i]);
                        isValidString = false;
                        return isValidString;
                    }
                    stk.pop();

                }
            }
        }
        if(!stk.empty()) {
            isValidString = false;
        }
        return isValidString;
    }




}
