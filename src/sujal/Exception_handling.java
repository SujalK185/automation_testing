package sujal;

public class Exception_handling {

	public static void main(String[] args) {
		try {
			int a=7/0;
		System.out.println(a);
		}
		catch (Exception e){
			System.out.println(e);
		}
		finally {
			System.out.println("this is final");
		}
		System.out.println("mandotary code");
	}
	}
	


