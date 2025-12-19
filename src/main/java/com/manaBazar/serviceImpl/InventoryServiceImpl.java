package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.InventoryRequestDto;
import com.manaBazar.dto.response.InventoryItemResponseDto;
import com.manaBazar.dto.response.ProductInventoryResponseDto;
import com.manaBazar.dto.response.StoreInventoryResponseDto;
import com.manaBazar.entity.Inventory;
import com.manaBazar.entity.InventoryItem;
import com.manaBazar.entity.Products;
import com.manaBazar.entity.Stores;
import com.manaBazar.exceptions.BadRequestException;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.exceptions.ResourceNotFoundException;
import com.manaBazar.repository.InventoryRepository;
import com.manaBazar.service.InventoryService;
import com.manaBazar.service.ProductsService;
import com.manaBazar.service.StoresService;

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

    private final StoresService storeService;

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
    public void createInventory(InventoryRequestDto inventoryRequest) {

        log.info("Creating inventory : " + inventoryRequest);

        Products product = productService.getProductById(inventoryRequest.getProductId());

        Stores store = storeService.getStoresById(inventoryRequest.getStoreId());

        Inventory inventory = new Inventory();

        BeanUtils.copyProperties(inventoryRequest, inventory);

        inventory.setProduct(product);

        inventory.setStore(store);

        if (inventoryRequest.getInventoryItems() != null) {
            List<InventoryItem> items = inventoryRequest.getInventoryItems()
                    .stream()
                    .map(dto -> {
                        InventoryItem item = new InventoryItem();

                        BeanUtils.copyProperties(dto, item);

                        item.setInventory(inventory);

                        return item;
                    })
                    .toList();

            inventory.setInventoryItems(items);
        }
        inventoryRepository.save(inventory);
    }

    @Override
    public Inventory updateInventory(InventoryRequestDto inventoryRequest) {

        if (inventoryRequest.getInventoryId() == null) {

            log.error("Inventory ID is empty");

            throw new EntityNotFoundException("Inventory ID is required");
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

    @Override
    public StoreInventoryResponseDto getInventoryByStoreId(Integer storeId) {

        if (storeId == null) {
            log.error("Store ID is null");
            throw new BadRequestException("Store ID is required");
        }

        log.info("Fetching inventory by store ID: {}", storeId);

        List<Inventory> storeInventories = inventoryRepository.getInventoryByStoreId(storeId);

        if (storeInventories.isEmpty()) {
            throw new ResourceNotFoundException("No inventory found for store");
        }

        return convertToStoreInventoryResponseDto(storeInventories);
    }

    private StoreInventoryResponseDto convertToStoreInventoryResponseDto(List<Inventory> inventories) {

        Stores store = inventories.get(0).getStore();

        List<ProductInventoryResponseDto> productInventory = inventories.stream().map(inventory -> {

            List<InventoryItemResponseDto> inventoryItems = inventory.getInventoryItems()
                    .stream().map(item -> new InventoryItemResponseDto(
                            item.getInventoryItemId(),
                            item.getUnitType(),
                            item.getQuantity(),
                            item.getPrice(),
                            item.getMinQuantity(),
                            item.getMaxQuantity(),
                            item.isEnabled()))
                    .toList();

            return new ProductInventoryResponseDto(
                    inventory.getInventoryId(),
                    inventory.getProduct().getProductId(),
                    inventory.getProduct().getProductName(),
                    inventory.isAvailable(),
                    inventoryItems);
        }).toList();

        return new StoreInventoryResponseDto(store.getStoreId(), store.getStoreName(), productInventory);
    }

}
