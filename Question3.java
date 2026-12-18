import java.util.Scanner;

public class Question3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String date = sc.nextLine().trim();
        String[] arr = date.split("-");
        int day = Integer.parseInt(arr[0]);
        int month = Integer.parseInt(arr[1]);
        int year = Integer.parseInt(arr[2]);
        boolean leap = (year % 400 == 0) ||(year % 4 == 0 && year % 100 != 0);
        int days;
        switch (month) {
            case 2:
                days = leap ? 29 : 28;
                break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30;
                break;
            default:
                days = 31;
        }
        if (day < days) {
            day++;
        } else {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }
        System.out.printf("%02d-%02d-%04d%n",day, month, year);
    }
}
