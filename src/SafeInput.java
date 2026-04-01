import java.util.Scanner;
public class SafeInput {

    public static String getNonZeroLenString(Scanner pipe, String prompt) {
        String retString = "";  // Set this to zero length. Loop runs until it isn’t
        do {
            System.out.print("\n" + prompt + ": "); // show prompt add space
            retString = pipe.nextLine();
        } while (retString.length() == 0);
        return retString;
    }

    public static int getInt(Scanner pipe, String prompt) {
        int retInt;
        System.out.print("\n" + prompt + ": ");
        while (!pipe.hasNextInt()) {
            System.out.print("\n" + prompt + ": ");
            pipe.nextLine();
        }
        retInt = pipe.nextInt();
        pipe.nextLine();
        return retInt;
    }

    public static double getDouble(Scanner pipe, String prompt) {
        double retDouble;
        System.out.print("\n" + prompt + ": ");
        while (!pipe.hasNextDouble()) {
            System.out.print("\n" + prompt + ": ");
            pipe.nextLine();
        }
        retDouble = pipe.nextDouble();
        pipe.nextLine();
        return retDouble;
    }
    public static int getRangedInt(Scanner pipe, String prompt, int low, int high) {
        int retInt;
        do {
            System.out.print("\n" + prompt + ": ");
            while (!pipe.hasNextDouble()) {
                System.out.print("\n" + prompt + ": ");
                pipe.nextLine();
            }
            retInt = pipe.nextInt();
        } while (retInt < low || retInt > high);
        pipe.nextLine();
        return retInt;
    }

    public static double getRangedDouble(Scanner pipe, String prompt, double low, double high) {
        double retDouble;
        do {
            System.out.print("\n" + prompt + ": ");
            while (!pipe.hasNextDouble()) {
                System.out.print("\n" + prompt + ": ");
                pipe.nextLine();
            }
            retDouble = pipe.nextDouble();
        } while (retDouble < low || retDouble > high);
        pipe.nextLine();
        return retDouble;
    }

    public static boolean getYNConfirm(Scanner pipe, String prompt){
        String yn;
        boolean exit = false;
        boolean retBoolean;
        do {
            System.out.print("\n" + prompt + ": ");
            yn = pipe.nextLine();
            if (!yn.equalsIgnoreCase("y") && !yn.equals("YES") && !yn.equals("Yes") && !yn.equals("yes") && !yn.equalsIgnoreCase("n") && !yn.equals("NO") && !yn.equals("No") && !yn.equals("no")) {
                exit = false;
            }
            else {
                exit = true;
            }
        } while (exit == false);
        if (yn.equalsIgnoreCase("y") || yn.equals("YES") || yn.equals("Yes") || yn.equals("yes")) {
            retBoolean = true;
        }
        else {
            retBoolean = false;
        }
        return retBoolean;
    }

    public static String getRegExString(Scanner pipe, String prompt, String regExPattern) {
        String value = "";
        boolean gotAValue = false;
        do {
// show the prompt
            System.out.print(prompt + ": ");
// input the data
            value = pipe.nextLine();
// test to see if it is correct
            if (value.matches(regExPattern)) {
// We have a match this String passes!
                gotAValue = true;
            } else {
                System.out.println("\nInvalid input: " + value);
            }
        } while (!gotAValue);
        return value;
    }
}