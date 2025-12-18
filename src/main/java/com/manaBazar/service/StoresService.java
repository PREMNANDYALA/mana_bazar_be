package com.manaBazar.service;

import com.manaBazar.entity.Stores;
import java.util.List;

public interface StoresService {
    List<Stores> getAllStores();

    Stores getStoresById(Integer id);

    Stores createStores(Stores stores);

    Stores updateStores(Integer id, Stores stores);

    void deleteStores(Integer id);
}
