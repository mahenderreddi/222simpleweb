package com.demo.simpleWebApp222;

import lombok.extern.slf4j.Slf4j;
import org.slf4j.ILoggerFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Slf4j
@Service
public class ProductService {
    @Autowired
    ProductRepo repo;

 //private final static Logger logger = LoggerFactory.getLogger(ProductService.class);

    public List<Product> getProducts()
    {

        System.out.println("one two theree");
        return repo.findAll();
    }

    public Product getProductById(int prodId) {
        return repo.findById(prodId).orElse(new Product());
    }

    public void addProduct(Product prod) {
        log.info("adding product in DB");
        log.error("adding product in DB");
        log.warn("adding product in DB");
        log.debug("adding product in DB");
        log.trace("adding product in DB");
        repo.save(prod);

    }

    public void updateProduct(Product prod) {
        repo.save(prod);

    }
    public void deleteProduct (int prodId){
        repo.deleteById(prodId);

    }


}
