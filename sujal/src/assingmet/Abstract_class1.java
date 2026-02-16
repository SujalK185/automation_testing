package assingmet;
abstract class vehicle1
{
	public abstract void  move();	
}
class car1 extends vehicle1{

	@Override
	public void move() {
		System.out.println("car is moving on road");
		
	}
}
class boat extends vehicle1{

	@Override
	public void move() {
		System.out.println("boat is sailing in water");
		
	}
	
}
	

public class Abstract_class1 {

	public static void main(String[] args) {
		car1 c=new car1();
		c.move();
		boat b=new boat();
		b.move();
		
		
	}

}
