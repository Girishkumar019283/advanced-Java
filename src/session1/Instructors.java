package session1;

import java.util.Arrays;
import java.util.List;

public class Instructors {
	public static List<Instructor> getAll(){
		Instructor inst1 = new Instructor("Girish",11,"Tester","Male",false, Arrays.asList("java","SB"));

		Instructor inst2 = new Instructor("Retheesh",25,"Tester","Male",true, Arrays.asList("Spring"));

		Instructor inst3 = new Instructor("Praveen",15,"Tester","Male",false, Arrays.asList("py"));

		Instructor inst4 = new Instructor("Praveena",35,"Tester","Female",false, Arrays.asList("py"));

		Instructor inst5 = new Instructor("Priya",5,"Tester","Female",true, Arrays.asList("py"));
		
		List<Instructor> list = Arrays.asList(inst1,inst2,inst3,inst4,inst5);

		

		return list;
	}
}
