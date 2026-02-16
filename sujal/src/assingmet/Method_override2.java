package assingmet;
class employee5
{
	public void calculatesalary()
	{
		System.out.println("salary");
	}
}
class manager5 extends employee5
{
	public void calculatesalary()
	{
		System.out.println("80,000");
	}
}
class developer5 extends employee5
{
	public void calculatesalary()
	{
		System.out.println("60,000");
	}
}

public class Method_override2 {

	public static void main(String[] args) {
		
		manager5 m=new manager5();
		m.calculatesalary();
		developer5 d=new developer5();
		d.calculatesalary(); 
	

	}

}
