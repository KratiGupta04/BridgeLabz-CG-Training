import java.util.Scanner;
public class Extract_change_coin {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Paid: ");
        int paid=sc.nextInt();
        System.out.print("Ticket Fare: ");
        int fare=sc.nextInt();
        int change=paid-fare;
        int remaining=change;
        System.out.print("Change Owed: Rs " + change + " ");
        int[] notes={500, 200, 100, 50, 20, 10, 5, 2, 1};
        boolean first=true;
        for (int note:notes) {
            int count=remaining/note;
            if (count>0) {
                if (!first) {
                    System.out.print(" | ");
                }
                System.out.print(note+"x"+count);
                remaining = remaining % note;
                first = false;
            }
        }

    }
}