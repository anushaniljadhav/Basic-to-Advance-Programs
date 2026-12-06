package sept30;

class A {
	int x = 10;

	A() {
		show();
	}

	void show() {
		System.out.println("A " + x);// 1 //2 //1
	}
}

class B extends A {
	B() {
		System.out.println("B Constructor called");// 2 // 1 //1 //1 //1 //1
		show();
	}

	void show() {
		System.out.println("B");
	}
}

public class C extends B {

	C() {
		System.out.println("C Constructor called");// 2 // 1 //1 //1 //1 //1
	}

	void show() {
		System.out.println("C show call");
	}

	public static void main(String[] args) {
		C obj = new C();
		System.out.println(obj.x);
	}
}
