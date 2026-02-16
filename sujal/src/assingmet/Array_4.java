package assingmet;

public class Array_4 {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		
		int b[]= new int[a.length];
		
		for (int i=0;i<a.length;i++)
		{
			b[i]=a[i];
		}
		System.out.println("copied array: ");
		for (int c:b)
		{
			System.out.println(c + " ");
		}

	}

}
