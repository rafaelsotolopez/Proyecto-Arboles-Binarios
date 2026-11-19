package util;

import java.util.Scanner;

public class Reader {
    public static final Scanner scan = new Scanner(System.in);

    public int readInt(){
        String aux ;
        boolean notApproved=false;
        int num=0;
        do {
            try {
                notApproved=false;
                aux = scan.nextLine();
                num = Integer.parseInt(aux);
            } catch (NumberFormatException e) {
                notApproved=true;
                System.out.print("\tPlease, introduce solo números y sin decimales: ");
            }
        } while (notApproved);

        return num;
    }

    public float readFloat(){
        String aux ;
        boolean notApproved=false;
        float num=0;
        do {
            try {
                notApproved=false;
                aux = scan.nextLine();
                num = Float.parseFloat(aux);
            } catch (NumberFormatException e) {
                notApproved=true;
                System.out.print("\tPor favor, introduce solo números: ");
            }
        } while (notApproved);

        return num;
    }

    public String readString() {
        return scan.nextLine();
    }
}