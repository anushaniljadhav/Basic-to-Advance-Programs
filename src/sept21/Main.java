package sept21;

class A {
	A() {
		System.out.println("1");
		System.out.print("A");
	}
}

class B extends A {
	B() {
		System.out.println("2");
		System.out.print("B");
	}
}

public class Main {
	public static void main(String[] args) {
		new B();
	}
}