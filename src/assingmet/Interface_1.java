package assingmet;
interface Ecommerce{
	public void placeorder();
	String s="phone";
	int a=10;
}
class amazon implements Ecommerce{

	@Override
	public void placeorder() {
		System.out.println("order placed on amazon = "+a+" "+s);
		
	}
	
}
class flipkart implements Ecommerce{

	@Override
	public void placeorder() {
		System.out.println("order placed on flipkart = "+a+" "+s);
		
	}
	
}
public class Interface_1 {

	public static void main(String[] args) {
	amazon a=new amazon();
	a.placeorder();
	flipkart f=new flipkart();
	f.placeorder();

	}

}
