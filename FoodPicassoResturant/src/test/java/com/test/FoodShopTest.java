package com.test;

import com.model.FoodOrder;
import com.exception.InvalidFoodOrderException;
import com.util.FoodShop;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FoodShopTest {
	
	private static FoodShop bObj;

	@BeforeAll
	public static void setUp() throws Exception {
		bObj = new FoodShop();
		
		// Create few objects for FoodOrder class and add to a list
		List<FoodOrder> orderList = new ArrayList<>();
		orderList.add(new FoodOrder(1, "John", "Paneer Tikka", "Veg", 2, "NormalDelivery", 300.0));
		orderList.add(new FoodOrder(2, "Jane", "Chicken Burger", "NonVeg", 1, "FastDelivery", 250.0));
		orderList.add(new FoodOrder(3, "Alice", "Veg Pizza", "Veg", 1, "FastDelivery", 450.0));
		
		// Set that list to the foodOrderList using the setFoodOrderList method
		bObj.setFoodOrderList(orderList);
	}
	
	@Test
	public void test11ViewFoodOrdersByFoodType() throws InvalidFoodOrderException {
		List<FoodOrder> vegOrders = bObj.viewFoodOrdersByFoodType("Veg");
		
		// Verify the list is not null and contains correct number of "Veg" items
		assertNotNull(vegOrders);
		assertEquals(2, vegOrders.size());
		assertTrue(vegOrders.stream().allMatch(order -> order.getFoodType().equalsIgnoreCase("Veg")));
	}
	
	@Test
	public void test12ViewFoodOrdersByFoodTypeWise() throws InvalidFoodOrderException {
		Map<String, List<FoodOrder>> typeWiseMap = bObj.viewFoodOrdersByFoodTypeWise();
		
		// Verify map structure and keys
		assertNotNull(typeWiseMap);
		assertTrue(typeWiseMap.containsKey("Veg"));
		assertTrue(typeWiseMap.containsKey("NonVeg"));
		assertEquals(2, typeWiseMap.get("Veg").size());
		assertEquals(1, typeWiseMap.get("NonVeg").size());
	}
	
	@Test
	public void test13ViewFoodOrdersByFoodTypeForEmptyList() {
		// Set list to empty to test exception
		bObj.setFoodOrderList(new ArrayList<>());
		
		assertThrows(InvalidFoodOrderException.class, () -> {
			bObj.viewFoodOrdersByFoodType("Veg");
		});
		
		// Reset data for other tests if needed (though @Test order isn't guaranteed)
		try { setUp(); } catch (Exception e) {}
	}
	
	@Test
	public void test14ViewFoodOrdersByFoodTypeWiseForEmptyList() {
		// Set list to empty to test exception
		bObj.setFoodOrderList(new ArrayList<>());
		
		assertThrows(InvalidFoodOrderException.class, () -> {
			bObj.viewFoodOrdersByFoodTypeWise();
		});
		
		// Reset data
		try { setUp(); } catch (Exception e) {}
	}
}