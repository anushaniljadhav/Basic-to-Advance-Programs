package sept19;

public class OutputGuess1 {
	String getMessage(String name) {
		return "Hello " + name;
	}

	public static void main(String[] args) {
		OutputGuess1 m = new OutputGuess1();
		String a = m.getMessage("Rajesh");
		String b = m.getMessage("Rahul");

		System.out.println(b);//
		System.out.println(a);//
	}
}
