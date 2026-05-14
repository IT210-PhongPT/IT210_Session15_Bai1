package com.re.session15_bai1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    // [SAI] - Tìm kiếm sản phẩm theo danh mục và giá
    // Lỗi 1: "LessThan" chỉ sinh ra "price < maxPrice"
    //         → bỏ sót sản phẩm có giá đúng bằng ngưỡng lọc (ví dụ: giá = 10.000.000)
    // Lỗi 2: Thiếu điều kiện tồn kho
    //         → trả về cả sản phẩm hết hàng (stockQuantity = 0)
    // List<Product> findByCategoryAndPriceLessThan(String category, Double maxPrice);

    // [ĐÃ SỬA]
    // Sửa 1: "LessThan" → "LessThanEqual"  để sinh ra "price <= maxPrice"
    // Sửa 2: Thêm "AndStockQuantityGreaterThan" để lọc chỉ sản phẩm còn hàng
    // Khi gọi: truyền stockQuantity = 0 để lấy sản phẩm có stock_quantity > 0
    List<Product> findByCategoryAndPriceLessThanEqualAndStockQuantityGreaterThan(
            String category,
            Double maxPrice,
            Integer stockQuantity
    );
}