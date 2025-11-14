import java.util.Scanner;

public class methods {
	static void add(int x, int y) {
		System.out.printf("The sum of %d and %d is %d", x, y, x + y);
	}
      //overloading method
	 void add(int x, int y, int z) {
		System.out.printf("The sum of %d, %d and %d is %d", x, y, z, x + y + z);
	}
	static int multiply(int x , int y){
		
		System.out.printf("The multiplication of %d and %d is ",x,y);
		 return x*y;
	}
	double divide(double x,double y){
		System.out.printf("The division of %d and %d is ",x,y);
		 return x/y;
	}

	public static void main(String[] args) {
		//add(5, 60);
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the first value");
		int a = sc.nextInt();
		System.out.println("Enter the second value");
		int b = sc.nextInt();
		System.out.println("Enter the third value");
		int c = sc.nextInt();
		add(a, b);
		System.out.println("\n");
		methods obj = new methods();
		obj.add(a, b, c);
		System.out.println("\n");
		System.out.println(multiply(b, c));
		methods obj1 = new methods();
		System.out.println(obj1.divide(a,b));

		// methods obj1;
		// obj1 = new methods();
		//obj1.add(a,b, c);
		
		//add(5, 60,70);
	}
}
