import java.util.*;

public class arrays {
	static boolean stringat(String str,char character){
		for(int i = 0; i < str.length(); i++){
			if (str.charAt(i) == character){
				return true;
			}
		}
		return false;
	}
	public static void main(String[] args) {
		System.out.println(stringat("samad", 'z'));
		// Scanner sc = new Scanner(System.in);
		// int []arr = new int[5];

		// for(int i = 0; i < arr.length;i++){
		// arr[i] = sc.nextInt();
		// } System.out.println(Arrays.toString(arr));

	// 	int[] arr = { 11, 76, 9, 22, 29, 73, 54, 52 };
	// 	int target = 229;
	// 	boolean val = false;
	// 	for (int index = 0; index < arr.length; index++) {
	// 		if (arr[index] == target) {
	// 			val = true;
	// 			break;
	// 		}
	// }System.out.println(val);

	// 3D array
	// int[][][] cube = {{{1,2},{3,4}},{{5,6},{7,8}}};
	// System.out.println(Arrays.deepToString(cube));
	
}
}

