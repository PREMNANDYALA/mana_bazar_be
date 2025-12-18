package com.manaBazar.service;

import com.manaBazar.dto.request.OrderRequestDto;
import com.manaBazar.entity.Orders;
import java.util.List;

public interface OrdersService {

    List<Orders> getAllOrders();

    Orders getOrdersById(Long id);

    Orders createOrders(OrderRequestDto orderRequest);

    void updateOrdersStatus(OrderRequestDto orderRequest);

    void deleteOrders(Long id);
}
