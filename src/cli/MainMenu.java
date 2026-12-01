package cli;

import util.*;

public class MainMenu {
    public static Reader scan = new Reader();

    public static void run() {
        Print.welcome();
        int option;

        while (true) {
            Print.mainMenu();
            option = scan.readInt();

            while (option < 1 || 4 < option) {
                System.out.print("\tPlease, select a valid option: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> { AVLTreeMenu.run(); }
                case 2 -> { RedBlackTreeMenu.run(); }
                case 3 -> { ArithmeticTreeMenu.run(); }
                case 4 -> { Print.exit(); return; }
            }
        }
    }
}
