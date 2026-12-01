package cli;

import util.*;
import model.RBNode;
import service.RedBlackTree;

public class RedBlackTreeMenu {
    public static Reader scan = new Reader();
    public static RedBlackTree tree = new RedBlackTree();

    public static void run() {
        int option;

        while (true) {
            Print.RedBlackTreeMenu();
            option = scan.readInt();

            while (option < 1 || 5 < option) {
                System.out.print("\tPlease, select a valid option: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> { insert(); }
                case 2 -> { search(); }
                case 3 -> { delete(); }
                case 4 -> tree.showTree();
                case 5 -> { return; }
            }
        }
    }

    private static void insert() {
        System.out.print("\n\tKey to insert: ");
        int key = scan.readInt();

        boolean existed = tree.search(new RBNode(key, null, null, null, null));

        if (existed) {
            System.out.print("\tDuplicate key ignored.\n");
        } else {
            tree.insert(new RBNode(key, null, null, null, null));
            System.out.print("\tKey inserted successfully.\n");
        }
    }

    private static void search() {
        System.out.print("\n\tKey to search: ");
        int key = scan.readInt();

        boolean existed = tree.search(new RBNode(key, null, null, null, null));

        if (existed) {
            System.out.print("\tKey found.\n");
        } else {
            System.out.print("\tKey not found.\n");
        }
    }

    private static void delete() {
        System.out.print("\n\tKey to delete: ");
        int key = scan.readInt();

        boolean existed = tree.search(new RBNode(key, null, null, null, null));

        if (existed) {
            tree.delete(new RBNode(key, null, null, null, null));
            System.out.print("\tKey deleted.\n");
        } else {
            System.out.print("\tKey not found.\n");
        }
    }
}
