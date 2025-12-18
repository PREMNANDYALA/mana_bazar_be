package com.manaBazar.service;

import com.manaBazar.dto.request.DeliveryRequestDto;
import com.manaBazar.entity.Delivery;
import java.util.List;

public interface DeliveryService {

    List<Delivery> getAllDeliveries();

    Delivery getDeliveryById(Long id);

    Delivery createDelivery(Delivery delivery);

    Delivery updateDelivery(DeliveryRequestDto deliveryRequest);

    void deleteDelivery(Long id);
}
