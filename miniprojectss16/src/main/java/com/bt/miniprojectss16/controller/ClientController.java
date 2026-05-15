package com.bt.miniprojectss16.controller;


import com.bt.miniprojectss16.entity.Order;
import com.bt.miniprojectss16.entity.OrderDetail;
import com.bt.miniprojectss16.entity.Product;
import com.bt.miniprojectss16.service.OrderService;
import com.bt.miniprojectss16.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.util.*;

@Controller
@RequestMapping("/shop")
@SessionAttributes("cart")
public class ClientController {
    @Autowired private ProductService productService;
    @Autowired private OrderService orderService;

    @ModelAttribute("cart") public List<OrderDetail> cart(){ return new ArrayList<>(); }

    @GetMapping("/products")
    public String listProducts(@RequestParam(required=false) String keyword, Model m){
        List<Product> products = (keyword==null || keyword.isEmpty()) ? productService.getAll() :
                productService.getAll().stream().filter(p->p.getName().toLowerCase().contains(keyword.toLowerCase())).toList();
        m.addAttribute("products", products);
        return "client/product-list";
    }

    @PostMapping("/cart/add")
    public String addToCart(@RequestParam Long productId,@RequestParam int quantity,@ModelAttribute("cart") List<OrderDetail> cart){
        Product p = productService.getAll().stream().filter(x->x.getId().equals(productId)).findFirst().orElse(null);
        if(p!=null){ OrderDetail od=new OrderDetail(); od.setProduct(p); od.setQuantity(quantity); cart.add(od); }
        return "redirect:/shop/products";
    }

    @PostMapping("/checkout")
    public String checkout(@ModelAttribute("cart") List<OrderDetail> cart,@RequestParam String name,@RequestParam String address,RedirectAttributes ra){
        try{ Order order=new Order(); order.setCustomerName(name); order.setAddress(address); order.setOrderDetails(cart); orderService.createOrder(order); cart.clear(); ra.addFlashAttribute("success","Đặt hàng thành công!"); }
        catch(Exception e){ ra.addFlashAttribute("error", e.getMessage()); }
        return "redirect:/shop/products";
    }
}
