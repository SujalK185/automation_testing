package assingmet;
class animal1 {
	public void eat()
	{
		System.out.println("food");
	}
}
class dog1 extends animal1{
	public void bark()
	{
		System.out.println("loud");
	}
}

public class Assingment2 {

	public static void main(String[] args) {
		dog1 myDog = new dog1();
		myDog.eat();
		myDog.bark();
		
		

	}

}
