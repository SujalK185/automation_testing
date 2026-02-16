package sujal;

public class Access_Modifier {
	public void sum()
	{
		int a=10;
		System.out.println(a);
	}

	public static void main(String[] args) {
		Access_Modifier a=new Access_Modifier();
		a.sum();
	}

}
