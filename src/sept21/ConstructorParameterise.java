package sept21;
public class ConstructorParameterise {

	String name;
	int age;

	ConstructorParameterise() {
		System.out.println("from Constructor method");//1
	}

	ConstructorParameterise(String str, int Age) {
		name = str;// ram
		age = Age;
		System.out.println("name "+name);
		System.out.println("Age "+age);
	}

	void Demo() {
		System.out.println("hello Demo method");//2
	}

	public static void main(String[] args) {
		 new ConstructorParameterise();
		//dd.Demo();
		System.out.println("from main method");//3
		ConstructorParameterise d = new ConstructorParameterise("Ram", 22);
		d.Demo();
	}
}