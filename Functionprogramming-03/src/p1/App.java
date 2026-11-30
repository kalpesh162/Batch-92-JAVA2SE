package p1;

import java.util.function.BiConsumer;
import java.util.function.BiFunction;
import java.util.function.BiPredicate;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.UnaryOperator;

//Print the sum of two numbers.

public class App {

	public static void main(String[] args) {

		Integer num1 = 10;
		Integer num2 = 20;

		BiConsumer<Integer, Integer> addition = (x, y) -> System.out.println(x + y);

		addition.accept(num1, num2);

		// Return the largest of two numbers.
		BiFunction<Integer, Integer, Integer> largest = (n1, n2) -> {
			Integer large;
			if (n1 > n2)
				large = n1;
			else
				large = n2;
			return large;

		};

		System.out.println(largest.apply(num1, num2));

		BiPredicate<Integer, Integer> isEven = (m, n) -> m % 2 == 0 && n % 2 == 0 ? true : false;

		System.out.println(isEven.test(num1, num2));

		// Create a BinaryOperator<String> to concatenate two strings.

		String s1 = "Kareena";
		String s2 = "Kapoor";

		BinaryOperator<String> concat = (t1, t2) -> t1.concat(t2);

		System.out.println(concat.apply(s1, s2));

		UnaryOperator<String> rev = s -> new StringBuilder(s).reverse().toString();

		System.out.println(rev.apply(s2));

		System.out.println("==========================");
		
		Consumer<Integer> binary1=val1 -> System.out.println(Integer.toBinaryString(val1));
		binary1.accept(num2); 
		System.out.println("-----------------------------------");
		Function<Integer, String> binary2= Integer::toBinaryString; 
		System.out.println(binary2.apply(num2));
		System.out.println("-----------------------------------");
		
		
		
		
		
		

	}

}
