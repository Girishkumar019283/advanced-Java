package session1;

import java.util.List;
import java.util.function.BiConsumer;
import java.util.function.BiPredicate;

public class BiPredicateDemo {
	public static void main(String[] args) {
		List<Instructor> list = Instructors.getAll();
		
		BiPredicate<Boolean, String> p = (o,g) -> o==true && g.equalsIgnoreCase("female");
		BiConsumer<String, String> b = (a,c) -> System.out.println("Name :"+a+" Gender :"+c);
		
		list.forEach((i) -> {
			if(p.test(i.isOnlineCourse(), i.getGender()))
				b.accept(i.getName(), i.getGender());
		});
		
		
	}

}
