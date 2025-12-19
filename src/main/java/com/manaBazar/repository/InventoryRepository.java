package com.manaBazar.repository;

import com.manaBazar.entity.Inventory;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {

    @Query("SELECT i FROM Inventory i JOIN i.store s WHERE s.storeId = :storeId")
    List<Inventory> getInventoryByStoreId(Integer storeId);

}
