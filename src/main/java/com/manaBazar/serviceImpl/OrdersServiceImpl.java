package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.OrderItemRequestDto;
import com.manaBazar.dto.request.OrderRequestDto;
import com.manaBazar.entity.Customer;
import com.manaBazar.entity.CustomerAddress;
import com.manaBazar.entity.InventoryItem;
import com.manaBazar.entity.OrderItem;
import com.manaBazar.entity.Orders;
import com.manaBazar.enums.Status;
import com.manaBazar.exceptions.BadRequestException;
import com.manaBazar.repository.OrdersRepository;
import com.manaBazar.service.CustomerAddressService;
import com.manaBazar.service.CustomerService;
import com.manaBazar.service.InventoryItemService;
import com.manaBazar.service.OrdersService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class OrdersServiceImpl implements OrdersService {

    private final OrdersRepository ordersRepository;

    private final CustomerService customerService;

    private final CustomerAddressService customerAddressService;

    private final InventoryItemService inventoryItemService;

    @Override
    public List<Orders> getAllOrders() {
        log.info("Fetching all orders");
        return ordersRepository.findAll();
    }

    @Override
    public Orders getOrdersById(Long id) {
        log.info("Fetching order by id: {}", id);
        return ordersRepository.findById(id).orElseThrow(() -> new BadRequestException("Order not found"));
    }

    @Override
    public Orders createOrders(OrderRequestDto orderRequest) {

        log.info("Creating order: {}", orderRequest);

        Orders orders = new Orders();

        Customer customer = customerService.getCustomerById(orderRequest.getCustomerId());

        CustomerAddress customerAddress = customerAddressService
                .getCustomerAddressById(orderRequest.getCustomerAddressId());

        orders.setCustomer(customer);

        orders.setCustomerAddress(customerAddress);

        List<OrderItem> orderItem = createOrderItem(orderRequest.getOrderItems());

        orders.setOrderItems(orderItem);

        orders.setTotalAmount(orderItem.stream().mapToDouble(OrderItem::getSubTotal).sum());

        orders.setOrderStatus(Status.PENDING);

        orders.setOrderDate(LocalDateTime.now());

        return ordersRepository.save(orders);
    }

    private List<OrderItem> createOrderItem(List<OrderItemRequestDto> orderItemRequestDto) {

        List<OrderItem> orderItems = new ArrayList<>();

        for (OrderItemRequestDto orderItemRequest : orderItemRequestDto) {

            OrderItem orderItem = new OrderItem();

            InventoryItem inventoryItem = inventoryItemService
                    .getInventoryItemById(orderItemRequest.getInventoryItemId());

            if (inventoryItem.getQuantity() < orderItemRequest.getQuantity()) {
                log.warn("Inventory item {} is not available",
                        inventoryItem.getInventory().getProduct().getProductName());
                throw new BadRequestException(
                        inventoryItem.getInventory().getProduct().getProductName()
                                + " is not available,please order less quantity");
            }

            orderItem.setInventoryItem(inventoryItem);

            orderItem.setPricePerUnit(inventoryItem.getPrice());

            orderItem.setSubTotal(orderItemRequest.getQuantity() * inventoryItem.getPrice());

            orderItem.setQuantity(orderItemRequest.getQuantity());

            orderItems.add(orderItem);
        }

        return orderItems;
    }

    @Override
    public void updateOrdersStatus(OrderRequestDto orderRequest) {

        log.info("Updating order by id: {}", orderRequest.getOrderId());

        Orders existingOrder = getOrdersById(orderRequest.getOrderId());

        existingOrder.setOrderStatus(orderRequest.getOrderStatus());

        ordersRepository.save(existingOrder);
    }

    @Override
    public void deleteOrders(Long id) {
        log.info("Deleting order by id: {}", id);
        ordersRepository.deleteById(id);
    }
}
