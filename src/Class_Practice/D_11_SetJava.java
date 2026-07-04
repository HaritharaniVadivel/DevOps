package Class_Practice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class D_11_SetJava {
	
	public static void main(String[] args) {
		//Set is An Interface and it's a part of Collections
		//Set is Only Hold The Unique Value(property---->ID)
		Set<String> s= new HashSet<String>();
		
		System.out.println("Get Size:"+s.size());
		s.add("India");
		s.add("USA");
		s.add("Antatica");
		s.add("India");
		s.add("Germany");
		
		System.out.println("Size:"+s.size());
		
		Iterator<String> it = s.iterator();
		//hasNext------>boolean  , Next-------->String 
		System.out.println(it.next());//Set Doen't Maintain The Order or index
		System.out.println(it.next());
		System.out.println(it.next());
		System.out.println(it.next());
		
		while(it.hasNext()) {
			System.out.println(it.next());
		}
	}

}
