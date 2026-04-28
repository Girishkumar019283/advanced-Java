package session1;

import java.util.List;

public class Demo2 {
	
	//reference to static method
	//Class::staticMethod
	
	public static boolean greaterthanfive (Instructor instructor)
	{
		if(instructor.getYearsOfExp()>5)
			return true;
		else
			return false;
	}
	
	public static void main(String[] args) {
		//Predicate<Instructor> p = (i) -> i.getYearsOfExp()>5;
//		Predicate<Instructor> p1 = Demo2::greaterthanfive;
		List<Instructor> list = Instructors.getAll();
//		list.forEach((x) -> {
//			if(p1.test(x))
//				System.out.println(x);
//		});
		
		list.stream().filter(Instructor::isOnlineCourse).forEach(System.out::println);
				
	}

}
