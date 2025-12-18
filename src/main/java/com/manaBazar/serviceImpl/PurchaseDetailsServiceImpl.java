package com.manaBazar.serviceImpl;

import com.manaBazar.entity.PurchaseDetails;
import com.manaBazar.repository.PurchaseDetailsRepository;
import com.manaBazar.service.PurchaseDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PurchaseDetailsServiceImpl implements PurchaseDetailsService {

    private final PurchaseDetailsRepository purchaseDetailsRepository;

    @Override
    public List<PurchaseDetails> getAllPurchaseDetails() {
        return purchaseDetailsRepository.findAll();
    }

    @Override
    public PurchaseDetails getPurchaseDetailsById(Long id) {
        return purchaseDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public PurchaseDetails createPurchaseDetails(PurchaseDetails purchaseDetails) {
        return purchaseDetailsRepository.save(purchaseDetails);
    }

    @Override
    public PurchaseDetails updatePurchaseDetails(Long id, PurchaseDetails purchaseDetails) {
        if (purchaseDetailsRepository.existsById(id)) {
            return purchaseDetailsRepository.save(purchaseDetails);
        }
        return null;
    }

    @Override
    public void deletePurchaseDetails(Long id) {
        purchaseDetailsRepository.deleteById(id);
    }
}
