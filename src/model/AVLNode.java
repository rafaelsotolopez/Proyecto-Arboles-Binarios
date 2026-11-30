package model;

public class AVLNode extends Node{
    private int level;

    public AVLNode(int key, Node left, Node right, int level) {
        super(key, left, right);
        this.level = level;
    }

    public int getLevel() {return level;}
    public void setLevel(int level) {this.level = level;}
}
