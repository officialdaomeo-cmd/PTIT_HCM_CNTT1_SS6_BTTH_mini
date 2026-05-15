package com.bt.miniprojectss16.controller;

import com.bt.miniprojectss16.repository.OrderDetailRepository;
import com.bt.miniprojectss16.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class DashboardController {
    @Autowired private ProductRepository productRepo;
    @Autowired private OrderDetailRepository odRepo;

    @GetMapping("/admin/dashboard")
    public String dashboard(Model m){
        double totalRevenue = odRepo.findAll().stream().mapToDouble(od -> od.getQuantity()*od.getProduct().getPrice()).sum();
        var top5 = odRepo.findAll().stream()
                .collect(java.util.stream.Collectors.groupingBy(od->od.getProduct(), java.util.stream.Collectors.summingInt(OrderDetail::getQuantity)))
                .entrySet().stream().sorted((a,b)->b.getValue()-a.getValue()).limit(5)
                .map(java.util.Map.Entry::getKey).toList();
        m.addAttribute("totalRevenue", totalRevenue);
        m.addAttribute("top5", top5);
        return "admin/dashboard";
    }
}