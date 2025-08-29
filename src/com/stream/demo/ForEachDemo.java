package com.stream.demo;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class ForEachDemo {
	
	public static void main(String[] args) {
		
		List<String> list = new ArrayList<String>();
		
		list.add("India");
		list.add("USA");
		list.add("Srilanka");
		list.add("Australia");
		
		list.stream().forEach(t -> System.out.println(t));
		list.stream().filter(k -> k.startsWith("I")).forEach(k -> System.out.println(k));
		
		Map<Integer, String> map = new HashMap<Integer, String>();
		
		map.put(1, "a");
		map.put(2, "b");
		map.put(3, "c");
		map.put(4, "d");
		
		map.entrySet().stream().forEach((k) -> System.out.println(k.getKey()+":"+k.getValue()));
		map.entrySet().stream().filter(obj -> obj.getValue() == "a")
		.forEach(obj -> System.out.println(obj.getKey()+":"+obj.getValue()));
		
		Stream<String> listStream = list.stream();
		listStream.forEach(System.out::println);
		
		//Stream.of()
		System.out.println("Stream.of()");
		Stream<String> stream = Stream.of("Apple", "Orange", "Mango");
		stream.forEach(System.out::println);
		
		//Arrays.stream()
		System.out.println("Arrays.of()");
		int[] array = {1, 2, 3, 4};
		IntStream intStream = Arrays.stream(array);
		intStream.forEach(System.out::println);
		
		//Stream.builder()
		System.out.println("Stram.builder()");
		Stream.Builder<Integer> builder = Stream.builder();
		builder.add(1).add(2).add(3).add(4);
		Stream<Integer> stream1 = builder.build();
		stream1.forEach(System.out::println);
		
		//Stream.generate()
		System.out.println("Stream.generate()");
		Stream<Double> randomNumbers = Stream.generate(Math::random).limit(5);
		randomNumbers.forEach(System.out::println);
		
		//Stream.iterate()
		System.out.println("Stream.iterate()");
		Stream<Integer> evenNumbers = Stream.iterate(0, n -> n + 2).limit(5);
		evenNumbers.forEach(System.out::println);
		
		//Files.lines()
		System.out.println("Files.lines()");
		Stream<String> fileStream = null;
		try {
			fileStream = Files.lines(Paths.get("C:\\Users\\uvais.khan\\OneDrive - Bounteous\\Desktop\\test.txt"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		fileStream.forEach(System.out::println);
		
		//IntStream.range()
		System.out.println("IntStream.range()");
		// Output: 1234
		IntStream.range(1, 5).forEach(System.out::print);
		// Output: 12345
		IntStream.rangeClosed(1, 5).forEach(System.out::print); 

	}

}
