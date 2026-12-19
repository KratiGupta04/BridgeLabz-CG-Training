import java.util.*;

public class Question4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] parts = sc.next().split(":");
        int hour = Integer.parseInt(parts[0]);
        int minute = Integer.parseInt(parts[1]);

        double hourangle = (hour % 12) * 30 + minute * 0.5;
        double minuteangle = minute * 6;

        double angle = Math.abs(hourangle - minuteangle);

        if (angle > 180) {
            angle = 360 - angle;
        }

        System.out.println("Smaller Angle: " + angle);
    }
}