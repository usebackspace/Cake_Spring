package com.example.first_project.controller;

import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.first_project.model.Address;
import com.example.first_project.model.Cart;
import com.example.first_project.model.Users;
import com.example.first_project.repository.AddressRepository;
import com.example.first_project.repository.CartRepository;
import com.example.first_project.repository.UserRepository;

@Controller
public class CheckoutController {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;

    public CheckoutController(CartRepository cartRepository, UserRepository userRepository,
            AddressRepository addressRepository) {

        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.addressRepository = addressRepository;
    }

    @GetMapping("/checkout")
    public String checkout(Model model) {

        // Get logged in user

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();

        // Get Cart Item for user

        List<Cart> cartItems = cartRepository.findByUser(user);

        // calculate subtotal

        double total = 0;

        for (Cart item : cartItems) {
            double pricePerKg = item.getCake().getDiscountedPrice();
            double weightInKg = item.getWeight() / 1000.0; // ✅ VERY IMPORTANT
            int qty = item.getQuantity();

            total += pricePerKg * weightInKg * qty;
        }

        // Get user address

        List<Address> addresses = addressRepository.findAllByUser(user);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("subtotal", total);
        model.addAttribute("shipping", 100);
        model.addAttribute("finalPrice", total + 100);
        model.addAttribute("addresses", addresses);
        model.addAttribute("currentUser", user);
        return "checkout";
    }

}
