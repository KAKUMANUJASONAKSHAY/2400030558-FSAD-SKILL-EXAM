package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.service.SupplierOrderService;

@RestController
@RequestMapping("/supplierorderapi")
public class SupplierOrderController {
	@Autowired
	private SupplierOrderService service;
	@GetMapping("/")
	private String home() {
		return "Spring boot Rest API project";
	}
	
	@PostMapping("/add")
	public ResponseEntity<String> addsupplierorder(@RequestBody SupplierOrder s) {
		return ResponseEntity.status(201).body(service.addSupplierOrder(s));
	}
	
	@GetMapping("/display")
	public ResponseEntity<List<SupplierOrder>> displayall() {
		return ResponseEntity.status(200).body(service.displaySupplierOrders());
	}

}
