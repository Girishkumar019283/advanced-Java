package session1;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class EmpTest {
	public static void main(String[] args) {
		
		List<Employee> l=Arrays.asList(new Employee(1,"Girish",20250.89),
				new Employee(2,"kumar",27250.89),
				new Employee(3,"lalyth",25250.89),
				new Employee(4,"Abi",20900.89),
				new Employee(4,"Abi",20900.89));
		
		l.stream().sorted(Comparator.comparing(Employee::getName)).forEach(System.out::println);

		
		l.stream().sorted(Comparator.comparing(Employee::getName,
				String.CASE_INSENSITIVE_ORDER)).forEach(System.out::println);
		
		l.stream().map(i -> i.getName().toLowerCase()).sorted().forEach(System.out::println);
		
		l.stream().sorted(Comparator.comparing(Employee::getName).thenComparing(Employee::getSalary).reversed()).forEach(System.out::println);
		
		//Ascending
		l.stream().sorted(Comparator.comparingDouble(Employee::getSalary)).forEach(System.out::println);
		
		
		//Descending
		l.stream().sorted(Comparator.comparingDouble(Employee::getSalary).reversed()).forEach(System.out::println);
		
		l.stream().filter(n ->n.getSalary()>25000).forEach(System.out::println);
		
		List<String> names = l.stream().map(Employee::getName).collect(Collectors.toList());
		names.forEach(System.out::println);
		
		//set
		Set<String> s=l.stream().map(Employee::getName).collect(Collectors.toSet());
		System.out.println(s);
		
		//Total salary
		double total=l.stream().map(e -> e.getSalary()).reduce(0.0,(a,b)->a+b);
		System.out.println(total);
		
		double min=l.stream().map(e -> e.getSalary()).reduce(Double.MAX_VALUE,(a,b)->a<b?a:b);
		System.out.println(min);
		
		Employee e =l.stream().min(Comparator. comparing(Employee :: getSalary) ) .get();
		System.out.println("Employee with minimum sal = "+e);
	}

}

