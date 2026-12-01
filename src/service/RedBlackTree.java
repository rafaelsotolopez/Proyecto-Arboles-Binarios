package service;

import model.Color;
import model.Node;
import model.RBNode;

/** Árbol binario de búsqueda balanceado mediante las reglas Red-Black. */
public class RedBlackTree implements Tree {
    private RBNode root;
    private int size;

    public int getSize() {
        return size;
    }

    @Override
    public void insert(Node item) {
        if (item == null) {
            throw new IllegalArgumentException("El nodo no puede ser null.");
        }

        RBNode parent = null;
        RBNode current = root;

        while (current != null) {
            parent = current;
            if (item.key == current.key) {
                return;
            }

            current = item.key < current.key ? left(current) : right(current);
        }

        RBNode inserted;
        if (item instanceof RBNode rb) {
            inserted = rb;
        } else {
            inserted = new RBNode(item.key, null, null, null, Color.RED);
        }

        inserted.left = null;
        inserted.right = null;
        inserted.father = parent;
        inserted.color = Color.RED;

        if (parent == null) {
            root = inserted;
        } else if (inserted.key < parent.key) {
            parent.left = inserted;
        } else {
            parent.right = inserted;
        }

        size++;
        fixAfterInsert(inserted);
    }

    @Override
    public boolean search(Node item) {
        if (item == null) {
            return false;
        }

        return find(item.key) != null;
    }

    private RBNode find(int key) {
        RBNode current = root;
        while (current != null && current.key != key) {
            current = key < current.key ? left(current) : right(current);
        }

        return current;
    }

    @Override
    public void delete(Node item) {
        if (item == null) {
            return;
        }

        RBNode target = find(item.key);

        if (target == null) {
            return;
        }

        RBNode moved = target;
        Color originalColor = moved.color;
        RBNode replacement;
        RBNode replacementParent;

        if (target.left == null) {
            replacement = right(target);
            replacementParent = target.father;
            transplant(target, replacement);
        } else if (target.right == null) {
            replacement = left(target);
            replacementParent = target.father;
            transplant(target, replacement);
        } else {
            moved = minimum(right(target));
            originalColor = moved.color;
            replacement = right(moved);
            if (moved.father == target) {
                replacementParent = moved;
                if (replacement != null) {
                    replacement.father = moved;
                }
            } else {
                replacementParent = moved.father;
                transplant(moved, replacement);
                moved.right = target.right;
                right(moved).father = moved;
            }
            transplant(target, moved);
            moved.left = target.left;
            left(moved).father = moved;
            moved.color = target.color;
        }
        size--;
        if (originalColor == Color.BLACK) {
            fixAfterDelete(replacement, replacementParent);
        }
    }

    private void fixAfterInsert(RBNode node) {
        while (node != root && colorOf(node.father) == Color.RED) {
            RBNode parent = node.father;
            RBNode grand = parent.father;
            if (parent == left(grand)) {
                RBNode uncle = right(grand);
                if (colorOf(uncle) == Color.RED) {
                    parent.color = Color.BLACK;
                    uncle.color = Color.BLACK;
                    grand.color = Color.RED;
                    node = grand;
                } else {
                    if (node == right(parent)) {
                        node = parent;
                        rotateLeft(node);
                        parent = node.father;
                        grand = parent.father;
                    }

                    parent.color = Color.BLACK;
                    grand.color = Color.RED;
                    rotateRight(grand);
                }
            } else {
                RBNode uncle = left(grand);
                if (colorOf(uncle) == Color.RED) {
                    parent.color = Color.BLACK;
                    uncle.color = Color.BLACK;
                    grand.color = Color.RED;
                    node = grand;
                } else {
                    if (node == left(parent)) {
                        node = parent;
                        rotateRight(node);
                        parent = node.father;
                        grand = parent.father;
                    }

                    parent.color = Color.BLACK;
                    grand.color = Color.RED;
                    rotateLeft(grand);
                }
            }
        }
        root.color = Color.BLACK;
    }

