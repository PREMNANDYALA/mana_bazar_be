package com.manaBazar.service;

import com.manaBazar.entity.SellerDetails;
import java.util.List;

public interface SellerDetailsService {
    List<SellerDetails> getAllSellerDetails();

    SellerDetails getSellerDetailsById(Long id);

    SellerDetails createSellerDetails(SellerDetails sellerDetails);

    SellerDetails updateSellerDetails(Long id, SellerDetails sellerDetails);

    void deleteSellerDetails(Long id);
}
