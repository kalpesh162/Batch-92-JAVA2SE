package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;
import java.util.stream.Collectors;

public class App {

	public static void main(String[] args) {

		List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
				"Karan", "Anjali");

		List<String> upperCaseNames = new ArrayList<String>();

		for (String word : friends)
			upperCaseNames.add(word.toUpperCase());

		System.out.println(friends);
		System.out.println(upperCaseNames);

		System.out.println("------------------------");

		// Using Lambada
		Consumer<String> add = (s) -> upperCaseNames.add(s.toUpperCase());

		friends.forEach(add);
		friends.forEach((s) -> upperCaseNames.add(s.toUpperCase()));

		System.out.println("--------------------------------");
		
		// Function Composition
		friends.stream()
		       .map((s) -> s.toUpperCase())
		       .forEach((name) -> System.out.println(name));
		
		
		friends.stream()
		       .map(String::toUpperCase)
		       .forEach(System.out::println);
		
		friends.stream()
		       .map((n) -> n.length())
		       .forEach(System.out::println);
		
		List<String>res=friends.stream()
							   .map(String::toUpperCase)
							   .collect(Collectors.toList());
		
		System.out.println("-------------------------------");
		System.out.println(res);
		
		List<Integer>res1=friends.stream()
							     .map((n) -> n.length())
							     .collect(Collectors.toList());
							
		
		System.out.println(res1);
		
		Set<String>res2=friends.stream()
								.map(String::toUpperCase)
								.collect(Collectors.toSet());
		System.out.println(res2);
		
		

	}

}
