package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.SupplierOrder;
import com.klef.fsad.exam.repository.SupplierOrderRepository;

@Service
public class SupplierOrderServiceImpl implements SupplierOrderService{
	@Autowired
	private SupplierOrderRepository repo;

	@Override
	public String addSupplierOrder(SupplierOrder suporder) {
		repo.save(suporder);
		return "Supplier Order Added";
	}

	@Override
	public List<SupplierOrder> displaySupplierOrders() {
		return repo.findAll();
	}

}
