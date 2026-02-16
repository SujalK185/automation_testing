package sujal;

public class Method_overloading {
    public  void sum()
    {
    	int a=45,b=75;
    	int c=a+b;
    	System.out.println(c);
    }
    public void sum(int a,int b)
    {
    	int c=a+b;
    	System.out.println(c);
    }
    public void sum(int a,int b,int d)
    {
    	int c=a+b+d;
    	System.out.println(c);
    }
	public void sum(float a,float b)
	{
		float c=a+b;
		System.out.println(c);
	}
	public void sum(String a,String b)
	{
		System.out.println(a+" "+b);
	}
	
	public static void main(String[] args) {
		Method_overloading m= new Method_overloading();
		m.sum();
		m.sum(12.12f, 13.13f);
		m.sum(10, 20);
		m.sum("mysql", "java");
		m.sum(10, 20, 30);
		

	}

}
