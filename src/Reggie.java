import java.util.Scanner;
public class Reggie {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String SSN = "";
        SSN = SafeInput.getRegExString(in, "Enter your SSN", "\\d{3}-\\d{2}-\\d{4}");
        System.out.println("The user entered: " + SSN);
        String mNumber = "";
        mNumber = SafeInput.getRegExString(in, "UC Student M number", "(M|m)\\d{5}");
        System.out.println("The user entered: " + mNumber);
        String zipCode = "";
        zipCode = SafeInput.getRegExString(in, "Enter your ZipCode", "\\d{5}-\\d{4}");
        System.out.println("The user entered: " + zipCode);
    }
}
