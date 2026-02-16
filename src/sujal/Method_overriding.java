package sujal;

class RBI
{
	public void rot()
	{
		System.out.println("0");
	}
}
class BOI extends RBI
{
	public void rot()
	{
		System.out.println("8.2");
	}
}
class SBI extends RBI
{
	public void rot()
	{
		System.out.println("4.2");
	}
}

public class Method_overriding {
	
	public static void main(String[] args) {
		BOI b=new BOI();
		b.rot();
		SBI s=new SBI();
		s.rot();
		
		

	}

}
