package session1;

import java.util.List;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.function.Predicate;

public class FunctionDemo {
	public static void main(String[] args) {
		Function<Integer,Double> f1 = (n) -> Math.sqrt(n);
		System.out.println("Square root of  64: "+f1.apply(64));
		
		Function<String,String> f2 = (n) -> n.toLowerCase();
		System.out.println(f2.apply("JaVa"));
		
		Function<String,String> concatFunction = (s) ->s.concat("is PRrogramming language");
		System.out.println(f2.andThen(concatFunction).apply("Java "));
		
		System.out.println(f2.compose(concatFunction).apply("Programming"));
		
		Function<List<Instructor>,Map<String,Integer>> mapfunction = 
				(i -> {Map<String,Integer> map =new HashMap<String, Integer>();
				i.forEach(inst -> {
					map.put(inst.getName(),inst.getYearsOfExp());
				});
				   return map;
				}); 
		
				System.out.println(mapfunction.apply(Instructors.getAll()));
			
		Predicate<Instructor> p1 = (i)-> i.isOnlineCourse();		
				
		Function<List<Instructor>,Map<String,Integer>> mapfunc = 
				(i -> {Map<String,Integer> map =new HashMap<String, Integer>();
				i.forEach(inst -> {
					if(p1.test(inst))
					map.put(inst.getName(),inst.getYearsOfExp());
				});
				 return map;
				}); 
				
				System.out.println(mapfunc.apply(Instructors.getAll()));
						
		Predicate<Instructor> p2 = (i)-> i.getYearsOfExp()>20;
		
		Function<List<Instructor>,Map<String,Integer>> mapf = 
				(i -> {Map<String,Integer> map =new HashMap<String, Integer>();
				i.forEach(inst -> {
					if(p1.and(p2).test(inst))
					map.put(inst.getName(),inst.getYearsOfExp());
				});
				 return map;
				}); 
				
				System.out.println(mapf.apply(Instructors.getAll()));
				
	}

}
