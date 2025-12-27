package com.examly.springapp.model;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class StockEntry {
    @Id
    private long stockEntryId;
    @Column(name="quantity")
    private int quantity;
    @Column(name="product")
    private String product;
    @Column(name="warehouse")
    private String warehouse;
   
    

    
}
