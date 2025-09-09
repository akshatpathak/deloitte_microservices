

package com.deloitte.product_service.Entity;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(
        name = "products"
)
public class Product {
    @Id
    @Column(
            name = "ProductID"
    )
    private Integer productId;
    @Column(
            name = "ProductName"
    )
    private String productName;
    @Column(
            name = "Description"
    )
    private String description;
    @Column(
            name = "Price"
    )
    private Double price;
    @Column(
            name = "CategoryID"
    )
    private Integer categoryId;
    @Column(
            name = "SupplierID"
    )
    private Integer supplierId;
    @Column(
            name = "Stockuantity"
    )
    private Integer stockQuantity;

    public Product() {
    }

    public Integer getProductId() {
        return this.productId;
    }

    public void setProductId(Integer productId) {
        this.productId = productId;
    }

    public String getProductName() {
        return this.productName;
    }

    public void setProductName(String productName) {
        this.productName = productName;
    }

    public String getDescription() {
        return this.description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Double getPrice() {
        return this.price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Integer getCategoryId() {
        return this.categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public Integer getSupplierId() {
        return this.supplierId;
    }

    public void setSupplierId(Integer supplierId) {
        this.supplierId = supplierId;
    }

    public Integer getStockQuantity() {
        return this.stockQuantity;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}
