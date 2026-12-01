package service;

import model.Node;

/** Operaciones comunes de los árboles binarios de búsqueda del proyecto. */
public interface Tree {

    /**
     * Agrega un nodo al árbol.
     *
     * @param node nodo que se desea agregar
     */
    void insert(Node node);

    /**
     * Comprueba si el árbol contiene la clave del nodo indicado.
     *
     * @param node nodo que aporta la clave de búsqueda
     * @return {@code true} cuando encuentra la clave
     */
    boolean search(Node node);

    /**
     * Elimina del árbol la clave del nodo indicado, si está presente.
     *
     * @param node nodo que aporta la clave que se desea eliminar
     */
    void delete(Node node);

    /** Imprime una representación jerárquica del árbol. */
    void showTree();
}
