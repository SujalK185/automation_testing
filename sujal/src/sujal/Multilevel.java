package sujal;
class A
{
	public void vehicle()
	{
		System.out.println("four wheeler");
	}
}
class B extends A
{
	public void bus()
	{
		System.out.println("traveller");
	}
}
class C extends B
{
	public void car()
	{
		System.out.println("maruti");
	}
}
class D extends C
{
	public void cycle()
	{
		System.out.println("bicycle");
	}
}
public class Multilevel {

	public static void main(String[] args) {
		D o=new D();
		o.bus();
		o.car();
		o.cycle();
		o.vehicle();
	}
}
