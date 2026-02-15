package com.rt;

import java.util.Arrays;
import java.util.List;

public class Even {
	public static void main(String[] args) {
		List<Integer> l = Arrays.asList(2, 4, 5, 6, 7, 1);
		l.stream().filter(n -> n % 2 != 0).forEach(n -> System.out.println(n)); // odd number
		l.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println("even" + n)); // even

		l.stream().forEach(n -> System.out.println(n));

		String str = "teju";
		System.out.println(str.charAt(0));
	}
}
