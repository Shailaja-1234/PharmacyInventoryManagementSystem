package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class CustomerReturn {
    @Id
    private int customerReturnId;
    @Column(name="returnDate")
    private int returnDtae;
    @Column(name="quantity")
    private int quantity;
    @Column(name="reason")
    private String reason;
    @Column(name="product")
    private String product;
}
