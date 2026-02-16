package sujal;

import java.util.ArrayList;
import java.util.Collections;

public class Arraylist_2 {

	public static void main(String[] args) {
		ArrayList<String>a=new ArrayList<String>();
		a.add("apple");
		a.add("orange");
		a.add("banana");
		a.add("melon");
		System.out.println(a);
		Collections.sort(a);
		System.out.println(a);
		
	}

}
