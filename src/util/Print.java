package util;

public class Print {
    public static void welcome() {
        System.out.print("\n");
        System.out.print("============================================================\n");
        System.out.print("\tWELCOME TO THE TREE MANAGEMENT SYSTEM\n");
        System.out.print("============================================================\n");
    }

    private static void header(String title) {
        System.out.print("\n\t" + title + "\n");
        System.out.print("------------------------------------------\n");
    }

    public static void mainMenu() {
        header("MAIN MENU");
        System.out.print("\t1. AVL Tree\n");
        System.out.print("\t2. Red-Black Tree\n");
        System.out.print("\t3. Arithmetic Expression Tree\n");
        System.out.print("\t4. Exit\n\n");

        System.out.print("\tPlease, select an option: ");
    }

    public static void AVLTreeMenu() {
        header("AVL MENU:");
        System.out.print("\t1. Insert a key\n");
        System.out.print("\t2. Search a key\n");
        System.out.print("\t3. Delete a key\n");
        System.out.print("\t4. Show tree\n");
        System.out.print("\t5. Back to main menu\n\n");

        System.out.print("\tPlease, select an option: ");
    }

    public static void RedBlackTreeMenu() {
        header("RED-BLACK TREE MENU:");
        System.out.print("\t1. Insert a key\n");
        System.out.print("\t2. Search a key\n");
        System.out.print("\t3. Delete a key\n");
        System.out.print("\t4. Show tree\n");
        System.out.print("\t5. Back to main menu\n\n");

        System.out.print("\tPlease, select an option: ");
    }

    public static void arithmeticExpressionTreeMenu() {
        header("ARITHMETIC EXPRESSION TREE:");
        System.out.print("\t1. Enter an expression\n");
        System.out.print("\t2. Show expression tree\n");
        System.out.print("\t3. Resolve expression\n");
        System.out.print("\t4. Back to main menu\n\n");

        System.out.print("\tPlease, select an option: ");
    }

    public static void exit() {
        System.out.print("\n");
        System.out.print("============================================================\n");
        System.out.print("\tPROGRAM EXIT...\n");
        System.out.print("============================================================\n\n");
    }
}
