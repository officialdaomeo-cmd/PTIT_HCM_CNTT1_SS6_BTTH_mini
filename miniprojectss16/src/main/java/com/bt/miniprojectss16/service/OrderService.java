package com.bt.miniprojectss16.service;


import com.bt.miniprojectss16.entity.Order;
import com.bt.miniprojectss16.entity.OrderDetail;
import com.bt.miniprojectss16.entity.Product;
import com.bt.miniprojectss16.repository.OrderRepository;
import com.bt.miniprojectss16.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class OrderService {
    @Autowired private OrderRepository orderRepo;
    @Autowired private ProductRepository productRepo;

    @Transactional
    public void createOrder(Order order) {
        order.setOrderTime(LocalDateTime.now());
        for(OrderDetail od : order.getOrderDetails()) {
            Product p = productRepo.findById(od.getProduct().getId())
                    .orElseThrow(()-> new RuntimeException("Sản phẩm không tồn tại"));
            if(p.getStock() < od.getQuantity())
                throw new RuntimeException("Sản phẩm " + p.getName() + " không đủ số lượng");
            p.setStock(p.getStock() - od.getQuantity());
            productRepo.save(p);
            od.setOrder(order);
        }
        orderRepo.save(order);
    }
}