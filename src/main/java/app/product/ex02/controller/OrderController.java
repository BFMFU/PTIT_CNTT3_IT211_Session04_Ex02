package app.product.ex02.controller;

import app.product.ex02.model.entity.Order;
import app.product.ex02.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/orders")
public class OrderController {
	private final List<Order> orders = new ArrayList<>();
	@Autowired
	private OrderRepository or;

	@PostMapping("/add")
	public ResponseEntity<Order> addOrder(@RequestBody Order order) {
		or.save(order);
		return ResponseEntity.ok(order);
	}
}
