package model;

/** Nodo de un árbol AVL con la altura de su subárbol. */
public class AVLNode extends Node{
    /** Altura del subárbol con este nodo como raíz. Una hoja tiene altura cero. */
    private int level;

    /**
     * Crea un nodo AVL con sus ramas y altura inicial.
     *
     * @param key clave entera del nodo
     * @param left rama izquierda
     * @param right rama derecha
     * @param level altura inicial del subárbol
     */
    public AVLNode(int key, Node left, Node right, int level) {
        super(key, left, right);
        this.level = level;
    }

    /** @return altura actual del subárbol, guardada en el campo {@code level} */
    public int getLevel() {return level;}

    /** @param level nueva altura del subárbol */
    public void setLevel(int level) {this.level = level;}
}
