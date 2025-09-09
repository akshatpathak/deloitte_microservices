

package com.deloitte.product_service.Controller;


import java.util.List;

import com.deloitte.product_service.Entity.Product;
import com.deloitte.product_service.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping({"/products"})
public class ProductController {
    @Autowired
    private ProductService productService;


    @GetMapping({"/getAll"})
    public List<Product> getProducts() {
        return this.productService.getProducts();
    }

    @PostMapping({"/create"})
    public Product createProduct(@RequestBody Product product) {
        return this.productService.createProduct(product);
    }

    @PutMapping({"/update/{id}"})
    public Product updateProduct(@PathVariable("id") Integer id, @RequestBody Product product) {
        return this.productService.updateProduct(id, product);
    }

    @GetMapping({"/search/id/{id}"})
    public Product getProductById(@PathVariable("id") Integer id) {
        return this.productService.getProductById(id);
    }

    @GetMapping({"/search/name/{name}"})
    public List<Product> getProductsByName(@PathVariable("name") String name) {
        return this.productService.getProductsByName(name);
    }

    @DeleteMapping({"/delete/{id}"})
    public void deleteProduct(@PathVariable("id") Integer id) {
        this.productService.deleteProduct(id);
    }
}
