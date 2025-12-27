package com.examly.springapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
@JsonIgnoreProperties(ignoreUnknown = true)
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long productId;
    @Column(name="productName")
    private String productName;
    @Column(name="description")
    private String description;
    @Column(name="price")
    private double price;
    @Column(name="stockQuantity")
    private int stockQuantity;
    public Product()
    {

    }
    public Product(String productName,String description,double price,int stockQuantity)
    {
        this.productName=productName;
        this.description=description;
        this.price=price;
        this.stockQuantity=stockQuantity;
    }
    public long getProductId()
    {
        return productId;
    }
    public void setProductId(long productId)
    {
         this.productId=productId;
    }
    public String getProductName()
    {
        return productName;
    }
    public void setProductName(String productName)
    {
         this.productName=productName;
    }
    public String getDescription()
    {
        return description;
    }
    public void setDescription(String description)
    {
         this.description=description;
    }
    public double getPrice()
    {
        return price;
    }
    public void setPrice(double price)
    {
         this.price=price;
    }
    public int getStockQuantity()
    {
        return stockQuantity;
    }
    public void setStockQuantity(int stockQuantity)
    {
         this.stockQuantity=stockQuantity;
    }





}
