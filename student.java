import java.util.*;
class std{
	int id;
String name;
	 void student2(){
       Scanner sc = new Scanner(System.in);
	   System.out.println("Enter your name");
	   String name=sc.next();
	   System.out.println("Enter your id");
	   int id = sc.nextInt();
	   System.out.printf("The name of student is %s and id no. is %d",name,id);
	  
           
	}
}
public class student {
	public static void main(String[] args) {
		std s=new std();
		s.student2();
		// s.id=5;
		// s.name="Samad";
		// System.out.printf("The name of student is %s and id no. is %d",s.name,s.id);
	} 
}
