package session1;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.Predicate;

public class PredictDemo {
	public static void main(String[] args) {
		Predicate<Integer> p = (i)-> i>10;
		System.out.println(p.test(1));
		
		Predicate<Integer> p1 = (i) -> i%2 ==0;
		System.out.println(p.and(p1).test(22));
		
		System.out.println(p.or(p1).test(23));
		
		Predicate<Integer> p2 = (i) -> i%2 !=0;
		
		System.out.println(p.and(p2).test(33));
		System.out.println(p.and(p1.negate()).test(36));
		
		List<Instructor> list =Instructors.getAll();
		Predicate<Instructor> p3 = (i)-> i.isOnlineCourse();
		list.forEach((inst)->{
			if(p3.test(inst))
				System.out.println(inst);
		});
		
		Predicate<Instructor> p4 = (i)-> i.getYearsOfExp()>10;
		list.forEach((i)->{
			if(p3.and(p4).test(i))
				System.out.println(i.getName());
		});
		BiConsumer<String,List<String>> b3 = (n,c)-> System.out.println("Name: "+n+" Courses: "+c);
		list.forEach((i)->{
			if(p3.and(p4).test(i))
				b3.accept(i.getName(),i.getCourses());
		});
		
		
		
	}

}
