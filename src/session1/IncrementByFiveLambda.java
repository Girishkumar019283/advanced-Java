package session1;

public class IncrementByFiveLambda {
	public static void main(String[] args) {
		IncrementByFive i = (a) -> {return (a+5);};
		int sum=i.inchByFive(5);
		System.out.println("Sum ="+sum);
		
		System.out.println("Total ="+ i.inchByFive(7));
	}

}
