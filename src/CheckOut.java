import java.util.Scanner;
public class CheckOut {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double price;
        double totalCost = 0;
        boolean more = true;
        do {
            price = SafeInput.getRangedDouble(in, "Enter the price of the item", 0.50, 99.99);
            more = SafeInput.getYNConfirm(in, "Is there more?");
            totalCost += price;
        } while (more == true);
        System.out.printf("\n" + "The total cost is: $%.2f%n", totalCost);
    }
}
