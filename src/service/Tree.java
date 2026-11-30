package service;

import model.Node;

public interface Tree {

    void insert(Node node);
    boolean search(Node node);
    void delete(Node node);
    void showTree();
}