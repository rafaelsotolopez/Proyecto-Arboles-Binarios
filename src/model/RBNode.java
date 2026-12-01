package model;

/** Nodo de un árbol Red-Black con referencias de parentesco y color. */
public class RBNode extends Node{
    /** Nodo padre, o {@code null} cuando este nodo es la raíz. */
    public RBNode father;
    /** Color que participa en las reglas de balance del árbol. */
    public Color color;

    /**
     * Crea un nodo Red-Black con sus enlaces, padre y color iniciales.
     *
     * @param key clave entera del nodo
     * @param left rama izquierda
     * @param right rama derecha
     * @param father nodo padre
     * @param color color inicial
     */
    public RBNode(int key, Node left, Node right, RBNode father, Color color) {
        super(key, left, right);
        this.father = father;
        this.color = color;
    }

}
