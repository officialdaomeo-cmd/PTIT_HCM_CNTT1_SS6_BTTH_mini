package com.bt.miniprojectss16.controller;


import com.bt.miniprojectss16.entity.Category;
import com.bt.miniprojectss16.entity.Product;
import com.bt.miniprojectss16.service.CategoryService;
import com.bt.miniprojectss16.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired private CategoryService categoryService;
    @Autowired private ProductService productService;

    @GetMapping("/categories")
    public String listCategories(Model m) { m.addAttribute("categories", categoryService.getAll()); return "admin/category-list"; }
    @PostMapping("/categories/save")
    public String saveCategory(Category c, RedirectAttributes ra) { categoryService.save(c); ra.addFlashAttribute("success","Lưu thành công"); return "redirect:/admin/categories"; }
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable Long id, RedirectAttributes ra){
        try { categoryService.delete(id); ra.addFlashAttribute("success","Xóa thành công"); }
        catch(Exception e){ ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/admin/categories";
    }

    @GetMapping("/products")
    public String listProducts(Model m){ m.addAttribute("products", productService.getAll()); return "admin/product-list"; }
    @PostMapping("/products/save")
    public String saveProduct(Product p, RedirectAttributes ra){ productService.save(p); ra.addFlashAttribute("success","Lưu thành công"); return "redirect:/admin/products"; }
    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id, RedirectAttributes ra){ productService.delete(id); ra.addFlashAttribute("success","Xóa thành công"); return "redirect:/admin/products"; }
}