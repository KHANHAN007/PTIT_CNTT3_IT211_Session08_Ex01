package com.ex01.service;

import com.ex01.dto.InspectInventoryResponse;

public interface ProductService {
    void stockIn(String sku, Integer quantity, String username, String role);

    void stockOut(String sku, Integer quantity, String username, String role);

    InspectInventoryResponse inspectInventory(String username, String role);

    void deleteProduct(Long id, String username, String role);
}