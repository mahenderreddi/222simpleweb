package com.demo.simpleWebApp222;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping
public class ProductController {
    @Autowired
    ProductService service;

    @GetMapping
    public List<Product> getallProducts(){
        System.out.println("stoppoing here");
        System.out.println("break point testing");
        System.out.println("double testing");
      return   service.getProducts();
    }

    @GetMapping("/products/{prodId}")
    public Product getProductById(@PathVariable int prodId) {
        return service.getProductById(prodId);

    }

    @PostMapping
    public void addProduct(@RequestBody Product prod){
        service.addProduct(prod);
    }

    @PutMapping
    public  void updateProduct(@RequestBody Product prod) {
        service.updateProduct(prod);

    }

    @DeleteMapping("/proudct/{prodId}")
    public void deleteProduct(@PathVariable int prodId){

        service.deleteProduct(prodId);
    }

}
