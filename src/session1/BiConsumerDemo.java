package session1;
import java.util.List;
import java.util.function.BiConsumer;
public class BiConsumerDemo {
	public static void main(String[] args) {
		BiConsumer<Integer,Integer> b = (a,c) ->System.out.println(a+c);
		b.accept(10,20);
		
		List<Instructor> list=Instructors.getAll();
		BiConsumer<String,String> biConsumer = (n,g)-> System.out.println("Name: "+n+" Gender: "+g);
		list.forEach((i)->biConsumer.accept(i.getName(),i.getGender()));
		
		
		BiConsumer<String,List<String>> b1 = (n,c)-> System.out.println("Name: "+n+" Courses: "+c);
		list.forEach((i)->b1.accept(i.getName(),i.getCourses()));
		
		;
		
		BiConsumer<String,String> b2 = (n,g)-> System.out.println("Name: "+n+" Gender: "+g);
		list.forEach((l)->{
			if(l.isOnlineCourse())
			b2.accept(l.getName(),l.getGender());
		});
		
		
	}
}
