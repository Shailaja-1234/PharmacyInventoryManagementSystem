package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.model.Product;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.service.ProductService;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    @Autowired
    private ProductRepo productrepo;
    @Autowired
    private ProductService  productservice;
    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product pro)
    {
        try{
            pro=productrepo.save(pro);
            return new ResponseEntity<>(pro,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts()
    {
        List<Product> p=productrepo.findAll();
        if(p.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else
        {
            return new ResponseEntity<>(p,HttpStatus.OK);
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable Long id)
    {
        Optional<Product> pr=productrepo.findById(id);
        if(pr.isPresent())
        {
            return new ResponseEntity<>(pr.get(),HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
@PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id,@RequestBody Product upd) 
    {
        Optional<Product> pate=productrepo.findById(id);
        if(pate.isPresent())
        {
            Product p=pate.get();
            p.setProductName(upd.getProductName());
            p.setDescription(upd.getDescription());
            productrepo.save(p);
            return new ResponseEntity<>(p,HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/name/{productName}")
    public ResponseEntity<?> getProductByName(@PathVariable String productName)
    {
        List<Product> w=productrepo.findAllByProductName(productName);
        if(w.isEmpty())
        {
            String mes="No products found with name: "+productName;
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(mes);
        }
        else
        {
            return new ResponseEntity<>(w,HttpStatus.OK);
        }
    }
    @GetMapping("/category/{categoryName}")
    public ResponseEntity<List<Product>> getProductsByCategoryName(@PathVariable String categoryName)
    {
        return ResponseEntity.ok(productservice.getAllProducts());
    }

   
}
