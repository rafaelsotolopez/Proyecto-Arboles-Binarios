package service;

import model.Node;

public class RedBlackTree implements Tree{
    private final Node root;
    private static int size = 0;

    public RedBlackTree() {
        root = null;
    }

    public static int getSize() {return size;}

    @Override
    public void insert(Node node) {

    }

    @Override
    public boolean search(Node node) {
        return false;
    }

    @Override
    public void delete(Node node) {

    }

    @Override
    public void showTree() {

    }
}
