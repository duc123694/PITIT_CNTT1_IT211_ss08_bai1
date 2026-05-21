package com.bank.digital.service;

import com.bank.digital.dto.InventorySummary;
import com.bank.digital.entity.Product;
import com.bank.digital.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public void stockIn(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockIn(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Khong tim thay san pham co sku: " + sku);
        }
    }

    @Override
    public void stockOut(String sku, Integer quantity, String username, String role) {
        int updated = productRepository.stockOut(sku, quantity);

        if (updated == 0) {
            throw new RuntimeException("Khong du hang trong kho");
        }
    }

    @Override
    public void deleteProduct(Long id, String username, String role) {
        if (!productRepository.existsById(id)) {
            throw new RuntimeException("Khong tim thay san pham co id: " + id);
        }

        productRepository.deleteById(id);
    }

    @Override
    public InventorySummary inspectInventory() {
        List<Product> products = productRepository.findAll();

        int totalQuantity = products.stream()
                .mapToInt(product -> product.getQuantity() == null ? 0 : product.getQuantity())
                .sum();

        double totalValue = products.stream()
                .mapToDouble(product -> {
                    int quantity = product.getQuantity() == null ? 0 : product.getQuantity();
                    double price = product.getPrice() == null ? 0 : product.getPrice();
                    return quantity * price;
                })
                .sum();

        return new InventorySummary(totalQuantity, totalValue);
    }
}
