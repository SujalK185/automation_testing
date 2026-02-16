package sujal;
abstract class calculation{
	int a=20,b=10;
	public abstract void sum();
	public abstract void sub();
	public void multiplication()
	{
		int c=a*b;
		System.out.println(c);
	}
}
class calculation2 extends calculation
{

	@Override
	public void sum() {
		int c=a+b;
	System.out.println(c);
	}

	@Override
	public void sub() {
		int c=a-b;
		System.out.println(c);
	}
	
}
public class Abstract_class_2 {

	public static void main(String[] args) {
		calculation2 c2=new calculation2();
		c2.sum();
		c2.sub();
        c2.multiplication();

	}

}
