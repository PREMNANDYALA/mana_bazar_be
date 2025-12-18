package com.manaBazar.service;

import com.manaBazar.entity.InventoryAudit;
import java.util.List;

public interface InventoryAuditService {
    List<InventoryAudit> getAllInventoryAudits();

    InventoryAudit getInventoryAuditById(Long id);

    InventoryAudit createInventoryAudit(InventoryAudit inventoryAudit);

    InventoryAudit updateInventoryAudit(Long id, InventoryAudit inventoryAudit);

    void deleteInventoryAudit(Long id);
}
