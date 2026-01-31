package com.example.first_project.controller;

import java.util.Collections;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.ResponseBody;

import com.example.first_project.model.Cakes;
import com.example.first_project.model.enums.Category;
import com.example.first_project.repository.CakeRepository;

@Controller
public class PageController {

    private final CakeRepository cakeRepo;

    public PageController(CakeRepository cakeRepo){
        this.cakeRepo = cakeRepo;
    }
    
    @GetMapping("/")
    public String index(Model model){
        // model.addAttribute("cakes", cakeRepo.findByCategory(Category.DESIGNER));
        // return "index";

        List <Cakes> cake = cakeRepo.findByCategory(Category.DESIGNER);
        Collections.shuffle(cake);
        model.addAttribute("cakes",cake);
        return "index";
    }

    @GetMapping("/products")
    public String products(Model model){
        // model.addAttribute("cakes", cakeRepo.findAll());
        // return "products";

        List<Cakes> cakes = cakeRepo.findAll(); //Get all Cakes
        Collections.shuffle(cakes);

        model.addAttribute("cakes",cakes);
        return "products";

    }

    // @GetMapping("/signUp")
    // public String signUp(){
    //     return "signUp";
    // }

    // @GetMapping("/login")
    // public String loginForm(){
    //     return "login";
    // }

    // @PostMapping("/login")
    // public String login(){
    //     return "redirect:/";
    // }

    @GetMapping("/TermsAndCondition")
    public String terms(){
        return "TermsAndCondition";
    }

    @GetMapping("/ProductDescription/{id}")
    public String description(@PathVariable Long id, Model model){
        Cakes cake =cakeRepo.findById(id).orElse(new Cakes());
        model.addAttribute("cake",cake);
        return "ProductDescription";
    }


    @GetMapping("/PrivacyPolicy")
    public String privacy(){
        return "PrivacyPolicy";
    }
  

    @GetMapping("/AddToCart")
    public String addToCart(){
        return "AddToCart";
    }

    @GetMapping("/About")
    public String about(){
        return "About";
    }

    @GetMapping("/contact")
    public String contact(){
        return "contact";
    }

    @GetMapping("/Blackforest")
    public String blackForest(Model model){
        model.addAttribute("cake",cakeRepo.findByCategory(Category.BLACKFOREST));
        return "Blackforest";
    }

      @GetMapping("/Blueberry")
    public String blueberry(Model model){
        model.addAttribute("cake",cakeRepo.findByCategory(Category.BLUEBERRY));
        return "Blueberry";
    }

    @GetMapping("/Butterscotch")
    public String butterscotch(Model model){
        model.addAttribute("cake",cakeRepo.findByCategory(Category.BUTTERSCOTCH));
        return "Butterscotch";
    }

    @GetMapping("/Coffee")
    public String coffee(Model model){
        model.addAttribute("cake", cakeRepo.findByCategory(Category.COFFEE));
        return "Coffee";
    }

    @GetMapping("/Cheese")
    public String cheese(Model model){
        model.addAttribute("cake", cakeRepo.findByCategory(Category.CHEESE));
        return "Cheese";
    }

    @GetMapping("/Designercake")
    public String designer(Model model){
        model.addAttribute("cake",cakeRepo.findByCategory(Category.DESIGNER));
        return "Designercake";
    }

    @GetMapping("/viewcart")
    public String viewCart(){
        return "viewcart";
    }

    @GetMapping("/profile")
    public String profile(){
        return "profile";
    }

    // =================Image================

    @GetMapping("/images/{id}")
    @ResponseBody
    public byte[] getImage(@PathVariable Long id){
        Cakes cakes = cakeRepo.findById(id).orElseThrow();
        return cakes.getCakeImage();
    }

    

}
