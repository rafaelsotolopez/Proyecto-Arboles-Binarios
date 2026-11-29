package service;

import model.AVLNode;
import model.Node;

public class AVLTree{
    private static final int MAX_DESBALANCE=1;
    private AVLNode root;

    public void insert(int key){
        root=insertRec(key,root);
    }

    public void delete(int key){
        root=deleteRec(key,root);
    }

    private int height(Node node){
        if(node==null) return -1;
        return ((AVLNode)node).getLevel();
    }

    private void updateHeight(AVLNode node){
        int hLeft=height(node.getLeft());
        int hRight=height(node.getRight());
        node.setLevel(Math.max(hLeft,hRight)+1);
    }

    private AVLNode insertRec(int key,Node current){
        if(current==null){
            return new AVLNode(key,null,null,0);
        }

        if(key<current.getKey()){
            current.setLeft(insertRec(key,current.getLeft()));
        }else if(key>current.getKey()){
            current.setRight(insertRec(key,current.getRight()));
        }
        // Si key == current.getKey(), se ignora para evitar duplicados

        return balance((AVLNode)current);
    }

    private AVLNode deleteRec(int key,Node current){
        if(current==null){
            return null;
        }

        if(key<current.getKey()){
            current.setLeft(deleteRec(key,current.getLeft()));
        }else if(key>current.getKey()){
            current.setRight(deleteRec(key,current.getRight()));
        }else{
            // Nodo encontrado: 0, 1 o 2 hijos
            if(current.getLeft()!=null && current.getRight()!=null){
                AVLNode minRight=findMin((AVLNode)current.getRight());
                // Si tu Node no tiene setKey, reemplaza el nodo en vez de mutar key
                current.setRight(deleteRec(minRight.getKey(),current.getRight()));
                minRight.setLeft(current.getLeft());
                minRight.setRight(current.getRight());
                current=minRight;
            }else{
                current=(current.getLeft()!=null)?current.getLeft():current.getRight();
            }
        }

        if(current==null){
            return null;
        }
        return balance((AVLNode)current);
    }

    private AVLNode findMin(AVLNode node){
        Node aux=node;
        while(aux.getLeft()!=null){
            aux=aux.getLeft();
        }
        return (AVLNode)aux;
    }

    private AVLNode balance(AVLNode node){
        if(node==null) return null;

        int hLeft=height(node.getLeft());
        int hRight=height(node.getRight());

        if(hLeft-hRight>MAX_DESBALANCE){
            if(height(node.getLeft().getLeft())>=height(node.getLeft().getRight())){
                node=rotateRight(node);
            }else{
                node=doubleRotateLeftRight(node);
            }
        }else if(hRight-hLeft>MAX_DESBALANCE){
            if(height(node.getRight().getRight())>=height(node.getRight().getLeft())){
                node=rotateLeft(node);
            }else{
                node=doubleRotateRightLeft(node);
            }
        }

        updateHeight(node);
        return node;
    }

    // Rotacion simple a la derecha (Caso Izquierda-Izquierda)
    private AVLNode rotateRight(AVLNode k2){
        AVLNode k1=(AVLNode)k2.getLeft();
        k2.setLeft(k1.getRight());
        k1.setRight(k2);

        updateHeight(k2);
        updateHeight(k1);
        return k1;
    }

    // Rotacion simple a la izquierda (Caso Derecha-Derecha)
    private AVLNode rotateLeft(AVLNode k1){
        AVLNode k2=(AVLNode)k1.getRight();
        k1.setRight(k2.getLeft());
        k2.setLeft(k1);

        updateHeight(k1);
        updateHeight(k2);
        return k2;
    }

    // Rotacion doble Izquierda-Derecha
    private AVLNode doubleRotateLeftRight(AVLNode k3){
        k3.setLeft(rotateLeft((AVLNode)k3.getLeft()));
        return rotateRight(k3);
    }

    // Rotacion doble Derecha-Izquierda
    private AVLNode doubleRotateRightLeft(AVLNode k1){
        k1.setRight(rotateRight((AVLNode)k1.getRight()));
        return rotateLeft(k1);
    }
}
