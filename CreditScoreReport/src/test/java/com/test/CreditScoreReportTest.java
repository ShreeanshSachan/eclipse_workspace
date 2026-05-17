package com.test;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import com.exception.InvalidConsumerException;
import com.model.Consumer;
import com.util.CreditScoreReport;

public class CreditScoreReportTest
{
	private static CreditScoreReport csrObj;
	
	@BeforeAll
	public static void setUp() throws Exception 
	{
		csrObj = new CreditScoreReport();
		
		// Creating sample consumers for testing
		List<Consumer> list = new ArrayList<>();
		list.add(new Consumer("C101", "John", "1990-01-01", "123456789", 5000.0, 850)); // Excellent
		list.add(new Consumer("C102", "Jane", "1992-05-15", "987654321", 6000.0, 700)); // Good
		list.add(new Consumer("C103", "Bob", "1985-08-20", "456789123", 4000.0, 550));  // Fair
		list.add(new Consumer("C104", "Alice", "1995-12-10", "321654987", 3000.0, 400)); // Poor
		
		// Set the consumerList using the utility method
		csrObj.setConsumerList(list);
	}
	
	@Test
	public void test11TotalConsumerCountForEachCreditScoreRange() throws InvalidConsumerException
	{
		Map<Integer, Integer> resultMap = csrObj.totalConsumerCountForEachCreditScoreRange();
		
		// Based on our setup, we expect certain counts or entries in the map
		assertNotNull(resultMap, "Map should not be null");
		assertFalse(resultMap.isEmpty(), "Map should contain data");
	}

	@Test
	public void test12TotalConsumerCountForEachCreditScoreRangeForEmptyList()
	{
		// Temporarily clear list to test exception
		csrObj.setConsumerList(new ArrayList<Consumer>());
		
		assertThrows(InvalidConsumerException.class, () -> {
			csrObj.totalConsumerCountForEachCreditScoreRange();
		});
		
		// Reset list for other tests (Note: @BeforeAll only runs once)
		try { setUp(); } catch (Exception e) {}
	}

	@Test
	public void test13ViewConsumerReportBasedOnCreditScoreWhenExcellent() throws InvalidConsumerException
	{
		assertEquals("EXCELLENT", csrObj.viewConsumerReportBasedOnCreditScore(850));
		assertEquals("EXCELLENT", csrObj.viewConsumerReportBasedOnCreditScore(800));
		assertEquals("EXCELLENT", csrObj.viewConsumerReportBasedOnCreditScore(900));
	}

	@Test
	public void test14ViewConsumerReportBasedOnCreditScoreWhenGood() throws InvalidConsumerException
	{
		assertEquals("GOOD", csrObj.viewConsumerReportBasedOnCreditScore(700));
		assertEquals("GOOD", csrObj.viewConsumerReportBasedOnCreditScore(600));
		assertEquals("GOOD", csrObj.viewConsumerReportBasedOnCreditScore(799));
	}

	@Test
	public void test15ViewConsumerReportBasedOnCreditScoreWhenFair() throws InvalidConsumerException
	{
		assertEquals("FAIR", csrObj.viewConsumerReportBasedOnCreditScore(550));
		assertEquals("FAIR", csrObj.viewConsumerReportBasedOnCreditScore(500));
		assertEquals("FAIR", csrObj.viewConsumerReportBasedOnCreditScore(599));
	}

	@Test
	public void test16ViewConsumerReportBasedOnCreditScoreWhenPoor() throws InvalidConsumerException
	{
		assertEquals("POOR", csrObj.viewConsumerReportBasedOnCreditScore(400));
		assertEquals("POOR", csrObj.viewConsumerReportBasedOnCreditScore(300));
		assertEquals("POOR", csrObj.viewConsumerReportBasedOnCreditScore(499));
	}

	@Test
	public void test17ViewConsumerReportBasedOnCreditScoreForEmptyList()
	{
		// Test for invalid credit score outside 300-900 range
		assertThrows(InvalidConsumerException.class, () -> {
			csrObj.viewConsumerReportBasedOnCreditScore(200);
		});
		
		assertThrows(InvalidConsumerException.class, () -> {
			csrObj.viewConsumerReportBasedOnCreditScore(950);
		});
	}
}