

package com.deloitte.product_service.Dao;


import java.util.ArrayList;
import java.util.List;

import com.deloitte.product_service.Entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class ProductDao {
    @Autowired
    private JdbcTemplate jdbcTemplate;
    private final RowMapper<Product> productRowMapper = (rs, rowNum) -> {
        Product product = new Product();
        product.setProductId(rs.getInt("ProductID"));
        product.setProductName(rs.getString("ProductName"));
        product.setDescription(rs.getString("Description"));
        product.setPrice(rs.getDouble("Price"));
        product.setCategoryId(rs.getInt("CategoryID"));
        product.setSupplierId(rs.getInt("SupplierID"));
        product.setStockQuantity(rs.getInt("StockQuantity"));
        return product;
    };

    public ProductDao() {
    }

    public List<Product> getAllProducts() {
        String sql = "SELECT ProductID, ProductName, Description, Price, CategoryID, SupplierID, StockQuantity FROM Products";
        return this.jdbcTemplate.query(sql, this.productRowMapper);
    }

    public Product createProduct(Product product) {
        String sql = "INSERT INTO products (ProductID,ProductName, Description, Price, CategoryID, SupplierID, StockQuantity) VALUES (?, ?, ?, ?, ?, ?, ?)";
        this.jdbcTemplate.update(sql, new Object[]{product.getProductId(), product.getProductName(), product.getDescription(), product.getPrice(), product.getCategoryId(), product.getSupplierId(), product.getStockQuantity()});
        return product;
    }

    public Product updateProduct(Integer id, Product product) {
        StringBuilder sql = new StringBuilder("UPDATE products SET ");
        List<Object> params = new ArrayList();
        if (product.getProductName() != null) {
            sql.append("ProductName = ?, ");
            params.add(product.getProductName());
        }

        if (product.getDescription() != null) {
            sql.append("Description = ?, ");
            params.add(product.getDescription());
        }

        if (product.getPrice() != null) {
            sql.append("Price = ?, ");
            params.add(product.getPrice());
        }

        if (product.getCategoryId() != null) {
            sql.append("CategoryID = ?, ");
            params.add(product.getCategoryId());
        }

        if (product.getSupplierId() != null) {
            sql.append("SupplierID = ?, ");
            params.add(product.getSupplierId());
        }

        if (product.getStockQuantity() != null) {
            sql.append("StockQuantity = ?, ");
            params.add(product.getStockQuantity());
        }

        if (params.isEmpty()) {
            return null;
        } else {
            sql.setLength(sql.length() - 2);
            sql.append(" WHERE ProductID = ?");
            params.add(id);
            int rows = this.jdbcTemplate.update(sql.toString(), params.toArray());
            if (rows > 0) {
                product.setProductId(id);
                return this.getProductById(id);
            } else {
                return null;
            }
        }
    }

    public Product getProductById(Integer id) {
        String sql = "SELECT ProductID, ProductName, Description, Price, CategoryID, SupplierID, StockQuantity FROM products WHERE ProductID = ?";
        List<Product> products = this.jdbcTemplate.query(sql, this.productRowMapper, new Object[]{id});
        return products.isEmpty() ? null : (Product)products.get(0);
    }

    public List<Product> getProductsByName(String name) {
        String sql = "SELECT ProductID, ProductName, Description, Price, CategoryID, SupplierID, StockQuantity FROM products WHERE ProductName LIKE ?";
        return this.jdbcTemplate.query(sql, this.productRowMapper, new Object[]{"%" + name + "%"});
    }

    public void deleteProduct(Integer id) {
        String sql = "DELETE FROM products WHERE ProductID = ?";
        this.jdbcTemplate.update(sql, new Object[]{id});
    }
}
