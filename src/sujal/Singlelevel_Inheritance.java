package sujal;

class Super {

	public void land()
	{
		System.out.println("pune");
	}
	public void land2()
	{
		System.out.println();
	}
}
class Sub extends Super
{
	public void car()
	{
		System.out.println("alto"); 
	}
}

public class Singlelevel_Inheritance {
	
 public static void main (String[] args) {
	 Sub s=new Sub();
	 s.land();
	 s.car();
	 s.land2();
 }
}
