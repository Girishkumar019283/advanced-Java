package session1;

public class Test {
public static void main(String[] args) {
		
		HelloWorldInterface h = new HelloWorldInterface() {
			
			@Override
			public void sayHello() {
				System.out.println("Hello Java!!");
				
			}
		};
		
		h.sayHello();
	}

}
