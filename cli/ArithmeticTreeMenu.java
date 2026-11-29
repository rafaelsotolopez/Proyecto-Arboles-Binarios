package cli;

import util.*;

public class ArithmeticTreeMenu {
    public static Reader scan = new Reader();

    public static void run() {
        int option;

        while (true) {
            Print.arithmeticExpressionTreeMenu();
            option = scan.readInt();

            while (option < 1 || 5 < option) {
                System.out.print("\tPlease, select a valid option: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> {}
                case 2 -> {}
                case 3 -> {}
                case 4 -> {}
                case 5 -> {return;}
            }
        }
    }
}
