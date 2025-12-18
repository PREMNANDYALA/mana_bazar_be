package com.manaBazar.serviceImpl;

import com.manaBazar.entity.SellerDetails;
import com.manaBazar.repository.SellerDetailsRepository;
import com.manaBazar.service.SellerDetailsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SellerDetailsServiceImpl implements SellerDetailsService {

    private final SellerDetailsRepository sellerDetailsRepository;

    @Override
    public List<SellerDetails> getAllSellerDetails() {
        return sellerDetailsRepository.findAll();
    }

    @Override
    public SellerDetails getSellerDetailsById(Long id) {
        return sellerDetailsRepository.findById(id).orElse(null);
    }

    @Override
    public SellerDetails createSellerDetails(SellerDetails sellerDetails) {
        return sellerDetailsRepository.save(sellerDetails);
    }

    @Override
    public SellerDetails updateSellerDetails(Long id, SellerDetails sellerDetails) {
        if (sellerDetailsRepository.existsById(id)) {
            sellerDetails.setSellerId(id);
            return sellerDetailsRepository.save(sellerDetails);
        }
        return null;
    }

    @Override
    public void deleteSellerDetails(Long id) {
        sellerDetailsRepository.deleteById(id);
    }
}
