// class student {
// 	int rollno;
// 	String name;
// 	float fee;

// 	student(int rollno,String name, float fee){
// 		this.rollno=rollno;
// 		this.name = name;
// 		this.fee = fee;
// 	}
// 	void display(){
// 		System.out.printf("roll no. - %d, name - %s, fee - %.2f ",rollno,name,fee);
// 	}
// }

// public class thisop {
//     public static void main(String[] args) {
// 		student s1=new student(12,"samad" , 40000);
// 		student s2=new student(15,"sam" , 40000);
// 		s1.display();
// 		System.out.println("\n");
// 		s2.display();

// 	}
// }
class A{
	A(){
		this(5);
		System.out.println("hello a");

	}
	A(int x){
		System.out.println(x);

	}
}
public class thisop{
	public static void main(String[] args) {
		A a = new A(3);
	}
}