    private void fixAfterDelete(RBNode node, RBNode parent) {
        while (node != root && colorOf(node) == Color.BLACK) {
            if (parent == null) {
                break;
            }

            if (node == left(parent)) {
                RBNode sibling = right(parent);
                if (colorOf(sibling) == Color.RED) {
                    sibling.color = Color.BLACK;
                    parent.color = Color.RED;
                    rotateLeft(parent);
                    sibling = right(parent);
                }
                if (colorOf(left(sibling)) == Color.BLACK && colorOf(right(sibling)) == Color.BLACK) {
                    if (sibling != null) {
                        sibling.color = Color.RED;
                    }

                    node = parent;
                    parent = node.father;
                } else {
                    if (colorOf(right(sibling)) == Color.BLACK) {
                        if (left(sibling) != null) {
                            left(sibling).color = Color.BLACK;
                        }

                        if (sibling != null) {
                            sibling.color = Color.RED;
                            rotateRight(sibling);
                        }

                        sibling = right(parent);
                    }

                    if (sibling != null) {
                        sibling.color = parent.color;
                    }

                    parent.color = Color.BLACK;
                    if (right(sibling) != null) {
                        right(sibling).color = Color.BLACK;
                    }

                    rotateLeft(parent);
                    node = root;
                    parent = null;
                }
            } else {
                RBNode sibling = left(parent);
                if (colorOf(sibling) == Color.RED) {
                    sibling.color = Color.BLACK;
                    parent.color = Color.RED;
                    rotateRight(parent);
                    sibling = left(parent);
                }
                if (colorOf(right(sibling)) == Color.BLACK && colorOf(left(sibling)) == Color.BLACK) {
                    if (sibling != null) {
                        sibling.color = Color.RED;
                    }

                    node = parent;
                    parent = node.father;
                } else {
                    if (colorOf(left(sibling)) == Color.BLACK) {
                        if (right(sibling) != null) {
                            right(sibling).color = Color.BLACK;
                        }

                        if (sibling != null) {
                            sibling.color = Color.RED;
                            rotateLeft(sibling);
                        }

                        sibling = left(parent);
                    }

                    if (sibling != null) {
                        sibling.color = parent.color;
                    }

                    parent.color = Color.BLACK;

                    if (left(sibling) != null) {
                        left(sibling).color = Color.BLACK;
                    }

                    rotateRight(parent);
                    node = root;
                    parent = null;
                }
            }
        }
        if (node != null) {
            node.color = Color.BLACK;
        }
    }

    private void transplant(RBNode oldNode, RBNode newNode) {
        if (oldNode.father == null) {
            root = newNode;
        } else if (oldNode == left(oldNode.father)) {
            oldNode.father.left = newNode;
        } else {
            oldNode.father.right = newNode;
        }

        if (newNode != null) {
            newNode.father = oldNode.father;
        }
    }

    private RBNode minimum(RBNode node) {
        while (left(node) != null) {
            node = left(node);
        }

        return node;
    }

    private void rotateLeft(RBNode pivot) {
        RBNode child = right(pivot);
        pivot.right = child.left;

        if (child.left != null) {
            ((RBNode) child.left).father = pivot;
        }

        child.father = pivot.father;

        if (pivot.father == null) {
            root = child;
        } else if (pivot == left(pivot.father)) {
            pivot.father.left = child;
        } else {
            pivot.father.right = child;
        }

        child.left = pivot;
        pivot.father = child;
    }

    private void rotateRight(RBNode pivot) {
        RBNode child = left(pivot);
        pivot.left = child.right;

        if (child.right != null) {
            ((RBNode) child.right).father = pivot;
        }

        child.father = pivot.father;

        if (pivot.father == null) {
            root = child;
        } else if (pivot == left(pivot.father)) {
            pivot.father.left = child;
        } else {
            pivot.father.right = child;
        }

        child.right = pivot;
        pivot.father = child;
    }

    private RBNode left(RBNode node) {
        return node == null ? null : (RBNode) node.left;
    }

    private RBNode right(RBNode node) {
        return node == null ? null : (RBNode) node.right;
    }

    private Color colorOf(RBNode node) {
        return node == null ? Color.BLACK : node.color;
    }

    @Override
    public void showTree() {
        System.out.print("\n");
        if (root == null) {
            System.out.print("(árbol vacío)\n");
            return;
        }

        show(root, "", true);
    }

    private void show(RBNode node, String prefix, boolean last) {
        if (node == null) {
            return;
        }

        System.out.print(prefix + (last ? "└── " : "├── ") + node.key + " (" + node.color + ")\n");
        String childPrefix = prefix + (last ? "    " : "│   ");
        if (node.left != null || node.right != null) {
            show(left(node), childPrefix, false);
            show(right(node), childPrefix, true);
        }
    }
}
