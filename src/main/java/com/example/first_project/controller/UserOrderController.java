package com.example.first_project.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.first_project.model.Address;
import com.example.first_project.model.Cart;
import com.example.first_project.model.Orders;
import com.example.first_project.model.Users;
import com.example.first_project.model.enums.OrderStatus;
import com.example.first_project.repository.AddressRepository;
import com.example.first_project.repository.CartRepository;
import com.example.first_project.repository.OrderRepository;
import com.example.first_project.repository.UserRepository;

import java.time.LocalDateTime;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserOrderController {

    private final OrderRepository orderRepository;
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    public UserOrderController(OrderRepository orderRepository,
                               CartRepository cartRepository,
                               UserRepository userRepository,
                               AddressRepository addressRepository) {
        this.orderRepository = orderRepository;
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    @PostMapping("/order/cod")
    public String placeCodOrder(@RequestParam("addressId") Long addressId){

        //Get logged in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User Not Found"));

        //Load Address
        Address address = addressRepository.findById(addressId).orElseThrow(()-> new RuntimeException("Address Not Found"));

        // Get all cart items for the user
        List<Cart> cartItems = cartRepository.findByUser(user);

        //Create order for each cart item

        for(Cart cart: cartItems){
            Orders order = new Orders();
            order.setUser(user);
            order.setCake(cart.getCake());
            order.setQuantity(cart.getQuantity());
            order.setWeight(cart.getWeight());
            order.setAddress(address);
            order.setOrderAt(LocalDateTime.now());
            order.setDeliveryDate(cart.getDeliveryDate());
            order.setStatus(OrderStatus.PENDING);

            orderRepository.save(order);
        }

        //Clear cart item after placing order
        cartRepository.deleteAll(cartItems);
        
        return "redirect:/order/ordersuccess";
    }

    @GetMapping("/order/ordersuccess")
    public String success(Model model){

        //Get logged in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User Not Found"));
        
        List<Orders> orders = orderRepository.findByUserOrderByOrderAtDesc(user);
        model.addAttribute("orders",orders);

        return "ordersuccess";
    }

    @GetMapping("/order")
    public String order(Model model){

        //get logged in user
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow(()-> new RuntimeException("User Not Found"));

        List<Orders> orders = orderRepository.findByUserOrderByOrderAtDesc(user);
        model.addAttribute("orders",orders);
        return "order";
    }
    
}
