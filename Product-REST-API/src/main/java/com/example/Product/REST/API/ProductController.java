package com.example.Product.REST.API;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private List<Product> productList = new ArrayList<>();

    public ProductController() {
        productList.add(new Product(1, "Laptop", 70000));
        productList.add(new Product(2, "Phone", 30000));
    }

    // ✅ GET /products - List all
    @GetMapping
    public List<Product> getAllProducts() {
        return productList;
    }

    // ✅ GET /products/get?id=1
    @GetMapping("/get")
    public Product getById(int id) {
        return productList.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElseThrow(() -> new RuntimeException(HttpStatus.NOT_FOUND + "Product Not Found"));
    }

    // ✅ POST /products/add?id=3&name=Tablet&price=15000
   // @GetMapping("/add")
    @PostMapping("/add")
    @ResponseStatus(HttpStatus.CREATED)
    public Product addProduct(
             int id,
            String name,
            double price) {

        Product p = new Product(id, name, price);
        productList.add(p);
        return p;
    }

    // /products/update?id=1&name=NewLaptop&price=80000
    //@GetMapping("/update")
    @PutMapping("/update")
    public Product updateProduct(
             int id,
             String name,
             double price) {

        for (Product p : productList) {
            if (p.getId() == id) {
                p.setName(name);
                p.setPrice(price);
                return p;
            }
        }
        throw new RuntimeException(HttpStatus.NOT_FOUND + "Product Not Found");
    }

    // ✅ DELETE /products/delete?id=2
   // @GetMapping("/delete")
    @DeleteMapping("/delete")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete( int id) {
        boolean removed = productList.removeIf(p -> p.getId() == id);
        if (!removed) {
            throw new RuntimeException(HttpStatus.NOT_FOUND + "Product Not Found");
        }
    }

}
