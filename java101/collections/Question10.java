package collections;

import java.util.*;

class Movie_Details{

	protected String mov_name;
	protected String lead_actor;
	protected String lead_actress;
	protected String genre;
	
	Movie_Details(String mov_name , String lead_actor , String lead_actress , String genre){
		this.mov_name = mov_name;
		this.lead_actor = lead_actor;
		this.lead_actress = lead_actress;
		this.genre = genre;
	}
	
	public void setMovName(String str) {
		mov_name = str;
	}
	
	public String getMovName() {
		return mov_name;
	}
	
	public void setLeadActor(String str) {
		lead_actor = str;
	}
	
	public String getLeadActor() {
		return lead_actor;
	}
	
	public void setLeadActress(String str) {
		lead_actress = str;
	}
	
	public String getLeadActress() {
		return lead_actress;
	}
	
	public void setGenre(String str) {
		genre = str;
	}
	
	public String getGenre() {
		return genre;
	}
	
}

enum Sortby{
	MOVIENAME,
	LEADACTOR,
	LEADACTRESS,
	GENRE
}

class Movie_DetailsList{

	
}

public class Question10 {

}
