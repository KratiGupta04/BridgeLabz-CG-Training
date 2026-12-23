import java.util.*;
public class Row_colm_zero {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int og[][]=new int[3][3];
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++) {
				og[i][j]=sc.nextInt();
			}
		
		for(int i=0;i<3;i++)
			for(int j=0;j<3;j++)
				if(og[i][j]==0) {
					for(int r=0;r<3;r++)
						if(og[i][r]==1) og[i][r]=-1;
					for(int c=0;c<3;c++)
						if(og[c][j]==1) og[c][j]=-1;
				}
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				if(og[i][j]==1)
					System.out.print("1 ");
				else
					System.out.print("0 ");
			}
			System.out.println();
		}
	}
}