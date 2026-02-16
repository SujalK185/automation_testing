package sujal;

public class Exception_handling_throws {
	public void check(int age) throws  Exception{
	if (age <=18) {
		throw new Exception("access denied");
	}
	else {
		System.out.println("access permitted");
	}
	}
	public static void main(String[] args) throws Exception {
		Exception_handling_throws e=new Exception_handling_throws();
		try {
		e.check(10);
		}
		catch (Exception f){
			System.out.println(f);
			
		}
	}

}
