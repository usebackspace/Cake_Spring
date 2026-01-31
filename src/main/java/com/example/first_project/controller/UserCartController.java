package com.example.first_project.controller;

import java.time.LocalDate;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.first_project.model.Cakes;
import com.example.first_project.model.Cart;
import com.example.first_project.model.Users;
import com.example.first_project.repository.CakeRepository;
import com.example.first_project.repository.CartRepository;
import com.example.first_project.repository.UserRepository;

@Controller
@RequestMapping("/cart")
public class UserCartController {

    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    private final CakeRepository cakeRepository;

    public UserCartController(CartRepository cartRepository, UserRepository userRepository,
            CakeRepository cakeRepository) {
        this.cartRepository = cartRepository;
        this.userRepository = userRepository;
        this.cakeRepository = cakeRepository;
    }

    @PostMapping("/add")
    public String addToCart(@RequestParam Long cakeId, @RequestParam Integer weight) {

        // 1. Get currently logged-in user

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();

        // 2. Get Cake

        Cakes cake = cakeRepository.findById(cakeId).orElseThrow();

        // 3. Check if cake is already in cart

        Cart cartItem = cartRepository.findByUserAndCake(user, cake).orElse(new Cart());

        cartItem.setUser(user);
        cartItem.setCake(cake);
        cartItem.setWeight(weight);
        cartItem.setQuantity(1);

        cartRepository.save(cartItem);

        return "redirect:/cart/view";
    }

    @GetMapping("/view")
    public String viewCart(Model model) {

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();

        var cartItems = cartRepository.findByUser(user);

        boolean allDatesSelected = cartItems.stream()
                .allMatch(item -> item.getDeliveryDate() != null);

        // ✅ Pass min delivery date safely to Thymeleaf
        LocalDate minDeliveryDate = LocalDate.now().plusDays(2);

        model.addAttribute("cartItems", cartItems);
        model.addAttribute("allDatesSelected", allDatesSelected);
        model.addAttribute("minDeliveryDate", minDeliveryDate);

        return "viewcart";
    }

    @GetMapping("/delete/{id}")
    public String deleteCartItem(@PathVariable Long id) {
        cartRepository.deleteById(id);
        return "redirect:/cart/view";
    }

    // increment quantity
    @GetMapping("/addQuantity/{id}")
    public String addQuantity(@PathVariable Long id) {

        Cart cartItem = cartRepository.findById(id).orElseThrow();
        cartItem.setQuantity(cartItem.getQuantity() + 1);
        cartRepository.save(cartItem);
        return "redirect:/cart/view";
    }

    // Decrement quantity
    @GetMapping("/deleteQuantity/{id}")
    public String deleteQuantity(@PathVariable Long id) {

        Cart cartItem = cartRepository.findById(id).orElseThrow();

        // decrement but not less than 1
        int newQty = cartItem.getQuantity() - 1;

        if (newQty < 1) {
            newQty = 1;
        }

        cartItem.setQuantity(newQty);
        cartRepository.save(cartItem);

        return "redirect:/cart/view";

    }

    @PostMapping("/updateDeliveryDate")
    public String updateDeliveryDate(
            @RequestParam Long cartItemId,
            @RequestParam String deliveryDate) {

        Cart cartItem = cartRepository.findById(cartItemId).orElseThrow();

        LocalDate selectedDate = LocalDate.parse(deliveryDate);
        LocalDate minAllowed = LocalDate.now().plusDays(2);

        // ✅ BACKEND VALIDATION
        if (selectedDate.isBefore(minAllowed)) {
            throw new RuntimeException("Delivery date must be at least 2 days from today");
        }

        cartItem.setDeliveryDate(selectedDate);
        cartRepository.save(cartItem);

        return "redirect:/cart/view";
    }

}
