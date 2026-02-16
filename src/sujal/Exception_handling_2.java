package sujal;

public class Exception_handling_2 {

	public static void main(String[] args) {
		try {
			
		
		String s=null;
		System.out.println(s.length());
		}
		catch (Exception e) {
			System.out.println(e);
		}
		finally {
			System.out.println("this is me");
		}
		System.out.println("mandotary code");
	}

}
