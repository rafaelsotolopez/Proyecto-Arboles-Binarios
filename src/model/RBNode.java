package model;

public class RBNode extends Node{
    public RBNode father;
    public Color color;

    public RBNode(int key, Node left, Node right, RBNode father, Color color) {
        super(key, left, right);
        this.father = father;
        this.color = color;
    }

}
