package com.alpha.ABCLogistics.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.ABCLogistics.Dto.OrderDto;
import com.alpha.ABCLogistics.Dto.ResponseStructure;
import com.alpha.ABCLogistics.Entity.Order;
import com.alpha.ABCLogistics.Service.OrderService;

@RestController
@RequestMapping("/user")
public class UserController {
	@Autowired
	OrderService orderservice;
	
	@PostMapping("/placeuserOrder")
	public ResponseEntity<ResponseStructure<Order>> placeUserOrder(@RequestBody OrderDto orderdto) {
		return orderservice.placeUserOrder(orderdto);
	}
	
	@PostMapping("/cancelOrder/{orderid}")
	public ResponseEntity<ResponseStructure<Order>> cancelOrder(@PathVariable int orderid) {
		return orderservice.cancelOrder(orderid);
	}
	

}
