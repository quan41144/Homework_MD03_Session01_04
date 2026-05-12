package com.example.product_management.service.impl;

import com.example.product_management.model.entity.Product;
import com.example.product_management.service.IProductService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService implements IProductService {
    List<Product> list = new ArrayList<>();
    public ProductService() {
        list.add(new  Product("p01", "Iphone 15", 20000000));
        list.add(new  Product("p02", "Iphone 16", 22000000));
        list.add(new  Product("p03", "Iphone 17", 24000000));
    }
    @Override
    public List<Product> getAllProducts() {
        return list;
    }
}
