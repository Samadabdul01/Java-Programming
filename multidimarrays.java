import java.util.*;

public class multidimarrays {
	public static void main(String[] args) {
		
		int[][]mat=new int[3][3];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the elements of array");
		for(int i = 0;i<mat.length;i++){
			for(int j = 0;j<mat[i].length;j++){
				 mat[i][j]=sc.nextInt();
			}
		}
		System.out.println("Displaying Matrix");
		for(int i = 0;i<mat.length;i++){
			for(int j = 0;j<mat[i].length;j++){
				 System.out.print(mat[i][j]+"\t");
			}
			System.out.println("\n");
		}
	}
	
}
