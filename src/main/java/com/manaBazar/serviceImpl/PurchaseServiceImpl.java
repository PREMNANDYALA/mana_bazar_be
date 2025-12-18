package com.manaBazar.serviceImpl;

import com.manaBazar.entity.Purchase;
import com.manaBazar.repository.PurchaseRepository;
import com.manaBazar.service.PurchaseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseServiceImpl implements PurchaseService {

    private final PurchaseRepository purchaseRepository;

    @Override
    public List<Purchase> getAllPurchases() {
        return purchaseRepository.findAll();
    }

    @Override
    public Purchase getPurchaseById(Long id) {
        return purchaseRepository.findById(id).orElse(null);
    }

    @Override
    public Purchase createPurchase(Purchase purchase) {
        return purchaseRepository.save(purchase);
    }

    @Override
    public Purchase updatePurchase(Long id, Purchase purchase) {
        if (purchaseRepository.existsById(id)) {
            purchase.setPurchaseId(id);
            return purchaseRepository.save(purchase);
        }
        return null;
    }

    @Override
    public void deletePurchase(Long id) {
        purchaseRepository.deleteById(id);
    }
}
