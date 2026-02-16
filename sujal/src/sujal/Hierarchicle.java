package sujal;
class parent
{
	public void greet()
	{
		System.out.println("hello");
	}
}
class child1 extends parent 
{
	public void greet1()
	{
		System.out.println("good morning");
	}
}
class child2 extends  parent
{
	public void greet2()
	{
		System.out.println("good afternoon");
	}
}
class child3 extends parent
{
	public void greet3()
	{
		System.out.println("good night");
	}
}
public class Hierarchicle {

	public static void main(String[] args) {
		child1 c=new child1();
		c.greet();
		c.greet1();
		child2 c2=new child2();
		c2.greet();
		c2.greet2();
		child3 c3=new child3();
		c3.greet();
		c3.greet3();
		

	}

}
