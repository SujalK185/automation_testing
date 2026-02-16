package assingmet;
class animal {
	public void sound()
	{
		System.out.println("animal makes a sound");
	}
}
class dog extends animal{
	public void bark()
	{
		System.out.println("dog barks"); 
	}
}
class cat extends animal{
	public void meow()
	{
		System.out.println("cat meows");
	}

}
 public class Assingment{
	 public static void main(String[] args) {
		 dog myDog = new dog();
		 myDog.sound();
		 myDog.bark();
		 
		 cat myCat = new cat();
		 myCat.sound();
		 myCat.meow();
		 
	 }
 }
