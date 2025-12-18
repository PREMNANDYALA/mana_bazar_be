package com.manaBazar.service;

import com.manaBazar.entity.PurchaseDetails;
import java.util.List;

public interface PurchaseDetailsService {
    List<PurchaseDetails> getAllPurchaseDetails();

    PurchaseDetails getPurchaseDetailsById(Long id);

    PurchaseDetails createPurchaseDetails(PurchaseDetails purchaseDetails);

    PurchaseDetails updatePurchaseDetails(Long id, PurchaseDetails purchaseDetails);

    void deletePurchaseDetails(Long id);
}
