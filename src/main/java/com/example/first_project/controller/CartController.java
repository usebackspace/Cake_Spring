package com.example.first_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.first_project.model.Cart;
import com.example.first_project.repository.CakeRepository;
import com.example.first_project.repository.CartRepository;
import com.example.first_project.repository.UserRepository;

@Controller
@RequestMapping("/admin/cart")
public class CartController {
    
    private final CartRepository cartRepo;
    private final UserRepository userRepo;
    private final CakeRepository cakeRepo;

    public CartController(CartRepository cartRepo, UserRepository userRepo, CakeRepository cakeRepo){
        this.cakeRepo = cakeRepo;
        this.cartRepo = cartRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String listCart(Model model){

        model.addAttribute("cartItems", cartRepo.findAll());
        return "/admin/cart/viewList";
    }

    @GetMapping("/add")
    public String addCartForm(Model model){
        model.addAttribute("cart",new Cart());
        model.addAttribute("cakes",cakeRepo.findAll());
        model.addAttribute("users",userRepo.findAll());
        return "/admin/cart/addList";

    }

    @PostMapping("/add")
    public String addCart(@ModelAttribute Cart cart){
        cartRepo.save(cart);
        return "redirect:/admin/cart";
    }

    @GetMapping("/delete/{id}")
    public String deleteCart(@PathVariable Long id){
        cartRepo.deleteById(id);
        return "redirect:/admin/cart";
    }
}
