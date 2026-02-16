package assingmet;

abstract class payment{
	public abstract void makepayment();
	double $=1000.50d;
}
class creditcardpayment extends payment{

	@Override
	public void makepayment() {
		System.out.println("paid "+$+" "+"amount using credit card");
		
	}

	
}
class upipayment extends payment{

	@Override
	public void makepayment() {
		System.out.println("paid "+$+" "+"amount using upi");
		
	}
	
}

public class Abstract_class2 {

	public static void main(String[] args) {
		creditcardpayment c=new creditcardpayment();
		c.makepayment();
		upipayment u=new upipayment();
		u.makepayment();

	}

}
