package sujal;
interface area{
	int r=4;
	int l=4,b=5;
	public void circle();
	public void rectangle();
}
interface area2{
	public void square();
}
class areaclass implements area,area2
{

	@Override
	public void square() {
		int a=5;
		int c=a*a;
		System.out.println(c);
		
	}

	@Override
	public void circle() {
		double p=3.14d;
		double c=2*p*r;
		System.out.println(c);
	}

	@Override
	public void rectangle() {
		int c=l*b;
		System.out.println(c);
		
	}
	
}

public class Interface {

	public static void main(String[] args) {
		area a=new areaclass();
		a.circle();
		a.rectangle();
		area2 a2=new areaclass();
		a2.square();

	}

}
