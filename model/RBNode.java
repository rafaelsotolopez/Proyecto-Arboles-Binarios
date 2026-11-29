package model;

public class RBNode extends Node{
    private Node father;
    private Color color;

    public RBNode(int key, Node left, Node right, Node father, Color color) {
        super(key, left, right);
        this.father = father;
        this.color = color;
    }

    public Node getFather() {return father;}
    public void setFather(Node father) {this.father = father;}

    public Color getColor() {return color;}
    public void setColor(Color color) {this.color = color;}
}
