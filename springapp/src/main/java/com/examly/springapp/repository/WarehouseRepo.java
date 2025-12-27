 package com.examly.springapp.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.examly.springapp.model.Warehouse;

@Repository
 public interface WarehouseRepo extends JpaRepository<Warehouse,Long>{
List<Warehouse> findAllByLocation(String location);
List<Warehouse> findAllByLocationAndName(String location,String name);
    
}