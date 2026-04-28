package session1;

public class HelloWorldTraditional implements HelloWorldInterface {

	@Override
	public void sayHello() {
		System.out.println("Hello world!!");
	}
	public static void main(String[] args) {
		HelloWorldInterface h =new HelloWorldTraditional();
		h.sayHello();
	}

}
//imperative type 
//anonymous type