package com.manaBazar.service;

import com.manaBazar.dto.request.StoreRequestDto;
import com.manaBazar.entity.Stores;
import java.util.List;

public interface StoresService {

    List<Stores> getAllStores();

    Stores getStoresById(Integer id);

    Stores createStores(StoreRequestDto storeRequest);

    Stores updateStores(StoreRequestDto storeRequest);

    void deleteStores(Integer id);
}
