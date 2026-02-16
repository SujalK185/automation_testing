package assingmet;

public class Practise_2 {

	public static void main(String[] args) {
		int a=1,b=55,c=18,d=2;
		
		if(a<b&&a<c&&a<d)
		{
			System.out.println(a);
		}
		else if(b<c&&b<d&&b<a){
			System.out.println(b);
		}
		else if(c<a&&c<b&&c<d) {
			System.out.println(c);
		}
		else {
			System.out.println(d);
		}
		
	}

}
