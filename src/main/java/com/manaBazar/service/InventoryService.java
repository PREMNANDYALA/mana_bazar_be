package com.manaBazar.service;

import com.manaBazar.dto.request.InventoryRequestDto;
import com.manaBazar.dto.response.StoreInventoryResponseDto;
import com.manaBazar.entity.Inventory;

import java.util.List;

public interface InventoryService {

    List<Inventory> getAllInventories();

    Inventory getInventoryById(Long id);

    void createInventory(InventoryRequestDto inventoryRequest);

    Inventory updateInventory(InventoryRequestDto inventoryRequest);

    void deleteInventory(Long id);

    StoreInventoryResponseDto getInventoryByStoreId(Integer storeId);

}
