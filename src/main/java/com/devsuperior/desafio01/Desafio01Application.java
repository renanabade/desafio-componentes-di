package com.devsuperior.desafio01;

import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.devsuperior.desafio01.entities.Order;
import com.devsuperior.desafio01.services.OrderService;

@SpringBootApplication
public class Desafio01Application implements CommandLineRunner {

	@Autowired
	private OrderService orderService;

	public static void main(String[] args) {
		SpringApplication.run(Desafio01Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		showOrder(new Order(1034, 150.0, 20.0));
		showOrder(new Order(2282, 800.0, 10.0));
		showOrder(new Order(1309, 95.90, 0.0));
	}

	private void showOrder(Order order) {
		System.out.println("Pedido código " + order.getCode());
		System.out.printf(Locale.US, "Valor total: R$ %.2f%n", orderService.total(order));
	}
}
