// class a {
// 	void m() {
// 		System.out.println("hello m");
// 	}

// 	void n() {
// 		System.out.println("hello n");
// 		// m();//same as this.m()
// 		this.m();
// 	}
// }

// class A {
// 	public static void main(String args[]) {
// 		A a = new A();
// 		a.n();
// 	}
//}
class S2 {
	void m(S2 obj) {
		System.out.println("method is invoked");
	}

	void p() {
		m(this);
	

	}

	public static void main(String args[]) {
		S2 s1 = new S2();
		s1.p();
	}
}