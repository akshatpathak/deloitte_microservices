//
// Source code recreated from a .class file by IntelliJ IDEA
// (powered by FernFlower decompiler)
//

package com.deloitte.product_service.Service;


import java.util.Collections;
import java.util.List;

import com.deloitte.product_service.Dao.ProductDao;
import com.deloitte.product_service.Entity.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductDao productDao;

    public ProductService() {
    }

    public List<Product> getProducts() {
        List<Product> products = this.productDao.getAllProducts();
        return products != null && !products.isEmpty() ? products : Collections.emptyList();
    }

    public Product createProduct(Product product) {
        return this.productDao.createProduct(product);
    }

    public Product updateProduct(Integer id, Product product) {
        return this.productDao.updateProduct(id, product);
    }

    public Product getProductById(Integer id) {
        return this.productDao.getProductById(id);
    }

    public List<Product> getProductsByName(String name) {
        return this.productDao.getProductsByName(name);
    }

    public void deleteProduct(Integer id) {
        this.productDao.deleteProduct(id);
    }
}
