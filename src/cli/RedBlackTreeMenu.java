package cli;

import util.*;
import model.RBNode;
import service.RedBlackTree;

public class RedBlackTreeMenu {
    public static Reader scan = new Reader();

    public static void run() {
        int option;
        RedBlackTree tree = new RedBlackTree();

        while (true) {
            Print.RedBlackTreeMenu();
            option = scan.readInt();

            while (option < 1 || 5 < option) {
                System.out.print("\tPlease, select a valid option: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> {
                    System.out.print("\tKey to insert: ");
                    int key = scan.readInt();
                    boolean existed = tree.search(new RBNode(key, null, null, null, null));
                    tree.insert(new RBNode(key, null, null, null, null));
                    System.out.println(existed ? "\tDuplicate key ignored." : "\tKey inserted.");
                }
                case 2 -> {
                    System.out.print("\tKey to search: ");
                    int key = scan.readInt();
                    System.out.println(tree.search(new RBNode(key, null, null, null, null))
                            ? "\tKey found." : "\tKey not found.");
                }
                case 3 -> {
                    System.out.print("\tKey to delete: ");
                    int key = scan.readInt();
                    boolean existed = tree.search(new RBNode(key, null, null, null, null));
                    tree.delete(new RBNode(key, null, null, null, null));
                    System.out.println(existed ? "\tKey deleted." : "\tKey not found.");
                }
                case 4 -> tree.showTree();
                case 5 -> {return;}
            }
        }
    }
}
