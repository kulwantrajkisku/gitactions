package com.programming;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest
class ApplicationTests {
	@Autowired
	CalculatorService service;

	@Test
	void testCalculator() {
		assertEquals(10, service.add(10, 5));

	}

}
