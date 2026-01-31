package com.example.first_project.controller;

import java.io.IOException;
import java.time.LocalDate;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.example.first_project.model.Orders;
import com.example.first_project.model.enums.OrderStatus;
import com.example.first_project.repository.AddressRepository;
import com.example.first_project.repository.CakeRepository;
import com.example.first_project.repository.OrderRepository;
import com.example.first_project.repository.UserRepository;

@Controller
@RequestMapping("/admin/order")
public class OrderController {

    private final OrderRepository orderRepo;
    private final CakeRepository cakeRepo;
    private final UserRepository userRepo;
    private final AddressRepository addressRepo;

    public OrderController(OrderRepository orderRepo, CakeRepository cakeRepo, UserRepository userRepo,
            AddressRepository addressRepo) {
        this.addressRepo = addressRepo;
        this.cakeRepo = cakeRepo;
        this.orderRepo = orderRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String viewOrder(Model model) {
        model.addAttribute("orders", orderRepo.findAllByOrderByOrderAtDesc());
        return "admin/order/viewOrder";
    }

    @GetMapping("/add")
    public String addOrderForm(Model model) {
        model.addAttribute("order", new Orders());
        model.addAttribute("cakes", cakeRepo.findAll());
        model.addAttribute("addresses", addressRepo.findAll());
        model.addAttribute("users", userRepo.findAll());
        return "admin/order/addOrder";

    }

    @PostMapping("/add")
    public String addOrder(@ModelAttribute Orders order, @RequestParam("imageFile") MultipartFile imageFile,
            Model model) throws IOException {
        if (!imageFile.isEmpty()) {
            order.setCustomImage(imageFile.getBytes());
        }

        LocalDate minDate = LocalDate.now().plusDays(2);
        if (order.getDeliveryDate() == null || order.getDeliveryDate().isBefore(minDate)) {
            model.addAttribute("error", "Delivery date must be at least 2 days from today.");
            model.addAttribute("order", order);
            model.addAttribute("users", userRepo.findAll());
            model.addAttribute("cakes", cakeRepo.findAll());
            model.addAttribute("addresses", addressRepo.findAll());

            return "admin/order/addOrder";
        }
        orderRepo.save(order);
        return "redirect:/admin/order";
    }

    @GetMapping("/image/{id}")
    @ResponseBody
    public byte[] getImage(@PathVariable Long id) {
        Orders order = orderRepo.findById(id).orElseThrow();
        return order.getCustomImage();
    }

    @GetMapping("/update/{id}")
    public String updateOrderForm(@PathVariable Long id, Model model){
        // Retrieve the order by ID, or create a new Order object if not found
        Orders order = orderRepo.findById(id).orElse(new Orders());

        model.addAttribute("cakes",cakeRepo.findAll());
        model.addAttribute("addresses",addressRepo.findAll());
        
        model.addAttribute("order",order); 
        model.addAttribute("status",OrderStatus.values());
        return "admin/order/updateOrder";
    }

    @PostMapping("/update")
    public String updateOrder(@ModelAttribute Orders order, @RequestParam("imageFile") MultipartFile imageFile) throws IOException{

        if(!imageFile.isEmpty()){
            order.setCustomImage(imageFile.getBytes());
        }
        orderRepo.save(order);
        return "redirect:/admin/order";
    }

    @GetMapping("/delete/{id}")
    public String deleteOrder(@PathVariable Long id){
        orderRepo.deleteById(id);
        return "redirect:/admin/order";
    }

}
