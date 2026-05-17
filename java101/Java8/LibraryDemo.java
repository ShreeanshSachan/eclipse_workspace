package Java8;

import java.util.ArrayList;
import java.util.List;

class Book{
	
	private String title;
	private String genre;
	private String author;
	private int quantity;
	private double price;
	
	Book(String title , String genre , String author , int quantity , double price){
		this.title = title;
		this.genre = genre;
		this.author = author;
		this.quantity = quantity;
		this.price = price;
	}
	
	public String getTitle() {
		return title;
	}
	
	public void setTitle(String str) {
		title = str;
	}
	
	public String getGenre() {
		return genre;
	}
	
	public void setGenre(String str) {
		genre = str;
	}
	
	public String getAuthor() {
		return author;
	}
	
	public void setAuthor(String str) {
		author = str;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public void setQuantity(int quan) {
		quantity = quan;
	}
	
	public double getPrice() {
		return price;
	}
	
	public void setPrice(int pr) {
		price = pr;
	}
	
}

class LibrarySystem {
	
	List<Book> books = new ArrayList<>();
	
	
	
}
public class LibraryDemo {

	public static void main(String[] args) {
		
	}
}
