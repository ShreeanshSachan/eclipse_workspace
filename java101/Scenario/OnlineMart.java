package Scenario;

import java.util.ArrayList;


abstract class Product{
	
	private String pname;
	private String id;
	private int quantity;
	private double cost;
	private double tax;
	
	Product(String pname , String id , int quantity , double cost, double tax){
		this.pname = pname;
		this.id = id;
		this.quantity = quantity;
		this.cost = cost;
		this.tax = tax;
	}
	
	public String getPname() {
		return pname;
	}
	
	public String getID() {
		return id;
	}
	
	public int getQuantity() {
		return quantity;
	}
	
	public double getCost() {
		return cost;
	}
	
	public boolean updateInventory(int quan) {
		if(quantity < quan) {
			System.out.println("Out of Stock");
			return false;
		}
		quantity -= quan;
		return true;
	}
	
	public void additems(int quant) {
		quantity += quant;
		System.out.println(pname + " "+quant + " items added. "+quantity+" available");
	}
	
	
}

class Electronics extends Product{
	
	Electronics(String pname , String id , int quantity , double cost, double tax){
		super(pname,id,quantity,cost,0.18);
	}
	
}

class Clothing extends Product{
	
	Clothing(String pname , String id , int quantity , double cost, double tax){
		super(pname,id,quantity,cost,0.12);
	}
	
}

class Groceries extends Product{
	
	Groceries(String pname , String id , int quantity , double cost, double tax){
		super(pname,id,quantity,cost,0.12);
	}
	
}

abstract class Consumer{
	
	static int counter = 1;
	private String name;
	private int id;
	private String type;
	private ArrayList<Product> products;
	
	Consumer(String name , int id , String type){
		this.name = name;
		this.id = counter++;
		this.type = type;
	}
	
	public String getName() {
		return name;
	}
	
	public int getID() {
		return id;
	}
	
	public ArrayList<Product> getProducts(){
		return products;
	}
	
	public void addItem(Product product , int quantity) {
		if(product.updateInventory(quantity)) {
			products.add(product);
			
		}
	}
}


public class OnlineMart {

	public static void main(String[] args) {
		
	}
}
