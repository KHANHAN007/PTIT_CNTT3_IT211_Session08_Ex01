package com.ex01.aspect;

import com.ex01.entity.InventoryLog;
import com.ex01.repository.InventoryLogRepository;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Aspect
@Component
public class InventoryAspect {
    private final InventoryLogRepository inventoryLogRepository;

    public InventoryAspect(InventoryLogRepository inventoryLogRepository) {
        this.inventoryLogRepository = inventoryLogRepository;
    }

    @Before("""
            execution(* com.ex01.service.ProductService.deleteProduct(..))
            && args(id, username, role)
            """)
    public void checkAdminBeforeDelete(Long id, String username, String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new SecurityException("Chỉ ADMIN mới được phép xóa sản phẩm");
        }
    }

    @AfterReturning("""
            execution(* com.ex01.service.ProductService.stockIn(..))
            && args(sku, quantity, username, role)
            """)
    public void logStockIn(String sku, Integer quantity, String username, String role) {
        saveInventoryLog(
                username,
                "STOCK_IN",
                "User: " + username
                        + " performed STOCK_IN successfully. Quantity changed: +" + quantity
                        + ", SKU: " + sku
        );
    }

    @AfterReturning("""
            execution(* com.ex01.service.ProductService.stockOut(..))
            && args(sku, quantity, username, role)
            """)
    public void logStockOut(String sku, Integer quantity, String username, String role) {
        saveInventoryLog(
                username,
                "STOCK_OUT",
                "User: " + username
                        + " performed STOCK_OUT successfully. Quantity changed: -" + quantity
                        + ", SKU: " + sku
        );
    }

    @Around("""
            execution(* com.ex01.service.ProductService.inspectInventory(..))
            && args(username, role)
            """)
    public Object trackInspectInventoryTime(
            ProceedingJoinPoint joinPoint,
            String username,
            String role
    ) throws Throwable {
        long start = System.currentTimeMillis();

        Object result = joinPoint.proceed();

        long end = System.currentTimeMillis();

        System.out.println(
                "PERFORMANCE: inspectInventory chạy trong "
                        + (end - start)
                        + "ms bởi user "
                        + username
        );

        return result;
    }

    private void saveInventoryLog(String username, String action, String detail) {
        InventoryLog log = new InventoryLog();
        log.setTimestamp(LocalDateTime.now());
        log.setUsername(username);
        log.setAction(action);
        log.setDetail("[" + LocalDateTime.now() + "] - " + detail);
        inventoryLogRepository.save(log);
    }
}