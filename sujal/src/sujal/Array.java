package sujal;

public class Array {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		System.out.println(a[2]);
		System.out.println(a[0]);
		System.out.println(a.length);
		
		for (int i=0;i<a.length;i++)
		{
			System.out.print(a[0]+"  ");
		}
		System.out.println();
		for (int j:a)
		{
			System.out.print(j+"  ");
		}

	}

	

}
