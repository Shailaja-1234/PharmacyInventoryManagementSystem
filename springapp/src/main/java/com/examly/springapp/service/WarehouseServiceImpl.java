package com.examly.springapp.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Product;
import com.examly.springapp.model.Warehouse;
import com.examly.springapp.repository.ProductRepo;
import com.examly.springapp.repository.WarehouseRepo;

@Service
public class WarehouseServiceImpl  implements WarehouseService {
     @Autowired
    private WarehouseRepo warehouseRepo;
    @Override
    public Warehouse addWarehouse(Warehouse warehouse)
    {
       return warehouseRepo.save(warehouse);
    }
    @Override
    public List<Warehouse> getAllWarehouses(){
        return warehouseRepo.findAll();
    }
    @Override
    public Warehouse getWarehouseById(Long id)
    {
        return warehouseRepo.findById(id).orElse(null);
    }
    @Override
    public Warehouse updateWarehouse(Long id,Warehouse warehouse)
    {
       return warehouseRepo.findById(id).map(existing->{
        existing.setName(warehouse.getName());
        return warehouseRepo.save(existing);
       }).orElse(null);
       
    }
    @Override
    public List<Warehouse> getWarehousesByLocation(String location)
    {
        return warehouseRepo.findAllByLocation(location);
    }
    @Override
    public List<Warehouse> getWarehouseByLocationandName(String location,String name)
    {
      return warehouseRepo.findAllByLocationAndName(location,name);
}

}
