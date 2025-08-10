package com.Pavan.Ecom_app.Controller;

import com.Pavan.Ecom_app.Model.Product;
import com.Pavan.Ecom_app.Service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api")
public class productController {
    @Autowired
    private ProductService service;
    @RequestMapping("/products")
    public List<Product> getAllProduct(){
        return service.getAllProduct();
    }
    @RequestMapping("product/{id}")
    public Product getProductById(@PathVariable int id){
        return service.getProductById(id);
    }

    @RequestMapping("/")
    public String greet(){
        return "Welcome";
    }
}
