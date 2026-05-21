package com.bank.digital.service;

import com.bank.digital.dto.InventorySummary;

public interface ProductService {
    void stockIn(
            String sku,
            Integer quantity,
            String username,
            String role
    );

    void stockOut(
            String sku,
            Integer quantity,
            String username,
            String role
    );

    void deleteProduct(
            Long id,
            String username,
            String role
    );

    InventorySummary inspectInventory();
}
