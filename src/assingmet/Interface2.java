package assingmet;
interface vehicles {
	public void start();
}

interface fuel {
	public void refuel();
}

class cars implements vehicles,fuel
{

	@Override
	public void refuel() {
		System.out.println("car refueled with 30 litres");
		
	}

	@Override
	public void start() {
		System.out.println("car is starting with key ignition");
		
	}
	
}

class bikes implements vehicles,fuel
{

	@Override
	public void refuel() {
		System.out.println("bike refueled with 10 litres");
		
	}

	@Override
	public void start() {
		System.out.println("bike is strating with self start button");
		
	}
	
}


public class Interface2 {

	public static void main(String[] args) {
		cars c=new cars();
		c.start();
		c.refuel();
		bikes b=new bikes();
		b.start();
		b.refuel();

	}

}
