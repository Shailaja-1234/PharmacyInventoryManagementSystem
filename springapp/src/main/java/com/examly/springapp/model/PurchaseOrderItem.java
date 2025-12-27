package com.examly.springapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class PurchaseOrderItem {
    @Id
    private int purchaseOrderItemId;
    @Column(name="quantity")
    private int quantity;
    @Column(name="unitprice")
    private int unitprice;
    @Column(name="purchaseOrder")
    private String purchaseOrder;
    @Column(name="product")
    private String product;
}
