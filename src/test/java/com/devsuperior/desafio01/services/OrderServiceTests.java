package com.devsuperior.desafio01.services;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.devsuperior.desafio01.entities.Order;

@SpringBootTest
class OrderServiceTests {

	@Autowired
	private OrderService orderService;

	@Autowired
	private ShippingService shippingService;

	@Test
	void totalShouldMatchChallengeExamples() {
		assertEquals(132.0, orderService.total(new Order(1034, 150.0, 20.0)), 0.001);
		assertEquals(720.0, orderService.total(new Order(2282, 800.0, 10.0)), 0.001);
		assertEquals(115.9, orderService.total(new Order(1309, 95.90, 0.0)), 0.001);
	}

	@Test
	void shipmentShouldRespectRangeLimits() {
		assertEquals(20.0, shippingService.shipment(new Order(1, 99.99, 0.0)));
		assertEquals(12.0, shippingService.shipment(new Order(2, 100.0, 0.0)));
		assertEquals(12.0, shippingService.shipment(new Order(3, 199.99, 0.0)));
		assertEquals(0.0, shippingService.shipment(new Order(4, 200.0, 0.0)));
	}
}
