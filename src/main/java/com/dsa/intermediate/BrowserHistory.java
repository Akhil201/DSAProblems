package com.dsa.intermediate;

import java.util.Stack;

public class BrowserHistory {

    static String currentStateUrl = "";
    static Stack<String> backwardStack = new Stack<>();
    static Stack<String> forwardStack = new Stack<>();

    static void visit_new_url(String url) {
        currentStateUrl = url;
        backwardStack.push(currentStateUrl);
    }

    static void pressBackward() {
        if(!backwardStack.empty()) {
            currentStateUrl = backwardStack.pop();
            forwardStack.push(currentStateUrl);
        } else {
            System.out.println("Not Available");
        }

    }

    static void pressforward() {
        if(!backwardStack.empty()) {
            currentStateUrl = forwardStack.peek();
            forwardStack.pop();
            backwardStack.push(currentStateUrl);
        } else {
            System.out.println("Not Available");
        }

    }

}
