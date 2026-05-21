package com.bank.digital.controller;

import com.bank.digital.dto.StockRequestDTO;
import com.bank.digital.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService service;

    @PostMapping("/stock-in")
    public ResponseEntity<?> stockIn(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO dto) {

        service.stockIn(dto.getSku(), dto.getQuantity(), username, role);
        return ResponseEntity.ok("Nhap kho thanh cong");
    }

    @PostMapping("/stock-out")
    public ResponseEntity<?> stockOut(
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role,
            @Valid @RequestBody StockRequestDTO dto) {

        service.stockOut(dto.getSku(), dto.getQuantity(), username, role);
        return ResponseEntity.ok("Xuat kho thanh cong");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable Long id,
            @RequestHeader("X-User") String username,
            @RequestHeader("X-Role") String role) {

        service.deleteProduct(id, username, role);
        return ResponseEntity.ok("Da xoa");
    }

    @GetMapping("/inspect")
    public ResponseEntity<?> inspect() {
        return ResponseEntity.ok(service.inspectInventory());
    }
}
