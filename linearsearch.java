public class linearsearch {

    //  Function to find minimum element in an array
    // static int searchmin(int[] arr, int start, int end){
    //     if (arr.length == 0){
    //         return -1;
    //     }
    //     int min = arr[0];
    //     for (int i = start; i <= end; i++){
    //         if(arr[i] < min){
    //             min = arr[i];
    //         }
    //     }
    //     return min;
    // }

    // Function to find max value in 2d array
    static int searchmin(int [][] arr){
        if (arr.length == 0){
            return -1;
        }
        int min = arr[0][0];
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length;j++){
                if (arr[i][j] < min){
                    min = arr[i][j];
                }
            }
        }
        return min;
    }
    public static void main(String[] args) {
        // int [] arr = {3,5,1,8,6,3,12,35,11,3,5,9,6,33,76,223,13,12,23,34,45,56,66};
        // System.out.println(searchmin(arr, 0, 9));

        int [][] arr = {{3,5,1,8,6,3},
                      {12,35,11,3,5,9},
                      {6,33,76,223,13,12},
                      {23,34,45,56,66,76}};
        System.out.println(searchmin(arr));


    }
    
}
