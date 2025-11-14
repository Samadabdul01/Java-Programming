// class base{
// 	int a;
// 	base(int a){
// 		this.a=a;
// 	}
// 	void geta(){
// 		System.out.println(a);
// 	}
// }
// class derived extends base{
// 	derived(int b){
// 		super(b);
// 		System.out.println("derived class constructor called");

// 	}
// }
// public class thissuper {
// 	public static void main(String[] args) {

// 		base b = new base(4);
// 		b.geta();
// 		derived d = new derived(9);
// 	}
// }
class comp {
	int real;
	int imag;

	comp(int real, int imag) {
		this.real = real;
		this.imag = imag;
	}
	int display(){
        System.err.println("");
	}

}

class comp2 extends comp {
	comp2(int a, int b) {
		super(a, b);
	}

	void display(){
		System.out.println("Complex number = "+ real + " + " + imag +"i");
	}
}

public class thissuper {
	public static void main(String[] args) {
		//comp c = new comp(5, 7);
		comp2 c2 = new comp2(5, 6);
		c2.display();
	}
}
