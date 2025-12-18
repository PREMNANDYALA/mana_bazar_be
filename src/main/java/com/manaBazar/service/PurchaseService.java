package com.manaBazar.service;

import com.manaBazar.entity.Purchase;
import java.util.List;

public interface PurchaseService {
    List<Purchase> getAllPurchases();

    Purchase getPurchaseById(Long id);

    Purchase createPurchase(Purchase purchase);

    Purchase updatePurchase(Long id, Purchase purchase);

    void deletePurchase(Long id);
}
