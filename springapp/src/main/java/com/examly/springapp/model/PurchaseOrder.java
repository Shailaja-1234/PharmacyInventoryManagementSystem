package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PurchaseOrder {
    @Id
    private int purchaseOrderId;
    @Column(name="orderNumber")
    private int orderNumber;
    @Column(name="orderDate")
    private int orderDate;
    @Column(name="status")
    private String status;
    @Column(name="supplier")
    private String supplier;
}
