import java.util.Scanner;
public class BirthDateTime {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int birthYear;
        int birthMonth;
        int birthDay;
        int birthHour;
        int birthMinute;
        int days = 0;
        birthYear = SafeInput.getRangedInt(in, "Enter your birth year", 1921, 2020);
        birthMonth = SafeInput.getRangedInt(in, "Enter your birth month", 1, 12);
        switch (birthMonth) {
            case 1:
            case 3:
            case 5:
            case 7:
            case 8:
            case 10:
            case 12:
                days = 31;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;
            case 2: // February
                days = 29;
                break;
        }
        birthDay = SafeInput.getRangedInt(in, "Enter your birth day",1, days);
        birthHour = SafeInput.getRangedInt(in, "Enter your birth hour", 1, 24);
        birthMinute = SafeInput.getRangedInt(in, "Enter your birth minute", 1, 59);
    }
}
