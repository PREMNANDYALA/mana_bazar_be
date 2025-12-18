package com.manaBazar.serviceImpl;

import com.manaBazar.entity.Stores;
import com.manaBazar.repository.StoresRepository;
import com.manaBazar.service.StoresService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StoresServiceImpl implements StoresService {

    private final StoresRepository storesRepository;

    @Override
    public List<Stores> getAllStores() {
        return storesRepository.findAll();
    }

    @Override
    public Stores getStoresById(Integer id) {
        return storesRepository.findById(id).orElse(null);
    }

    @Override
    public Stores createStores(Stores stores) {
        return storesRepository.save(stores);
    }

    @Override
    public Stores updateStores(Integer id, Stores stores) {
        if (storesRepository.existsById(id)) {
            stores.setStoreId(id);
            return storesRepository.save(stores);
        }
        return null;
    }

    @Override
    public void deleteStores(Integer id) {
        storesRepository.deleteById(id);
    }
}
