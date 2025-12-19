package com.manaBazar.serviceImpl;

import com.manaBazar.dto.request.StoreRequestDto;
import com.manaBazar.entity.Stores;
import com.manaBazar.exceptions.EntityNotFoundException;
import com.manaBazar.repository.StoresRepository;
import com.manaBazar.service.StoresService;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.List;

@Log4j2
@Service
@RequiredArgsConstructor
public class StoresServiceImpl implements StoresService {

    private final StoresRepository storesRepository;

    @Override
    public List<Stores> getAllStores() {
        log.info("Fetching all stores");
        return storesRepository.findAll();
    }

    @Override
    public Stores getStoresById(Integer id) {

        if (id == null) {
            log.warn("Store id is null");
            throw new EntityNotFoundException("Store id is required");
        }

        log.info("Fetching store with id: {}", id);
        return storesRepository.findById(id).orElseThrow(() -> {
            log.warn("Store not found with id: {}", id);
            throw new EntityNotFoundException("Store not found");
        });
    }

    @Override
    public Stores createStores(StoreRequestDto storeRequest) {

        log.info("Creating store: {}", storeRequest);

        Stores store = new Stores();

        BeanUtils.copyProperties(storeRequest, store);

        return storesRepository.save(store);
    }

    @Override
    public Stores updateStores(StoreRequestDto storeRequest) {

        Stores existingStore = getStoresById(storeRequest.getStoreId());

        log.info("Updating store with id: {}", storeRequest.getStoreId());

        BeanUtils.copyProperties(storeRequest, existingStore);

        return storesRepository.save(existingStore);
    }

    @Override
    public void deleteStores(Integer id) {

        if (id == null) {
            log.warn("Store id is null");
            throw new EntityNotFoundException("Store id is required");
        }

        log.info("Deleting store with id: {}", id);
        storesRepository.deleteById(id);
    }
}
