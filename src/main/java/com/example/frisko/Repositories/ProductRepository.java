package com.example.frisko.Repositories;


import com.example.frisko.Entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository  extends JpaRepository<Product,Integer> {
    List<Product> findAll();
    Product findByNameProd(String nameProd);
}
