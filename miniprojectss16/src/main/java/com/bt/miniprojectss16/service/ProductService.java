package com.bt.miniprojectss16.service;

import com.bt.miniprojectss16.entity.Product;
import com.bt.miniprojectss16.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class ProductService {
    @Autowired private ProductRepository repo;
    public List<Product> getAll() { return repo.findAll(); }
    public Product save(Product p) { return repo.save(p); }
    public void delete(Long id) { repo.deleteById(id); }
}