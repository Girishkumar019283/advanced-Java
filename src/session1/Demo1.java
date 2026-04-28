package session1;

import java.util.Arrays;
import java.util.List;

public class Demo1 {
	public static void main(String[] args) {
		List<Instructor> list = Instructors.getAll();
		
		//list.forEach((i) ->System.out.println(i));
		
		list.forEach(System.out::println);
		
		List<String> l=Arrays.asList("Java","SpringBoot","MicroServices");
		//l.forEach((i) -> {System.out.println(i.toUpperCase());});
		//l.forEach(String::toUpperCase);
		
		l=l.stream().map(String::toUpperCase).toList();
		System.out.println(l);
		
		l.stream().map(String::toUpperCase).forEach(System.out::println);
	}

}
