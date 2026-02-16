package assingmet;

import java.util.ArrayList;
import java.util.Collections;

public class Arraylist_2 {

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(89);
		a.add(78);
		a.add(56);
		a.add(45);
		a.add(199);
		System.out.println(a);
		System.out.println(a.get(4));
		a.add(2, 200);
		System.out.println(a);
		a.remove(1);
		System.out.println(a);
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
		Collections.reverse(a);
		System.out.println(a);
		
	}

}
