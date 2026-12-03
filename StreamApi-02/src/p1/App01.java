package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class App01 {
	
	public static void main(String[] args) {
		
		List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
				"Karan", "Anjali");

		
		List<String>startsWithN=new ArrayList<String>();
		
		for(String name:friends) {
			 if(name.startsWith("R"))
				 startsWithN.add(name);
		}
		
		System.out.println(startsWithN);
		
		friends.stream()
		       .filter((String n) -> n.startsWith("R"))
		       .forEach(System.out::println);
		
		friends.stream()
		   .map(nam -> nam.toUpperCase())
	       .filter((String n) -> n.startsWith("R"))
	       .forEach(System.out::println);
		
		
		friends.stream()
		   .map(String::toUpperCase)
	       .filter((String n) -> n.startsWith("R"))
	       .forEach(System.out::println);
		
		System.out.println("---------------------------------------");
		
		
		
	}

}
