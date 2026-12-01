package model;

/**
 * Nodo base para árboles binarios de búsqueda. Guarda una clave entera y
 * referencias a las ramas izquierda y derecha.
 */
public abstract class Node {
    /** Clave usada para ordenar los nodos dentro del árbol. */
    public int key;
    /** Hijo con claves menores, cuando existe. */
    public Node left;
    /** Hijo con claves mayores, cuando existe. */
    public Node right;

    /**
     * Crea un nodo con la clave y las ramas indicadas.
     *
     * @param key clave entera del nodo
     * @param left rama izquierda inicial
     * @param right rama derecha inicial
     */
    public Node(int key, Node left, Node right) {
        this.key = key;
        this.left = left;
        this.right = right;
    }
}
