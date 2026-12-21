
import java.util.*;

public class Hotel_room_tariff {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter room type (S/D/U): ");
        char room = sc.next().charAt(0);
        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();
        System.out.print("Peak Season? (true/false): ");
        boolean peak = sc.nextBoolean();
        System.out.print("Weekend? (true/false): ");
        boolean weekend = sc.nextBoolean();
        System.out.print("Breakfast? (true/false): ");
        boolean breakfast = sc.nextBoolean();
        double rate = 0;
        if (room == 'S') {
            rate = 2500;
        }
        else if (room == 'D') {
            rate = 4000;
        }
        else if (room == 'U') {
            rate = 7000;
        }
        else {
            System.out.println("Invalid room type");
            sc.close();
            return;
        }
        if (peak) {
            rate = rate + (rate * 0.25);
        }
        if (weekend) {
            rate = rate + 500;
        }
        if (breakfast) {
            rate = rate + 350;
        }
        double total = rate * nights;
        System.out.println("Nightly Rate : Rs " + rate);
        System.out.println("Night Total: Rs " + total);
    }
}
