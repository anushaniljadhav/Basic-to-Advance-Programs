package collect;

public class Student {

	int id;
	String div;
	double percentage;
	boolean isEligible;
	
	public Student()
	{
		
	}
	
	public Student(int id,String div,double percentage , boolean isEligible)
	{
		this.id=id;
		this.div=div;
		this.percentage=percentage;
		this.isEligible=isEligible;
	}
	
	@Override
	public String toString() {
		return "Student [id=" + id + ", div=" + div + ", percentage=" + percentage + ", isEligible=" + isEligible + "]";
	}
	
}
