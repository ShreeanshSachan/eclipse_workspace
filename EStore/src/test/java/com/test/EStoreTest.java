package com.test;

import com.exception.InvalidOnlineOrderException;
import com.model.OnlineOrder;
import com.util.EStore;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

public class EStoreTest {
	private static EStore bObj;

	@BeforeAll
	public static void setUp() throws Exception {
		bObj = new EStore();
		
		// Create few objects for OnlineOrder class
		OnlineOrder order1 = new OnlineOrder(101, "John Doe", "Laptop", "Electronics", 1, "Home", 50000.0);
		OnlineOrder order2 = new OnlineOrder(102, "Jane Smith", "Smartphone", "Mobiles", 2, "Office", 30000.0);
		OnlineOrder order3 = new OnlineOrder(103, "Alice Brown", "T-Shirt", "Fashion", 3, "Home", 1500.0);
		
		List<OnlineOrder> list = new ArrayList<>();
		list.add(order1);
		list.add(order2);
		list.add(order3);
		
		// Set that list to the onlineOrderList using the setOnlineOrderList method
		bObj.setOnlineOrderList(list);
	}

	@Test
	public void test11ValidateItemTypeWhenElectronics() throws InvalidOnlineOrderException {
		assertTrue(bObj.validateItemType("Electronics"));
	}
	
	@Test
	public void test12ValidateItemTypeWhenMobiles() throws InvalidOnlineOrderException {
		assertTrue(bObj.validateItemType("Mobiles"));
	}
	
	@Test
	public void test13ValidateItemTypeWhenEssentials() throws InvalidOnlineOrderException {
		assertTrue(bObj.validateItemType("Essentials"));
	}

	@Test
	public void test14ValidateItemTypeWhenFashion() throws InvalidOnlineOrderException {
		assertTrue(bObj.validateItemType("Fashion"));
	}
	
	@Test
	public void test15ValidateItemTypeWhenInvalid() {
		assertThrows(InvalidOnlineOrderException.class, () -> {
			bObj.validateItemType("Grocery");
		});
	}
	
	@Test
	public void test16ViewOnlineOrdersByOrderIdWhenValid() throws InvalidOnlineOrderException {
		OnlineOrder result = bObj.viewOnlineOrdersByOrderId(101);
		assertNotNull(result);
		assertEquals(101, result.getOrderId());
		assertEquals("John Doe", result.getCustomerName());
	}

	@Test
	public void test17ViewOnlineOrdersByOrderIdWhenInvalid() {
		assertThrows(InvalidOnlineOrderException.class, () -> {
			bObj.viewOnlineOrdersByOrderId(999);
		});
	}
}