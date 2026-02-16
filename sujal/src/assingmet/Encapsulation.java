package assingmet;

public class Encapsulation {
	private int empid;
	private double salary;
	  
	public void setempid() {
		empid=10;
		salary=100000d;
	}
	public void getempid()
	{
		System.out.println(empid);
	}
	public void getsalary()
	{
		System.out.println(salary);
	}

	public static void main(String[] args) {
		Encapsulation e=new Encapsulation();
		e.setempid();
		e.getempid();
		e.getsalary();

	}

}
