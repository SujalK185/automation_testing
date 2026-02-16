package sujal;

abstract class abclass{
	public abstract void method1();
	public void method2()
	{
		System.out.println("hello");
	}
}
class calling extends abclass {

	@Override
	public void method1() {
		System.out.println("world");
		
	}
	
}

public class Abstract_class {

	public static void main(String[] args) {
		calling c=new calling();
		c.method1();
		c.method2();
	}

}
