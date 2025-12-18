package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.InventoryItemRequestDto;
import com.manaBazar.dto.request.InventoryRequestDto;
import com.manaBazar.entity.Inventory;
import com.manaBazar.entity.InventoryItem;
import com.manaBazar.entity.Products;
import com.manaBazar.repository.InventoryRepository;
import com.manaBazar.service.InventoryService;
import com.manaBazar.service.ProductsService;

import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class InventoryServiceImpl implements InventoryService {

    private final InventoryRepository inventoryRepository;

    private final ProductsService productService;

    @Override
    public List<Inventory> getAllInventories() {

        log.info("Fetching all inventories");

        return inventoryRepository.findAll();
    }

    @Override
    public Inventory getInventoryById(Long id) {

        log.info("Fetching inventory by ID: " + id);

        return inventoryRepository.findById(id).orElseThrow(() -> {
            log.error("Inventory not found with ID: " + id);
            throw new RuntimeException("Inventory not found");
        });
    }

    @Override
    public Inventory createInventory(InventoryRequestDto inventoryRequest) {

        log.info("Creating inventory : " + inventoryRequest);

        Products product = productService.getProductById(inventoryRequest.getProductId());

        Inventory inventory = new Inventory();

        BeanUtils.copyProperties(inventoryRequest, inventory);

        inventory.setProduct(product);

        if (inventoryRequest.getInventoryItems() != null) {
            List<InventoryItem> items = getInventoryItems(inventoryRequest.getInventoryItems());
            inventory.setInventoryItems(items);
        }
        return inventoryRepository.save(inventory);
    }

    private List<InventoryItem> getInventoryItems(List<InventoryItemRequestDto> inventoryItems) {
        return inventoryItems.stream()
                .map(inventoryItem -> {
                    InventoryItem item = new InventoryItem();
                    BeanUtils.copyProperties(inventoryItem, item);
                    return item;
                }).toList();
    }

    @Override
    public Inventory updateInventory(InventoryRequestDto inventoryRequest) {

        if (inventoryRequest.getInventoryId() == null) {

            log.error("Inventory ID is empty");

            throw new RuntimeException("Inventory ID is required");
        }

        log.info("Updating inventory with id: " + inventoryRequest.getInventoryId());

        Inventory inventory = getInventoryById(inventoryRequest.getInventoryId());

        BeanUtils.copyProperties(inventoryRequest, inventory);

        return inventoryRepository.save(inventory);
    }

    @Override
    public void deleteInventory(Long id) {

        log.info("Deleting inventory with id: " + id);

        inventoryRepository.deleteById(id);
    }
}
