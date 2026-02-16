package assingmet;

import java.util.ArrayList;
import java.util.Collections;

public class Arraylist_1 {

	public static void main(String[] args) {
		ArrayList<String> a=new ArrayList<String>();
		a.add("red");
		a.add("blue");
		a.add("green");
		a.add("yellow");
		System.out.println(a);
		System.out.println(a.get(2));
		a.add(1, "purple");
		System.out.println(a);
		a.remove(3);
		System.out.println(a);
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
		Collections.reverse(a);
		System.out.println(a);
		for (String i : a) {
			System.out.println(i);
		}
		
		

	}

}
