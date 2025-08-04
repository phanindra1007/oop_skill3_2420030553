package skill3;
import java.util.Scanner;
public class P7 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter rows and cols: ");
        int r = sc.nextInt(), c = sc.nextInt();
        int[][] matrix = new int[r][c], trans = new int[c][r];
        System.out.println("Enter matrix:");
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) matrix[i][j] = sc.nextInt();
        for (int i = 0; i < r; i++) for (int j = 0; j < c; j++) trans[j][i] = matrix[i][j];
        System.out.println("Transpose matrix:");
        for (int i = 0; i < c; i++) {
            for (int j = 0; j < r; j++) System.out.print(trans[i][j] + " ");
            System.out.println();
        }
	}

}
