package project1;

import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;

@Component
public class FootballCoach implements Coach{
	
	public FootballCoach() {
		System.out.println("In constructor: "+getClass().getSimpleName());
	}
	
	//define init method
		@PostConstruct
		public void InitializeStuff() {
			System.out.println("In InitializeStuff() : "+getClass().getSimpleName());
		}
		
		//define destroy method
		@PreDestroy
		public void DestroyStuff() {
			System.out.println("In DestroyStuff() : "+getClass().getSimpleName());
		}

	@Override
	public String getDailyWorkout() {
		return "Dribbling drills for 30 mins";
	}
	
}
