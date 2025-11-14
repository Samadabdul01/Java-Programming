class Const{
    int id ;
	String name;
	int rollno;
	Const(int x, String y){
       id= x;
	   name=y;
	   System.out.printf("The name of the student is %s and id no. is %d ",name,id);
	}
	Const(int a, String b, int r){
       id= a;
	   name=b;
	   rollno=r;
	   System.out.printf("The name of the student is %s and id no. is %d and roll no. of the student is %d ",name,id,rollno);
	}

}
public class cons {
	public static void main(String[] args) {
		Const c = new Const(20, "Samad");
		System.out.println("\n");
		Const c1= new Const(5,"om",30);
	}
}
