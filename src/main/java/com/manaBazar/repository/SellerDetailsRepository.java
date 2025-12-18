package com.manaBazar.repository;

import com.manaBazar.entity.SellerDetails;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SellerDetailsRepository extends JpaRepository<SellerDetails, Long> {
}
