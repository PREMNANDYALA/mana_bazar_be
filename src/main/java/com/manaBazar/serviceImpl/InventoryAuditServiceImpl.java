package com.manaBazar.serviceImpl;

import com.manaBazar.entity.InventoryAudit;
import com.manaBazar.repository.InventoryAuditRepository;
import com.manaBazar.service.InventoryAuditService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class InventoryAuditServiceImpl implements InventoryAuditService {

    private final InventoryAuditRepository inventoryAuditRepository;

    @Override
    public List<InventoryAudit> getAllInventoryAudits() {
        return inventoryAuditRepository.findAll();
    }

    @Override
    public InventoryAudit getInventoryAuditById(Long id) {
        return inventoryAuditRepository.findById(id).orElse(null);
    }

    @Override
    public InventoryAudit createInventoryAudit(InventoryAudit inventoryAudit) {
        return inventoryAuditRepository.save(inventoryAudit);
    }

    @Override
    public InventoryAudit updateInventoryAudit(Long id, InventoryAudit inventoryAudit) {
        if (inventoryAuditRepository.existsById(id)) {
            inventoryAudit.setInventoryAuditId(id);
            return inventoryAuditRepository.save(inventoryAudit);
        }
        return null;
    }

    @Override
    public void deleteInventoryAudit(Long id) {
        inventoryAuditRepository.deleteById(id);
    }
}
