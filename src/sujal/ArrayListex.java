package sujal;

import java.util.ArrayList;

public class ArrayListex{

	public static void main(String[] args) {
		ArrayList a=new ArrayList();
		a.add(34);
		a.add("java");
		a.add('s');
		a.add(12.16);
		System.out.println(a);
		a.add(2,"sql");
		System.out.println(a);
		a.set(1, "software");
		System.out.println(a);
		a.remove(0);
		System.out.println(a);
		System.out.println(a.get(3));
		System.out.println(a.size());
		System.out.println(a.contains(12.16));
		a.clear();
		System.out.println(a);
	}

}
