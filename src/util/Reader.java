package util;

import java.util.Scanner;

public class Reader {
    public static final Scanner scan = new Scanner(System.in);

    public int readInt() {
        String value ;
        boolean notApproved = false;
        int num = 0;
        do {
            try {
                notApproved = false;
                value = scan.nextLine();
                num = Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                notApproved = true;
                System.out.print("\tPlease, enter a integer number: ");
            }
        } while (notApproved);

        return num;
    }

    public String readString() {
        String value = scan.nextLine();

        while (value.trim().isEmpty()) {
            System.out.print("\tPlease, enter a not empty string: ");
            value = scan.nextLine();
        }

        return value.trim();
    }
}
