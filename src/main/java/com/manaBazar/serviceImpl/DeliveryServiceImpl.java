package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.DeliveryRequestDto;
import com.manaBazar.entity.CustomerAddress;
import com.manaBazar.entity.Delivery;
import com.manaBazar.entity.DeliveryPartner;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.DeliveryRepository;
import com.manaBazar.service.CustomerAddressService;
import com.manaBazar.service.DeliveryPartnerService;
import com.manaBazar.service.DeliveryService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;

    private final DeliveryPartnerService deliveryPartnerService;

    private final CustomerAddressService customerAddressService;

    @Override
    public List<Delivery> getAllDeliveries() {

        log.info("Fetching all deliveries");

        return deliveryRepository.findAll();
    }

    @Override
    public Delivery getDeliveryById(Long id) {

        log.info("Fetching delivery with id: {}", id);

        return deliveryRepository.findById(id).orElseThrow(() -> {
            log.error("Delivery not found with id: {}", id);
            return new EntityNotFoundException("Delivery not found with id: " + id);
        });
    }

    @Override
    public Delivery createDelivery(Delivery delivery) {

        log.info("Creating delivery");

        return deliveryRepository.save(delivery);
    }

    @Override
    public Delivery updateDelivery(DeliveryRequestDto deliveryRequest) {

        log.info("Updating delivery with id: {}", deliveryRequest.getDeliveryId());

        Delivery existingDelivery = getDeliveryById(deliveryRequest.getDeliveryId());

        DeliveryPartner deliveryPartner = deliveryPartnerService
                .getDeliveryPartnerById(deliveryRequest.getDeliveryPartnerId());

        CustomerAddress customerAddress = customerAddressService
                .getCustomerAddressById(deliveryRequest.getCustomerAddressId());

        existingDelivery.setDeliveryPartner(deliveryPartner);

        existingDelivery.setCustomerAddress(customerAddress);

        existingDelivery.setDeliveryStatus(deliveryRequest.getDeliveryStatus());

        return deliveryRepository.save(existingDelivery);
    }

    @Override
    public void deleteDelivery(Long id) {
        deliveryRepository.deleteById(id);
    }
}
