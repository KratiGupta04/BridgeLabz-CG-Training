import java.util.*;

public class Question2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char zone = sc.next().charAt(0);
        int weight = sc.nextInt();
        String dangerous = sc.next();
        String fastDelivery = sc.next();

        int rate = 0;
        if (zone == 'N') rate = 12;
        if (zone == 'S') rate = 15;
        if (zone == 'E') rate = 18;
        if (zone == 'W') rate = 14;

        int basecharge = weight * rate;

        int heavyfee = 0;
        if (weight > 50) {
            heavyfee = basecharge * 10 / 100;
        }

        int hazardfee = 0;
        if (dangerous.equalsIgnoreCase("Yes")) {
            hazardfee = 500;
        }

        int totalcharge = basecharge + heavyfee + hazardfee;

        if (fastDelivery.equalsIgnoreCase("Yes")) {
            totalcharge = totalcharge* 125 / 100;
        }

        System.out.println("Zone Base Charge: " + basecharge);
        System.out.println("Heavy Fee: " + heavyfee);
        System.out.println("Hazard Escort Fee: " + hazardfee);
        System.out.println("Priority Total: " + totalcharge);
    }
}