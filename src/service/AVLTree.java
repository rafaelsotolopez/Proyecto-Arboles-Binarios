package service;

import model.AVLNode;
import model.Node;

/**
 * Árbol binario de búsqueda que mantiene su altura equilibrada después de
 * insertar o eliminar claves. Cada nodo guarda su altura, que en este proyecto
 * se almacena en el campo llamado nivel.
 */
public class AVLTree{
    /** Diferencia máxima permitida entre las alturas de las ramas de un nodo. */
    private static final int MAX_DESBALANCE=1;
    /** Raíz actual, o {@code null} cuando el árbol no tiene claves. */
    private AVLNode root;

    /**
     * Agrega una clave y reorganiza las ramas necesarias para conservar el
     * equilibrio AVL. Las claves repetidas se omiten.
     *
     * @param key clave entera que se desea agregar
     */
    public void insert(int key){
        root=insertRec(key,root);
    }

    /**
     * Elimina la clave indicada cuando está presente y restaura el equilibrio
     * desde la rama afectada hasta la raíz.
     *
     * @param key clave entera que se desea eliminar
     */
    public void delete(int key){
        root=deleteRec(key,root);
    }

    /**
     * Busca una clave siguiendo el orden del árbol binario de búsqueda.
     *
     * @param key clave que se desea localizar
     * @return {@code true} si la clave está en el árbol
     */
    public boolean search(int key) {
        Node current = root;
        while (current != null) {
            if (key == current.key) return true;
            current = key < current.key ? current.left : current.right;
        }
        return false;
    }

    /**
     * Imprime el árbol con sangrías que muestran la relación entre sus nodos.
     * Si no contiene claves, informa que está vacío.
     */
    public void showTree() {
        System.out.print("\n");
        if (root == null) {
            System.out.print("(árbol vacío)\n");
            return;
        }
        show(root, "", true);
    }

    /** Recorre e imprime de forma recursiva una rama del árbol. */
    private void show(AVLNode node, String prefix, boolean last) {
        if (node == null) return;
        System.out.print(prefix + (last ? "└── " : "├── ") + node.key + "\n");
        String childPrefix = prefix + (last ? "    " : "│   ");
        if (node.left != null || node.right != null) {
            show((AVLNode) node.left, childPrefix, false);
            show((AVLNode) node.right, childPrefix, true);
        }
    }

    /** Devuelve la altura guardada del nodo o {@code -1} si no existe. */
    private int height(Node node){
        if(node==null) return -1;
        return ((AVLNode)node).getLevel();
    }

    /** Actualiza la altura de un nodo a partir de las alturas de sus hijos. */
    private void updateHeight(AVLNode node){
        int hLeft=height(node.left);
        int hRight=height(node.right);
        node.setLevel(Math.max(hLeft,hRight)+1);
    }

    /**
     * Inserta recursivamente una clave y equilibra cada nodo al regresar.
     * Si la clave ya existe, conserva el nodo y omite el duplicado.
     */
    private AVLNode insertRec(int key,Node current){
        if(current==null){
            return new AVLNode(key,null,null,0);
        }

        if(key<current.key){
            current.left = insertRec(key,current.left);
        }else if(key>current.key){
            current.right = insertRec(key,current.right);
        }
        return balance((AVLNode)current);
    }

    /**
     * Elimina una clave de la rama y devuelve su nueva raíz equilibrada.
     * Para un nodo con dos hijos usa el menor nodo de la rama derecha como
     * sucesor. Para cero o un hijo enlaza directamente la rama que permanece.
     */
    private AVLNode deleteRec(int key,Node current){
        if(current==null){
            return null;
        }

        if(key<current.key){
            current.left = deleteRec(key,current.left);
        }else if(key>current.key){
            current.right = deleteRec(key,current.right);
        }else{
            if(current.left!=null && current.right!=null){
                AVLNode minRight=findMin((AVLNode)current.right);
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

    /** Encuentra el nodo con menor clave dentro de una rama no vacía. */
    private AVLNode findMin(AVLNode node){
        Node aux=node;
        while(aux.left!=null){
            aux=aux.left;
        }
        return (AVLNode)aux;
    }

    /** Corrige el factor de equilibrio del nodo mediante rotaciones. */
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

    /** Aplica la rotación simple a la derecha para el caso izquierda izquierda. */
    private AVLNode rotateRight(AVLNode k2){
        AVLNode k1=(AVLNode)k2.left;
        k2.left = k1.right;
        k1.right = k2;

        updateHeight(k2);
        updateHeight(k1);
        return k1;
    }

    /** Aplica la rotación simple a la izquierda para el caso derecha derecha. */
    private AVLNode rotateLeft(AVLNode k1){
        AVLNode k2=(AVLNode)k1.right;
        k1.right = k2.left;
        k2.left = k1;

        updateHeight(k1);
        updateHeight(k2);
        return k2;
    }

    /** Aplica una rotación izquierda derecha para corregir el caso mixto. */
    private AVLNode doubleRotateLeftRight(AVLNode k3){
        k3.left = rotateLeft((AVLNode)k3.left);
        return rotateRight(k3);
    }

    /** Aplica una rotación derecha izquierda para corregir el caso mixto. */
    private AVLNode doubleRotateRightLeft(AVLNode k1){
        k1.right = rotateRight((AVLNode)k1.right);
        return rotateLeft(k1);
    }
}
