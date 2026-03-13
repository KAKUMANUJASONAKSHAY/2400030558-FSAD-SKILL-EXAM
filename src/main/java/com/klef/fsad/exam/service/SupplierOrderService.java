package com.klef.fsad.exam.service;

import java.util.List;



import com.klef.fsad.exam.model.SupplierOrder;


public interface SupplierOrderService {
	public String addSupplierOrder(SupplierOrder suporder);
	public List<SupplierOrder> displaySupplierOrders();

}
