package cli;

import util.*;
import service.ArithmeticExpressionTree;
import java.util.List;

public class ArithmeticTreeMenu {
    public static Reader scan = new Reader();
    public static ArithmeticExpressionTree tree = new ArithmeticExpressionTree();

    public static void run() {
        int option;

        while (true) {
            Print.arithmeticExpressionTreeMenu();
            option = scan.readInt();

            while (option < 1 || 4 < option) {
                System.out.print("\tPlease, select a valid option: ");
                option = scan.readInt();
            }

            switch (option) {
                case 1 -> { enterExpression(); }
                case 2 -> tree.showTree();
                case 3 -> resolve();
                case 4 -> { return; }
            }
        }
    }

    private static void enterExpression() {
        System.out.print("\n\tEnter an infix arithmetic expression: ");
        String expression = scan.readString();

        try {
            tree.buildFromInfix(expression);
            System.out.print("\tExpression loaded successfully.\n");
        } catch (IllegalArgumentException | ArithmeticException e) {
            System.out.print("\tInvalid expression: " + e.getMessage() + "\n");
        }
    }

    private static void resolve() {
        if (tree.isEmpty()) {
            System.out.print("\tEnter an expression first.\n");
            return;
        }

        try {
            List<String> rpn = tree.toPostorderRPN();
            double result = tree.evaluateRPN(rpn);
            System.out.print("\tRPN: " + String.join(" ", rpn) + "\n");
            System.out.print("\tResult: " + result + "\n");
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.print("\tCould not resolve expression: " + e.getMessage() + "\n");
        }
    }
}
