package assingmet;

public class Array_5 {

	public static void main(String[] args) {
		int a[]= {10,20,30,40,50};
		
		if (a.length>0)
		{
			System.out.println("First element= "+ a[0]);
			System.out.println("Last element= "+ a[a.length-1]);
		}
		else {
			System.out.println("array is empty");
		}

	}

}
