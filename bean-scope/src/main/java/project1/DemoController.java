package project1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
	
	//define a private field for the dependency
	private Coach myCoach;
	private Coach assistantCoach;
	
	//define a constructor for dependency injection
	@Autowired
	public DemoController(@Qualifier("footballCoach")Coach coach1,@Qualifier("footballCoach") Coach coach2) {
		this.myCoach = coach1;
		this.assistantCoach = coach2;
		System.out.println("Both the instances reference the same bean ? "+(myCoach == assistantCoach));
		
	}
	
	@GetMapping("/dailyworkout")
	public String getDailyWorkout() {
		return myCoach.getDailyWorkout();
	}
}
