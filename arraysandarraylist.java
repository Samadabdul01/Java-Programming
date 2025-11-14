import java.util.*;

public class arraysandarraylist {
    // Function to swap poisition of 2 elements
    // static void swap(int [] arr, int indexOf1, int indexOf2){
    //     int temp = arr[indexOf1];
    //     arr[indexOf1] = arr[indexOf2];
    //     arr[indexOf2] = temp;
    // }
    // static void reverse(int []arr){
    //     int start = 0;
    //     int end = arr.length - 1;
    //     while (end>start) {
    //         swap(arr, start, end);
    //         start++;
    //         end--;
    //     }
    // }

    // Function to print max element of  an array
    static int max_num(int [] arr){
        int max = arr[0];
        for(int i = 0; i < arr.length;i++){
            if (arr[i]>max){
                max = arr[i];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        // int[][] arr = new int[3][3];
        Scanner sc = new Scanner(System.in);
        // for (int i = 0; i < arr.length; i++) {
        //     for (int j = 0; j < arr[i].length; j++) {

        //         arr[i][j] = sc.nextInt();
        //     }
        //     System.out.println();
        // }
        // for(int nums: arr){
        // System.out.print(nums + " ");
        // for ( int[] a : arr) {
        //     System.out.println(Arrays.toString(a));
            
        // 

        // ArrayList<Integer> list = new ArrayList<>();
        // for(int i = 0; i <= 10; i++){
        //     list.add(sc.nextInt());
        // }
        // list.add(2,60);
        // System.out.println(list);
        // list.remove(4);
        // System.out.println(list);
        // System.out.println(list.get(6));

        // Programme to swap elements in an  array

        int [] arr = {21,92,43,42,56,45,343,22,545,22};
        // System.out.println(Arrays.toString(arr));
        // swap(arr, 0, 4);
        // System.out.println(Arrays.toString(arr));
        // reverse(arr);
        System.out.println("Max element in the array is: " + max_num(arr));
        // System.out.println(Arrays.toString(arr));
    }
}
