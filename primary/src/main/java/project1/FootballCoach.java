package project1;

import org.springframework.stereotype.Component;

@Component
public class FootballCoach implements Coach{

	@Override
	public String getDailyWorkout() {
		return "Dribbling drills for 30 mins";
	}
	
}
