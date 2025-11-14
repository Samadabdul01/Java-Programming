//java member inner class

// class A{
// 	class B{
// 		void inn(){
// 			System.out.println("Inner class method ");
// 		}
// 	}
// 	void out(){
// 		System.out.println("Outer class method");
// 	}
// }
// public class innerclass {
// 	public static void main(String[] args) {
// 		A a = new A();
// 		A.B b1 = a.new B ();
// 		b1.inn();
// 		a.out();
// 	}
// }

//  java local inner class 

// public class innerclass{
// 	 void localclass(){
// 		class lcl{
// 			void display(){
// 				System.out.println("Method of inner class is executed ");
// 			}
// 			lcl(){
// 				System.out.println("Local class constructor is executed");
// 			}
// 		}
// 		lcl l = new lcl();
// 		l.display();
// 	}
// 	public static void main(String[] args) {
// 		//localclass();
// 		innerclass i = new innerclass();
// 		i.localclass();
// 	}
// }

public class innerclass{
	static String name;
	static class staticnested{
		void display(){
			System.out.println("Name of the student is "+name);
		}
	}
	public static void main(String[] args) {
		innerclass.staticnested obj = new innerclass.staticnested();
		obj.display();
	}
}



