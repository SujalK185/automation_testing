package assingmet;

public class Method_over2 {
public void printer()
{
	int a=10;
	System.out.println(a);
}
public void printer(double d)
{
System.out.println(d);
}
public void printer(String a)
{
	System.out.println(a);
}
public void printer(boolean a)
{
	System.out.println(a);	
}
		
	public static void main(String[] args) {
		Method_over2 m=new Method_over2();
		m.printer();
		m.printer(true);
		m.printer(11.11);
		m.printer("java");
		

	}

}
