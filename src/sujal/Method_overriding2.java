package sujal;
class RBI1
{
	public float rot()
	{
		return 0;
	}
}
class BOI1 extends RBI1
{
	public float rot()
	{
		return 7.2f;
	}
}
class SBI1 extends RBI1
{
	public float rot()
	{
		return 5.2f;
	}
}


public class Method_overriding2 {

	public static void main(String[] args) {
		BOI1 b=new BOI1();
		System.out.println(b.rot());
		SBI1 s=new SBI1();
		System.out.println(s.rot());
		

	}

}
