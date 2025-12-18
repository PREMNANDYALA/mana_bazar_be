package com.manaBazar.service;

import com.manaBazar.dto.request.InventoryRequestDto;
import com.manaBazar.entity.Inventory;
import java.util.List;

public interface InventoryService {
    List<Inventory> getAllInventories();

    Inventory getInventoryById(Long id);

    Inventory createInventory(InventoryRequestDto inventoryRequest);

    Inventory updateInventory(InventoryRequestDto inventoryRequest);

    void deleteInventory(Long id);
}
