package sept22;

class A {
	void show() {
		System.out.print("A");
	}
}

class B extends A {
	void show() {
		System.out.print("B");
	}

	void test() {
		this.show();
	}
}

public class Main {
	public static void main(String[] args) {
		new B().test();
	}
}