class consover{
	String name;
	int salary;
	consover(int s,String n){
		salary = s;
		name = n;
	}
	void display(){
		System.out.printf("The name of the employee is %s and salary is %d",name,salary);
	}
}
public class consoverload{
	public static void main(String[] args) {
		consover c = new consover(40000,"samad");
		c.display();
		
		

	}
}