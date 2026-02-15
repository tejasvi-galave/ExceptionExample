package com.rt;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class EvenNo {
	public static void main(String[] args) {
//		List<Integer> l = new ArrayList();
//		l.add(12);
//		l.add(3);
//		l.add(13);
//		l.add(6);
//		l.add(2);
//		System.out.println(l);
//		for (int a : l) {
//			if (a % 2 == 0) {
//				System.out.println("even" + " " + a);
//			} else {
//				System.out.println("odd" + " " + a);
//			}
//		}

//		List<Integer> l1 = Arrays.asList(2, 4, 5, 6, 9, 12, 23);

//		l1.stream().filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));

//		l1.stream().map(n -> n * n).forEach(n -> System.out.println(n));
//		l1.stream().map(n -> n * n).filter(n -> n % 2 == 0).forEach(n -> System.out.println(n));
//
//		l1.stream().filter(n -> n % 2 != 0).forEach(n -> System.out.println(n));
//
//		List<String> l = Arrays.asList("teju", "vishal", "ranjit");
//		l.stream().map(n -> n.toUpperCase()).forEach(n -> System.out.println(n));
//
//		List<Integer> l2 = Arrays.asList(3, 4, 4, 7, 6, 9, 8, 22, 34, 23, 21, 14);
//		l2.stream().filter(n -> n > 15).forEach(n -> System.out.println(n));

//		int first = l2.stream().findFirst().get();
//		System.out.println(first);

//		l2.stream().distinct().forEach(n -> System.out.println(n)); // remove duplicate

		// sort

//		List<Integer> l1 = Arrays.asList(4, 7, 6, 9, 8, 22, 34, 23, 21, 14);
//		l.stream().sorted().forEach(n -> System.out.println(n));

//		l.stream().sorted(Comparator.reverseOrder()).forEach(n -> System.out.println(n));

//		long count = l.stream().count();
//		System.out.println(count);
//
//		List<Integer> list = l.stream().filter(n -> n % 2 == 0).collect(Collectors.toList());
//		System.out.println(list);

		List<Integer> l1 = Arrays.asList(4, 7, 6, 9, 8, 22, 34, 23, 21, 14);

		int second = l1.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst().get();
		System.out.println(second);

		l1.stream().sorted().skip(1).findFirst().get();

	}
}
