package skill3;
import java.util.Scanner;
public class P5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);
	        System.out.print("Enter rows and cols: ");
	        int r = sc.nextInt(), c = sc.nextInt();
	        int[][] a = new int[r][c], b = new int[r][c], sum = new int[r][c];
	        System.out.println("Enter matrix A:");
	        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) a[i][j] = sc.nextInt();
	        System.out.println("Enter matrix B:");
	        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) b[i][j] = sc.nextInt();
	        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) sum[i][j] = a[i][j] + b[i][j];
	        System.out.println("Sum matrix:");
	        for (int i = 0; i < r; i++) {
	            for (int j = 0; j < c; j++) System.out.print(sum[i][j] + " ");
	            System.out.println();
	        }
	}

}
