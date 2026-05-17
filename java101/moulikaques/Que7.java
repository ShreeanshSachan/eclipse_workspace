package moulikaques;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

abstract class DessertItem{
	
	protected double cost;
	protected double tax;
	protected String name;
	protected String type;
	
	DessertItem(double cost , double tax, String name , String type){
		this.cost = cost;
		this.tax = tax;
		this.name = name;
		this.type = type;
	}
	
	public abstract double getCost();
	
}


class Candy extends DessertItem{
	
	Candy(double cost , double tax , String name ){
		super(cost,tax,name,"Candy");
	}

	@Override
	public double getCost() {
		return 60*(cost+tax*cost);
	}
	
}

class Cookie extends DessertItem{
	
	Cookie(double cost , double tax , String name){
		super(cost,tax,name,"Cookie");
	}

	@Override
	public double getCost() {
		return 70*(cost+tax*cost);
	}
	
}

class IceCream extends DessertItem{
	
	IceCream(double cost , double tax , String name){
		super(cost,tax,name,"Ice Cream");
	}

	@Override
	public double getCost() {
		return (cost+tax*cost);
	}
	
}

class Owner{
	
	protected ArrayList<DessertItem> desserts;
	
	public void addItems(DessertItem obj) {
		
		desserts.add(obj);
		System.out.println("Added Dessert Item : "+obj.name+"\n");
		
	}
	
	public void displayItem() {
		
		for(DessertItem x : desserts) {
			System.out.println("Dessert Name : "+x.name+" Type : "+x.type+" Cost : "+x.cost);
		}
		System.out.println();
		
	}
	
}

class Customer{

	private HashMap<DessertItem , Integer> order = new HashMap<>();
	
	public void addItems(DessertItem obj , int quantity) {
			order.put(obj , order.getOrDefault(obj,0)+quantity);
			System.out.println("Added Dessert Item : "+obj.name+" Quantity : "+quantity+"\n");
			
		}
	
	public void TotalCost() {
		
		double totalCost = 0;
		for(Map.Entry<DessertItem,Integer> x : order.entrySet()) {
			totalCost += x.getKey().getCost()*x.getValue();
		}
		System.out.println("Total Cost in Rupees : "+totalCost);
		
	}
	
}
public class Que7 {

	public static void main(String[] args) {

	    Scanner sc = new Scanner(System.in);

	    Owner owner = new Owner();
	    owner.desserts = new ArrayList<>();

	    owner.addItems(new Candy(5, 0.10, "Candy A"));
	    owner.addItems(new Candy(8, 0.10, "Candy B"));
	    owner.addItems(new Candy(10, 0.10, "Candy C"));
	    owner.addItems(new Candy(12, 0.10, "Candy D"));
	    owner.addItems(new Candy(15, 0.10, "Candy E"));

	    owner.addItems(new Cookie(3, 0.05, "Cookie A"));
	    owner.addItems(new Cookie(4, 0.05, "Cookie B"));
	    owner.addItems(new Cookie(5, 0.05, "Cookie C"));
	    owner.addItems(new Cookie(6, 0.05, "Cookie D"));
	    owner.addItems(new Cookie(7, 0.05, "Cookie E"));

	    owner.addItems(new IceCream(50, 0.08, "IceCream A"));
	    owner.addItems(new IceCream(70, 0.08, "IceCream B"));
	    owner.addItems(new IceCream(90, 0.08, "IceCream C"));
	    owner.addItems(new IceCream(110, 0.08, "IceCream D"));
	    owner.addItems(new IceCream(130, 0.08, "IceCream E"));

	    Customer customer = new Customer();
	    int choice;

	    do {
	        System.out.println("\n--- Dessert Menu ---");
	        for (int i = 0; i < owner.desserts.size(); i++) {
	            DessertItem d = owner.desserts.get(i);
	            System.out.println((i + 1) + ". " + d.name);
	        }
	        System.out.println("0. Checkout");

	        System.out.print("Select item number: ");
	        choice = sc.nextInt();

	        switch (choice) {
	            case 0:
	                break;

	            default:
	                if (choice >= 1 && choice <= owner.desserts.size()) {
	                    System.out.print("Enter quantity: ");
	                    int qty = sc.nextInt();
	                    customer.addItems(owner.desserts.get(choice - 1), qty);
	                } else {
	                    System.out.println("Invalid choice");
	                }
	        }

	    } while (choice != 0);

	    customer.TotalCost();
	    sc.close();
	}

}
