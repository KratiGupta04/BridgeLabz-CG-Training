import java.util.*;

public class Terrain_map_spotter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n[][] = new int[3][3];
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                n[i][j] = sc.nextInt();
        boolean f = false;
        for (int i = 0; i < 3; i++) {
            int min = n[i][0];
            int k = 0;
            for (int j = 1; j < 3; j++) {
                if (min > n[i][j]) {
                    min = n[i][j];
                    k = j;
                }
            }
            int max = n[i][k];
            int r = i;
            for (int j = 0; j < 3; j++) {
                if (max < n[j][k]) {
                    max = n[j][k];
                    r = j;
                }
            }
            if (r == i) {
                f = true;
                System.out.printf("Saddle Point: %d at (Row %d, Col %d)", min, i + 1, k + 1);
                break;
            }
        }
        if (!f)
            System.out.print("No Saddle point found");
    }
}