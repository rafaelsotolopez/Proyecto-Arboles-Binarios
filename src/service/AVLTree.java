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

    public boolean search(int key) {
        Node current = root;
        while (current != null) {
            if (key == current.key) return true;
            current = key < current.key ? current.left : current.right;
        }
        return false;
    }

    public void showTree() {
        System.out.print("\n");
        if (root == null) {
            System.out.print("(árbol vacío)\n");
            return;
        }
        show(root, "", true);
    }

    private void show(AVLNode node, String prefix, boolean last) {
        if (node == null) return;
        System.out.print(prefix + (last ? "└── " : "├── ") + node.key + "\n");
        String childPrefix = prefix + (last ? "    " : "│   ");
        if (node.left != null || node.right != null) {
            show((AVLNode) node.left, childPrefix, false);
            show((AVLNode) node.right, childPrefix, true);
        }
    }

    private int height(Node node){
        if(node==null) return -1;
        return ((AVLNode)node).getLevel();
    }

    private void updateHeight(AVLNode node){
        int hLeft=height(node.left);
        int hRight=height(node.right);
        node.setLevel(Math.max(hLeft,hRight)+1);
    }

    private AVLNode insertRec(int key,Node current){
        if(current==null){
            return new AVLNode(key,null,null,0);
        }

        if(key<current.key){
            current.left = insertRec(key,current.left);
        }else if(key>current.key){
            current.right = insertRec(key,current.right);
        }
        // Si key == current.key, se ignora para evitar duplicados

        return balance((AVLNode)current);
    }

    private AVLNode deleteRec(int key,Node current){
        if(current==null){
            return null;
        }

        if(key<current.key){
            current.left = deleteRec(key,current.left);
        }else if(key>current.key){
            current.right = deleteRec(key,current.right);
        }else{
            // Nodo encontrado: 0, 1 o 2 hijos
            if(current.left!=null && current.right!=null){
                AVLNode minRight=findMin((AVLNode)current.right);
                // Si tu Node no tiene setKey, reemplaza el nodo en vez de mutar key
                current.right = deleteRec(minRight.key,current.right);
                minRight.left = current.left;
                minRight.right = current.right;
                current=minRight;
            }else{
                current=(current.left!=null)?current.left:current.right;
            }
        }

        if(current==null){
            return null;
        }
        return balance((AVLNode)current);
    }

    private AVLNode findMin(AVLNode node){
        Node aux=node;
        while(aux.left!=null){
            aux=aux.left;
        }
        return (AVLNode)aux;
    }

    private AVLNode balance(AVLNode node){
        if(node==null) return null;

        int hLeft=height(node.left);
        int hRight=height(node.right);

        if(hLeft-hRight>MAX_DESBALANCE){
            if(height(node.left.left)>=height(node.left.right)){
                node=rotateRight(node);
            }else{
                node=doubleRotateLeftRight(node);
            }
        }else if(hRight-hLeft>MAX_DESBALANCE){
            if(height(node.right.right)>=height(node.right.left)){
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
        AVLNode k1=(AVLNode)k2.left;
        k2.left = k1.right;
        k1.right = k2;

        updateHeight(k2);
        updateHeight(k1);
        return k1;
    }

    // Rotacion simple a la izquierda (Caso Derecha-Derecha)
    private AVLNode rotateLeft(AVLNode k1){
        AVLNode k2=(AVLNode)k1.right;
        k1.right = k2.left;
        k2.left = k1;

        updateHeight(k1);
        updateHeight(k2);
        return k2;
    }

    // Rotacion doble Izquierda-Derecha
    private AVLNode doubleRotateLeftRight(AVLNode k3){
        k3.left = rotateLeft((AVLNode)k3.left);
        return rotateRight(k3);
    }

    // Rotacion doble Derecha-Izquierda
    private AVLNode doubleRotateRightLeft(AVLNode k1){
        k1.right = rotateRight((AVLNode)k1.right);
        return rotateLeft(k1);
    }
}
