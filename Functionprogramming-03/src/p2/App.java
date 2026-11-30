package p2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;

public class App {

	public static void main(String[] args) {
		List<String> actors = Arrays.asList("Shah Rukh Khan", "Salman Khan", "Aamir Khan", "Akshay Kumar",
				"Hrithik Roshan", "Ranbir Kapoor", "Ranveer Singh", "Ajay Devgn", "Vicky Kaushal", "Varun Dhawan");

		List<String> actresses = Arrays.asList("Deepika Padukone", "Alia Bhatt", "Katrina Kaif", "Kareena Kapoor",
				"Priyanka Chopra", "Kiara Advani", "Shraddha Kapoor", "Kriti Sanon", "Anushka Sharma", "Madhuri Dixit");

		System.out.println("Iterative Approach or Imerative Apporoach");
		for (int i = 0; i < actors.size(); i++)
			System.out.println(actors.get(i));
		System.out.println("****************************");
		// for each
		for (String name : actors)
			System.out.println(name);

		System.out.println("****************************");
		Iterator<String> itr = actors.iterator();
		while (itr.hasNext())
			System.out.println(itr.next());
		System.out.println("****************************");

		Consumer<String> names = (val) -> System.out.println("==>" + val);

		actors.forEach(names);

		System.out.println("---------------------------");

		actors.forEach((val) -> System.out.println("==>" + val));

		System.out.println("---------------------------");

		actors.forEach(val-> System.out.println("==>" + val));
		System.out.println("---------------------------");
		//val-> System.out.println("==>" + val)
		actors.forEach(System.out::println);
		
		

	}

}
