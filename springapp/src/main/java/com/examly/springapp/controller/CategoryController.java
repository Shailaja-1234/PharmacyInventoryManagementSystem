package com.examly.springapp.controller;

import java.util.List;
import java.util.ListIterator;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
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
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.examly.springapp.model.Category;
import com.examly.springapp.repository.CategoryRepo;

import ch.qos.logback.core.joran.conditional.ElseAction;

@RestController
@RequestMapping("/api/categories")
public class CategoryController {
    @Autowired
    private CategoryRepo categoryRepo;
    @PostMapping
    public ResponseEntity<Category> addCategory(@RequestBody Category cat)
    {
        
        try{
            cat=categoryRepo.save(cat);
            return new ResponseEntity<>(cat,HttpStatus.CREATED);

        }
        catch(Exception e)
        {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

        

    }
    @GetMapping
    public ResponseEntity<List<Category>>getAllCategories()
    {
        List<Category> obj=categoryRepo.findAll();
        if(obj.isEmpty())
        {
            return ResponseEntity.noContent().build();
        }
        else
        {
            return new ResponseEntity<>(obj,HttpStatus.OK);
        }


    }
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryEntity(@PathVariable Long id)
    {
        Optional<Category> obj1=categoryRepo.findById(id);
        if(obj1.isPresent())
        {
            return new ResponseEntity<>(obj1.get(),HttpStatus.OK);
        }
        else
        {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    
    }
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id,@RequestBody Category upd) 
    {
        Optional<Category> cate=categoryRepo.findById(id);
        if(cate.isPresent())
        {
            Category c=cate.get();
            c.setCategoryName(upd.getCategoryName());
            categoryRepo.save(c);
            return new ResponseEntity<>(c,HttpStatus.OK);

        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Category> deletecategory(@PathVariable long id)
    {
        if(categoryRepo.existsById(id))
        {
            categoryRepo.deleteById(id);
            return new ResponseEntity<>(HttpStatus.OK);
        }
        else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    
    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<Category>> getCategoryWithPageination(
        @PathVariable int page,@PathVariable int size)
        {
            Pageable pageable = PageRequest.of(page,size);
  Page<Category> result=categoryRepo.findAll(pageable);
  return new ResponseEntity<>(result,HttpStatus.OK);

 }
    

    

    
}