package com.manaBazar.service;

import com.manaBazar.dto.request.DeliveryPartnerRequestDto;
import com.manaBazar.entity.DeliveryPartner;
import java.util.List;

public interface DeliveryPartnerService {

    List<DeliveryPartner> getAllDeliveryPartners();

    DeliveryPartner getDeliveryPartnerById(Integer id);

    DeliveryPartner createDeliveryPartner(DeliveryPartnerRequestDto deliveryPartnerRequest);

    DeliveryPartner updateDeliveryPartner(DeliveryPartnerRequestDto deliveryPartnerRequest);

    void deleteDeliveryPartner(Integer id);
}
