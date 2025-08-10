package com.Pavan.Ecom_app.Service;

import com.Pavan.Ecom_app.Model.Product;
import com.Pavan.Ecom_app.repo.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
      @Autowired
      private ProductRepo repo;
    public List<Product> getAllProduct() {
         return repo.findAll();
    }

    public Product getProductById(int id) {
       return repo.findById(id).get();
    }
}
