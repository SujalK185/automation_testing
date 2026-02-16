package sujal;

public class Encapsulation {
	private int account;
	private String s;

	public void name(){
		account=10101011;
		s="java";
	}
	public void display() {
		System.out.println(account+" "+s);
	}
	public static void main(String[] args) {
		Encapsulation e=new Encapsulation ();
		e.name();
		e.display();

	}

}
