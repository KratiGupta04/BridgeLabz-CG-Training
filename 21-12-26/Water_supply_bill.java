import java.util.Scanner;

public class Water_supply_bill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter water usage in kL: ");
        int usage = sc.nextInt();
        double charge = 0;
        double levy = 0;
        double rebate = 0;
        double total;
        if (usage <= 20) {
            charge = usage * 15;
        }
        else if (usage <= 50) {
            charge = (20 * 15) + (usage - 20) * 28;
        }
        else {
            charge = (20 * 15) + (30 * 28) + (usage - 50) * 42;
        }
        if (usage < 15) {
            rebate = 100;
        }
        if (usage > 60) {
            levy = charge * 0.12;
        }
        total = charge + levy - rebate;
        System.out.println("Usage Charge:" + charge);
        System.out.println("Levy (12%%):"+levy);
        System.out.println("Rebate: Rs"+rebate);
        System.out.println("Total: Rs "+total);
    }
}
