import java.util.*;
class employee{
	int id;
	String name;
	employee(int i){
		id = i;
	}
	employee(String n){
		name = n;
	}
	
	void displayId(){
		System.out.println("Id is "+id);
	}
	
	void displayName(){
		System.out.println("name is "+name);
	}
	

}
public class constructor {
	public static void main(String[] args) {
		
		employee e1 = new employee("samad");
		employee e = new employee(10);
		e.displayName();
		e.displayId();
	}

	
}