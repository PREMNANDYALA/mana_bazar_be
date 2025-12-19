package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.DeliveryPartnerRequestDto;
import com.manaBazar.entity.DeliveryPartner;
import com.manaBazar.entity.User;
import com.manaBazar.enums.Role;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.DeliveryPartnerRepository;
import com.manaBazar.service.DeliveryPartnerService;
import com.manaBazar.service.UserService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class DeliveryPartnerServiceImpl implements DeliveryPartnerService {

    private final DeliveryPartnerRepository deliveryPartnerRepository;

    private final UserService userService;

    @Override
    public List<DeliveryPartner> getAllDeliveryPartners() {

        log.info("Fetching all delivery partners");

        return deliveryPartnerRepository.findAll();
    }

    @Override
    public DeliveryPartner getDeliveryPartnerById(Integer id) {

        log.info("Fetching delivery partner with id: {}", id);

        return deliveryPartnerRepository.findById(id).orElseThrow(() -> {
            log.error("Delivery partner not found with id: {}", id);
            return new EntityNotFoundException("Delivery partner not found with id: " + id);
        });
    }

    @Override
    @Transactional
    public DeliveryPartner createDeliveryPartner(DeliveryPartnerRequestDto deliveryPartnerRequest) {

        log.info("Creating delivery partner");

        User user = userService.registerUser(deliveryPartnerRequest.getDeliveryPartnerName(),
                deliveryPartnerRequest.getDeliveryPartnerMobileNumber(),
                deliveryPartnerRequest.getDeliveryPartnerEmail(),
                deliveryPartnerRequest.getDeliveryPartnerPassword(), Role.DELIVERY_PARTNER);

        DeliveryPartner deliveryPartner = new DeliveryPartner();

        BeanUtils.copyProperties(deliveryPartnerRequest, deliveryPartner);

        deliveryPartner.setUser(user);

        return deliveryPartnerRepository.save(deliveryPartner);
    }

    @Override
    public DeliveryPartner updateDeliveryPartner(DeliveryPartnerRequestDto deliveryPartnerRequest) {

        log.info("Updating delivery partner with id: {}", deliveryPartnerRequest.getDeliveryPartnerId());

        DeliveryPartner existingDeliveryPartner = getDeliveryPartnerById(deliveryPartnerRequest.getDeliveryPartnerId());

        BeanUtils.copyProperties(deliveryPartnerRequest, existingDeliveryPartner);

        return deliveryPartnerRepository.save(existingDeliveryPartner);
    }

    @Override
    public void deleteDeliveryPartner(Integer id) {

        log.info("Deleting delivery partner with id: {}", id);

        deliveryPartnerRepository.deleteById(id);
    }
}
