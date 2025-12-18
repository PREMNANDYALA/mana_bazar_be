package com.manaBazar.service;

import com.manaBazar.dto.request.InventoryItemRequestDto;
import com.manaBazar.entity.InventoryItem;
import java.util.List;

public interface InventoryItemService {

    InventoryItem createInventoryItem(InventoryItemRequestDto inventoryItemRequestDto);

    InventoryItem updateInventoryItem(InventoryItemRequestDto inventoryItemRequestDto);

    InventoryItem getInventoryItemById(Long inventoryItemId);

    List<InventoryItem> getAllInventoryItems();

    String deleteInventoryItem(Long inventoryItemId);
}
