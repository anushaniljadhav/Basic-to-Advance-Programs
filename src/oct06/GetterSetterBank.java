package oct06;

class Compony {
	private long id;
	private String name;
	private double salary;
	private long mobileNumber;
	private String deparment;
	private String desc;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		this.salary = salary;
	}

	public long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(long mobileNumber) {
		if (String.valueOf(mobileNumber).length() == 10) {
			this.mobileNumber = mobileNumber;
		} else {
			System.out.println(" invalid Mobile Number :");
		}
	}

	public String getDeparment() {
		return deparment;
	}

	public void setDeparment(String deparment) {
		String depa[] = { "Devloping", "Testing", "HR", "hr", "devlopment", "testing", "Devlopment" };
		if (deparment.equals(depa)) {
			this.deparment = deparment;
		} else {
			System.out.println("Enter Valid Deparment");
		}
	}

	public String getDesc() {
		return desc;
	}

	public void setDesc(String desc) {
		this.desc = desc;
	}

}

class Employee extends Compony {
	public void getData() {
		System.out.println("Employee Name :" + getName());
		System.out.println("Employee Id:" + getId());
		System.out.println("Employee Salary :" + getSalary());
		System.out.println("Employee Mobile Number:" + getMobileNumber());
		System.out.println("Employee Deparment :" + getDeparment());
		System.out.println("Employee Designation :" + getDesc());
	}
}

public class GetterSetterBank {
	public static void main(String[] args) {
		Employee ep = new Employee();
		ep.setName("Rupesh More");
		ep.setId(45029);
		ep.setDeparment("Devlopment");
		ep.setMobileNumber(9529490388l);
		ep.setSalary(330262.21);
		ep.setDesc("Devlopment");
		ep.getData();
	}
}
