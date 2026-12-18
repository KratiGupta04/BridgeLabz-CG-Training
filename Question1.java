import java.util.*;
public class question1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int income = sc.nextInt();

        int basetax;

        if (income <= 300000) {
            basetax = 0;
        } else if (income <= 700000) {
            basetax = (income - 300000) * 5 / 100;
        } else if (income <= 1200000) {
            basetax = 20000 + (income - 700000) * 10 / 100;
        } else {
            basetax = 70000 + (income - 1200000) * 15 / 100;
        }

        int cess = basetax * 4 / 100;
        int totaltax = basetax + cess;
        int nettakeHome = income - totaltax;

        System.out.println("Base Tax: " + basetax);
        System.out.println("Cess: " + cess);
        System.out.println("Total Tax: " + totaltax);
        System.out.println("Net Take-Home: " + nettakeHome);
    }
}