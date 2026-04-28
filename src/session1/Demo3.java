package session1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class Demo3 {
	public static void main(String[] args) {
     	List<Integer> list = Arrays.asList(1,2,3,4,5,6,7,8,9);
		
		int sum=0;
		for(int n:list) {
			if(n%2 == 0)
				sum += n*2;
		}
		System.out.println("Sum: "+sum);
		
//     	Stream<Integer> s1 = list.stream();
//     	Stream<Integer> s2= s1.filter(n -> (n%2 == 0));
//     	Stream<Integer> s3= s2.map(n ->n*2);
//     	int sum= s3.reduce(0,(a,b) -> a+b);
//     	System.out.println("sum "+sum);
     	
     	int total = list.stream().filter(n ->(n%2 == 0)).map(n -> n*2).reduce(0,(a,b)->a+b);
     	System.out.println(total);
		System.out.println("Ascending order");
     	list.stream().sorted().forEach(System.out::println);
     	
     	System.out.println("Descending order");
     	list.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);
     	
     	//from arrays
     	Stream<Integer> stream = Arrays.stream(new Integer[] {1,2,3,4});
     	
     	//stream.of()
     	Stream<String> stream1 = Stream.of("A","B","C","D");
     	
     	List<String> names = Arrays.asList("Ankita","Girish","Balu","Kumar","Anitha");
     	
     	names.stream().filter(n ->n.startsWith("A")).forEach(System.out::println);
     	
     	names.stream().filter(n ->n.startsWith("A")).map(String::toLowerCase).forEach(System.out::println);
     	
     	List<String> name=names.stream().filter(s ->s.length()>2).collect(Collectors.toList());
     	System.out.println(name);
     	
     	long count=name.stream().count();
     	System.out.println("Count:"+count);
     	
     	
     	List<String> nms = Arrays.asList("Ankita","Girish","Balu","Kumar","Anitha");
     	List<String> result=nms.stream().filter(n -> n.startsWith("A")).map(String::toUpperCase).sorted(Comparator.reverseOrder()).collect(Collectors.toList());

     	List<String> result1=nms.stream().filter(n -> n.startsWith("A")).map(String::toUpperCase).sorted(Comparator.reverseOrder()).collect(Collectors.toList());
     	System.out.println(result);
	}
	}


