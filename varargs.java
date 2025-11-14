public class varargs {
	static void vargs(int ... arr){
		int sum=0;
          for(int a: arr){
			 sum += a;
		  }
		  System.out.println(sum);
	}
	public static void main(String[] args) {
		System.out.println("The sum  of 5 and 6 is");
	  vargs(5,6);
	  System.out.println("The sum of 1,2,3,4 and 5 is");
	  vargs(1,2,3,4,5);
	}
}
