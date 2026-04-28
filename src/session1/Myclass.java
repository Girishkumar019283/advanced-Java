package session1;

import java.util.function.Function;
import java.util.function.Supplier;

public class Myclass {
	private String message;
	
	public Myclass() {
		System.out.println("No args Constructor  called");
	}

	public Myclass(String message) {
		super();
		this.message = message;
	}

	public void getMessage() {
		System.out.println("Message:"+message);
	}
	
	public static void main(String[] args) {
		Supplier<Myclass> s=Myclass::new;
		Myclass m =s.get();
		
		Function<String,Myclass> f = Myclass::new;
		Myclass m1 = f.apply("Java");
		m1.getMessage();
	}

	
	

}
