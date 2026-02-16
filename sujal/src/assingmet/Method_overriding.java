package assingmet;

class vehicle
{
	public void speed()
	{
		System.out.println("speed limit");
	}
}
class car extends vehicle
{
	public void speed()
	{
		System.out.println("120 km/h");
	}
	
}
class bike extends vehicle
{
	public void speed()
	{
		System.out.println("100 km/h");
	}
}


public class Method_overriding {

	public static void main(String[] args) {
		vehicle v=new vehicle();
		v.speed();
		car c=new car();
		c.speed();
		bike b=new bike();
		b.speed();
		

	}

}
