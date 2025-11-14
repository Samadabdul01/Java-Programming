// class employee{
// 	int id;
// 	String name;
// 	void setname(String s){
//         name = s;
// 	}
// 	void getname( ){
//         System.out.println("The name of employee is "+name);
// 	}
// 	void setid(int n){
//        id = n ;
// 	}
// 	void getid(){
//        System.out.println("The id of employee is "+id);
// 	}
// }
// public class getset {
// 	public static void main(String[] args) {
// 		employee e = new employee();
// 		e.setname("Samad");
// 		e.setid(41);
// 		e.getname();
// 		e.getid();
// 	}
// }

class circle{
int radii;
	void setradii(int r){
         radii = r;
	}
	void getarea(){
         double area = (3.14*radii*radii);
		 System.out.println("Area of circle is "+area);
	}
}
public class getset{
	public static void main(String[] args) {
		
		circle c = new circle();
		c.setradii(5);
		c.getarea();
	}

}