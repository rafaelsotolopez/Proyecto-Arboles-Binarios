package model;

public abstract class Node {
    public int key;
    public Node left;
    public Node right;

    public Node(int key, Node left, Node right) {
        this.key = key;
        this.left = left;
        this.right = right;
    }

}
