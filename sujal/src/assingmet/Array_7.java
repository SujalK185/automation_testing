package assingmet;

public class Array_7 {

	public static void main(String[] args) {
		int a[]= {10,11,35,22,9,40};
		
		System.out.println("even numbers:");
		for (int i:a)
		{
			if (i%2 ==0)
			{
				System.out.println(i);
			}
		}
		System.out.println();
		
		System.out.println("odd numbers :");
		for (int i:a)
		{
			if (i%2 !=0)
			{
				System.out.println(i);
			}
		}

	}

}
