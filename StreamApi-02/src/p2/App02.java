package p2;

import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class App02 {

	public static void main(String[] args) {
		List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
				"Karan", "Anjali");

		Predicate<String> predict = new Predicate<String>() {
			@Override
			public boolean test(String t) {
				System.out.println("PREDICATE CALLED");
				return t.startsWith("R");
			}
		};

		friends.stream().filter(predict);

		System.out.println("THANK YOU");

		Consumer<String> consume = new Consumer<String>() {
			@Override
			public void accept(String t) {

				System.out.println("***" + t + "****");
			}
		};

		friends.stream()
			   .filter(predict)
			   .forEach(consume);

		
	}

}
