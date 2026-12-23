import java.util.*;
public class Clockwise_grid_rotation {
	public static void main(String[] agrs) {
		Scanner sc=new Scanner(System.in);
		int n[][]=new int[3][3];
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++)
				n[i][j]=sc.nextInt();
		int ans[][]=new int[3][3];
		for(int i=0;i<3;i++)
			for(int j=2,k=0;j>=0;j--,k++)
				ans[i][k]=n[j][i];
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++)
				System.out.print(ans[i][j]+" ");
			System.out.print("\n");
		}
	}
}