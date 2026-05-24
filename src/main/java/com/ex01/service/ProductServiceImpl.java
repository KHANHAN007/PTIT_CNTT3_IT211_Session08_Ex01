package com.ex01.service;

import com.ex01.dto.InspectInventoryResponse;
import com.ex01.repository.ProductRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    @Transactional
    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updatedRows = productRepository.stockInBySku(sku, quantity);

        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy sản phẩm có SKU: " + sku);
        }
    }

    @Override
    @Transactional
    public void stockOut(String sku, Integer quantity, String username, String role) {
        int updatedRows = productRepository.stockOutBySku(sku, quantity);

        if (updatedRows == 0) {
            throw new RuntimeException("Không tìm thấy SKU hoặc số lượng tồn kho không đủ");
        }
    }

    @Override
    public InspectInventoryResponse inspectInventory(String username, String role) {
        return productRepository.inspectInventory();
    }

    @Override
    @Transactional
    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Không tìm thấy sản phẩm có id: " + id);
        }

        productRepository.deleteById(id);
    }
}