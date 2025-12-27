package com.examly.springapp.service;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.CategoryRepo;
import com.examly.springapp.repository.ProductRepo;

@Service
public class ProductServiceImpl implements ProductService {
    @Autowired
    private ProductRepo productRepo;
    @Override
    public Product addProduct(Product product)
    {
       return productRepo.save(product);
    }
    @Override
    public List<Product> getAllProducts(){
        return productRepo.findAll();
    }
    @Override
    public Product getProductById(Long id)
    {
        return productRepo.findById(id).orElse(null);
    }
    @Override
    public Product updateProduct(Long id,Product product)
    {
       return productRepo.findById(id).map(existing->{
        existing.setProductName(product.getProductName());
        return productRepo.save(existing);
       }).orElse(null);
       
    }
 @Override
    public List<Product> getProductByName(String productName)
    {
        return productRepo.findAllByProductName(productName);
    }


}
