package sujal;
 class parents
{
	 public void show()
	{
		System.out.println("hello");
	}
} class child extends parents
{
	public void show()
	{
		System.out.println("world");
	}
}
class boy extends parents
{
	public void show()
	{
		System.out.println("hello");
	}
}


public class Final {
	public static void main(String[] args) {
		child c=new child();
		c.show();
		boy b=new boy();
		b.show();
		

	}

}
