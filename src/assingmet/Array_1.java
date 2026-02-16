package assingmet;

public class Array_1 {

	public static void main(String[] args) {
		int a[]= {10,30,22,76,1,55};
		int max=a[0];
		int min=a[0];
		
		for (int i=0;i<a.length;i++)
		{
			if (a[i]<min)
			{
				min=a[i];
			}
		}
		System.out.println(min);
		
		for (int i=0;i<a.length;i++)
		{
			if (a[i]>max)
			{
				max=a[i];
			}
		}
		System.out.println(max);

	}

}
