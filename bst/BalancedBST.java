
package bst;

import java.util.ArrayList;

public class BalancedBST {

    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    // Step 1: Inorder traversal
    public static void inorder(Node root, ArrayList<Integer> arr) {

        if (root == null) {
            return;
        } 

        inorder(root.left, arr);
        arr.add(root.data);
        inorder(root.right, arr);
    }

    // Step 2: Create balanced BST
    public static Node createBST(ArrayList<Integer> arr, int st, int end) {

        if (st > end) {
            return null;
        }

        int mid = st + (end - st) / 2;

        Node root = new Node(arr.get(mid));

        root.left = createBST(arr, st, mid - 1);
        root.right = createBST(arr, mid + 1, end);

        return root;
    }

    // Step 3: Convert BST to balanced BST
    public static Node balanceBST(Node root) {

        ArrayList<Integer> arr = new ArrayList<>();

        inorder(root, arr);

        return createBST(arr, 0, arr.size() - 1);
    }

    // Preorder traversal
    public static void preOrder(Node root) {

        if (root == null) {
            return;
        }

        System.out.print(root.data + " ");

        preOrder(root.left);
        preOrder(root.right);
    }

    public static void main(String[] args) {

       Node root = new Node(8);

        root.left = new Node(6);
        root.left.left = new Node(5);
        root.left.left.left = new Node(3);

        root.right = new Node(10);
        root.right.right = new Node(11);
        root.right.right.right = new Node(12);
             

        System.out.println("Balanced BST:");

        root = balanceBST(root);

        preOrder(root);
    }
}

