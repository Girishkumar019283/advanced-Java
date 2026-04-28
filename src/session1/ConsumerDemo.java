package session1;

import java.util.function.Consumer;

public class ConsumerDemo {
	public static void main(String[] args) {
		Consumer<String> c=(x)  -> {System.out.println(x.length()+"value of x:"+x);};
		c.accept("Java");
		c.accept("Spring Boot");
		
		Consumer<Integer> d = (a) ->{
			System.out.println((a+a));
			System.out.println((a*a));
		};
		d.accept(10);
		
	}

}
