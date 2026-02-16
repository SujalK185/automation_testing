package assingmet;

public class Array_6 {

	public static void main(String[] args) {
		int a[]= {10,20,30,40};
		
		int b= a[1];
		a[1]=a[3];
		a[3]=b;
		
		for (int c:a)
		{
			System.out.println(c);
		}
				

	}

}
