package com.examly.springapp.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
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
import com.examly.springapp.repository.WarehouseRepo;

@RestController
@RequestMapping("/api/warehouses")
public class WarehouseController {
    @Autowired
    private WarehouseRepo warehouseRepo;
    
     
    @PostMapping
    public ResponseEntity<Warehouse> addProduct(@RequestBody Warehouse ware)
    {
        try{
            ware=warehouseRepo.save(ware);
            return new ResponseEntity<>(ware,HttpStatus.CREATED);
        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
    }
    @GetMapping
    public ResponseEntity<List<Warehouse>> getAllWarehouses()
    {
        List<Warehouse> w=warehouseRepo.findAll();
        if(w.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else
        {
            return new ResponseEntity<>(w,HttpStatus.OK);
        }
    }
    @GetMapping("/{id}")
    public ResponseEntity<Warehouse> getWarehouseById(@PathVariable Long id)
    {
        Optional<Warehouse> wr=warehouseRepo.findById(id);
        if(wr.isPresent())
        {
            return new ResponseEntity<>(wr.get(),HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }
@PutMapping("/{id}")
    public ResponseEntity<Warehouse> updateWarehouse(@PathVariable Long id,@RequestBody Warehouse upd) 
    {
        Optional<Warehouse> wa=warehouseRepo.findById(id);
        if(wa.isPresent())
        {
            Warehouse w=wa.get();
            w.setName(upd.getName());
            w.setLocation(upd.getLocation());
            warehouseRepo.save(w);
            return new ResponseEntity<>(w,HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/location/{location}")
    public ResponseEntity<?> getWarehouseByLocation(@PathVariable String location)
    {
        List<Warehouse> w=warehouseRepo.findAllByLocation(location);
        if(w.isEmpty())
        {
            String mes="No warehouses found at location: "+location;
            return ResponseEntity.status(HttpStatus.NO_CONTENT).body(mes);
        }
        else
        {
            return ResponseEntity.ok(w);
        }
    }
    @GetMapping("/location/{location}/name/{name}")
    public ResponseEntity<List<Warehouse>> getWarehouseByLocationandName(@PathVariable String location,@PathVariable String name)
    {
        List<Warehouse> w=warehouseRepo.findAllByLocationAndName(location,name);
        if(w.isEmpty())
        {
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        else
        {
            return new ResponseEntity<>(w,HttpStatus.OK);
        }
    }
}
