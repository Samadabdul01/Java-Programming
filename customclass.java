// import java.util.*;

// class employee {
// 	String name;
// 	int salary;

// 	int getsalary() {
// 		System.out.println("The salary ammount is " + salary);
// 		return salary;
// 	}

// 	void setname(String n) {
// 		name = n;
// 	}

// 	void getname() {
// 		System.out.println("Employer name is " + name);
// 	}
// }

// public class customclass {
// 	public static void main(String[] args) {
// 		employee e = new employee();
// 		e.setname("Samad");
// 		e.salary = 60000;
// 		e.getname();
// 		e.getsalary();
// 	}

// }
// class cellphone{
// 	void Ringing(){
// 		System.out.println("Ringing...");
// 	}
// 	void Vibrating(){
// 		System.out.println("Vibrating...");
// 	}
// 	void Calling(){
// 		System.out.println("Calling...");
// 	}
// }
// public class customclass{
//    public static void main(String[] args) {
// 	cellphone c = new cellphone();
// 	c.Ringing();
// 	c.Vibrating();
// 	c.Calling();
//    }
// }
import java.util.*;
class square{

	
	// public void setarea(double a){
	// 	a=s;
	// }
	public void area(double s){
		
        
		System.out.println("Area of square is "+s*s);
	}
	public void perimeter(double s){
		
		System.out.println("perimeter of the square is "+ 4*s);
	}
}
public class customclass{
   public static void main(String[] args) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Enter the side of square");
	double x = sc.nextDouble();
	  square s = new square();
	 // s.setarea(5.5);
	  s.area(x);
	  s.perimeter(x);
          
   }
}

