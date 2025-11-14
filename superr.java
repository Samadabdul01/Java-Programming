class animal{
	void color(){
		System.out.println("black");
	}
}
class dog extends animal{
	void type(){
		System.out.println("mammal");
	}
	//super.color();
}
public class superr {
	public static void main(String[] args) {
		dog a = new dog();
		a.color();
		a.type();
	}
}

