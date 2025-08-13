package com.dsa.intermediate;

import java.util.Stack;

public class TreeFirstExample {

    public static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val) {
            this.val = val;
        }
    }

    static class Pair {
        TreeNode node ;
        int depth;

        public Pair(TreeNode node, int depth) {
            this.node = node;
            this.depth = depth;
        }
    }

    int maxDepth() {
        int ans = 0;
        TreeNode root = new TreeNode(1);
        Stack<Pair> tree = new Stack<>();

        tree.push(new Pair(root, 1));
        while (!tree.empty()) {
            Pair pr = tree.peek();
            tree.pop();
            TreeNode nd = pr.node;
            int depth = pr.depth;

            ans = Math.max(ans, depth);
            if(nd.left == null) {
                tree.push(new Pair(nd.left, depth + 1));
            }

            if(nd.right == null) {
                tree.push(new Pair(nd.right, depth + 1));
            }


        }


        return ans;
    }

//    public int maxDepth(TreeNode node) {
//        if(node == null)
//            return 0;
//
//        int left = maxDepth(node.left);
//        int right = maxDepth(node.right);
//        return Math.max(left,right) + 1;
//
//    }




//    public static void main(String[] args) {
//        TreeNode root = new TreeNode(0);
//        TreeNode one = new TreeNode(1);
//        TreeNode two = new TreeNode(2);
//        root.left = one;
//        root.right = two;
//
//    }


}
