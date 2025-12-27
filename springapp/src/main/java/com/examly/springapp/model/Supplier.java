package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Supplier {
    @Id
    private long supplierId;
    @Column(name="supplierName")
    private String supplierName;
    @Column(name="contactNumber")
    private long contactNumber;
    @Column(name="email")
    private String email;
    @Column(name="address")
    private String address;
    public Supplier(){

    }
    public Supplier(String supplierName,long contactNumber,String email,String address)
    {
        this.supplierName=supplierName;
        this.contactNumber=contactNumber;
        this.email=email;
        this.address=address;
    }
    public long getSupplierId()
    {
        return supplierId;
    }
    public void getSupplierId(long supplierId)
    {
        this.supplierId=supplierId;
    }
    public String getSupplierName()
    {
        return supplierName;
    }
    public void getSupplierName(String supplierName)
    {
        this.supplierName=supplierName;
    }
    public long getContactNumber()
    {
        return contactNumber;
    }
    public void getContactNumber(long contactNumber)
    {
        this.contactNumber=contactNumber;
    }
    public String getEmail()
    {
        return email;
    }
    public void getEmail(String email)
    {
        this.email=email;
    }
    public String getAddress()
    {
        return address;
    }
    public void getAddress(String address)
    {
        this.address=address;
    }
    


}
