package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.InventoryItemRequestDto;
import com.manaBazar.entity.Inventory;
import com.manaBazar.entity.InventoryItem;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.InventoryItemRepository;
import com.manaBazar.service.InventoryItemService;
import com.manaBazar.service.InventoryService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class InventoryItemServiceImpl implements InventoryItemService {

    private final InventoryItemRepository inventoryItemRepository;

    private final InventoryService inventoryService;

    @Override
    public InventoryItem createInventoryItem(InventoryItemRequestDto inventoryItemRequest) {

        log.info("Creating inventory item: {}", inventoryItemRequest);

        Inventory inventory = inventoryService.getInventoryById(inventoryItemRequest.getInventoryId());

        InventoryItem inventoryItem = new InventoryItem();

        BeanUtils.copyProperties(inventoryItemRequest, inventoryItem);

        inventoryItem.setInventory(inventory);

        return inventoryItemRepository.save(inventoryItem);
    }

    @Override
    public InventoryItem updateInventoryItem(InventoryItemRequestDto inventoryItemRequest) {

        log.info("Updating inventory item: {}", inventoryItemRequest);

        InventoryItem existingInventoryItem = getInventoryItemById(inventoryItemRequest.getInventoryItemId());

        BeanUtils.copyProperties(inventoryItemRequest, existingInventoryItem);

        if (existingInventoryItem.getInventory().getInventoryId() != inventoryItemRequest.getInventoryId()) {
            Inventory inventory = inventoryService.getInventoryById(inventoryItemRequest.getInventoryId());
            existingInventoryItem.setInventory(inventory);
        }

        return inventoryItemRepository.save(existingInventoryItem);
    }

    @Override
    public InventoryItem getInventoryItemById(Long inventoryItemId) {

        log.info("Fetching inventory item by id: {}", inventoryItemId);

        return inventoryItemRepository.findById(inventoryItemId)
                .orElseThrow(() -> new EntityNotFoundException("Inventory item not found with id: " + inventoryItemId));
    }

    @Override
    public List<InventoryItem> getAllInventoryItems() {

        log.info("Fetching all inventory items");

        return inventoryItemRepository.findAll();
    }

    @Override
    public String deleteInventoryItem(Long inventoryItemId) {

        log.info("Deleting inventory item by id: {}", inventoryItemId);

        InventoryItem inventoryItem = getInventoryItemById(inventoryItemId);

        inventoryItemRepository.delete(inventoryItem);

        return "Inventory item deleted successfully";
    }
}
