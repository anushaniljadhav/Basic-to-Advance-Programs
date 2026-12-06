package sept30;

 class Parent {

	void surName()
	{
		System.out.println("Bhise ");
	}
}

class Child extends Parent{
	
	public static void main(String[] args) {
		Child c = new Child();
		c.surName();
	}
}
