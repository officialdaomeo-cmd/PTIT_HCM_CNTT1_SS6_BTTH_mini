package com.bt.miniprojectss16.service;


import com.bt.miniprojectss16.entity.Category;
import com.bt.miniprojectss16.repository.CategoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

@Service
public class CategoryService {
    @Autowired private CategoryRepository repo;
    public List<Category> getAll() { return repo.findAll(); }
    public Category save(Category c) { return repo.save(c); }
    public void delete(Long id) {
        Category cat = repo.findById(id).orElseThrow();
        if(cat.getProducts()!=null && !cat.getProducts().isEmpty())
            throw new RuntimeException("Danh mục đang có sản phẩm!");
        repo.delete(cat);
    }
}