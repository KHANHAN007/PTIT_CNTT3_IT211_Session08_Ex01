package com.ex01.controller;

import com.ex01.dto.ApiResponse;
import com.ex01.dto.InspectInventoryResponse;
import com.ex01.dto.StockRequest;
import com.ex01.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping("/stock-in")
    public ApiResponse stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockIn(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return new ApiResponse(200, "Nhập kho thành công");
    }

    @PostMapping("/stock-out")
    public ApiResponse stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequest request
    ) {
        productService.stockOut(
                request.getSku(),
                request.getQuantity(),
                username,
                role
        );

        return new ApiResponse(200, "Xuất kho thành công");
    }

    @GetMapping("/inspect")
    public InspectInventoryResponse inspectInventory(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        return productService.inspectInventory(username, role);
    }

    @DeleteMapping("/{id}")
    public ApiResponse deleteProduct(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role
    ) {
        productService.deleteProduct(id, username, role);

        return new ApiResponse(200, "Xóa sản phẩm thành công");
    }
}