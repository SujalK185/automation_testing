package assingmet;

public class Method_overloading {
	public void calculator()
	{
		int a=10,b=20;
		int c=a+b;
		{
			System.out.println(c);
		}
		
	}
	public void calculator(double a,double b)
	{
		double c=a+b;
	
		System.out.println(c);
	}
	public void calculator(int a, int b, int c)
	{
		int d=a+b+c;
	
		System.out.println(d);
	}
	public void calculator(String a,String b)
	{
		String s=(a+" "+b);
		System.out.println(s);
	}

	public static void main(String[] args) {
		Method_overloading m=new Method_overloading ();
		m.calculator();
		m.calculator(22.22d,22.22d);
		m.calculator("java", "sql");
		m.calculator(10, 20, 30);
	

	}

}
