package com.example.first_project.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.first_project.model.Address;
import com.example.first_project.repository.AddressRepository;
import com.example.first_project.repository.UserRepository;


@Controller
@RequestMapping("/admin/address")
public class AddressController {
    
    private final AddressRepository addressRepo;
    private final UserRepository userRepo;

    public AddressController(AddressRepository addressRepo, UserRepository userRepo){
        this.addressRepo = addressRepo;
        this.userRepo = userRepo;
    }

    @GetMapping
    public String viewAddress(Model model){
        model.addAttribute("addresses", addressRepo.findAll());
        return "admin/address/viewAddress";
    }

    @GetMapping("/add")
    public String addAddressForm(Model model){
        model.addAttribute("address",new Address());
        model.addAttribute("users", userRepo.findAll());
        return "admin/address/addAddress";
    }

    @PostMapping("/add")
    public String addAddress(@ModelAttribute Address address){
        addressRepo.save(address);
        return "redirect:/admin/address";
    }

    @GetMapping("/update/{id}")
    public String updateAddressForm(@PathVariable Long id, Model model){
        Address address = addressRepo.findById(id).orElse(new Address());
        model.addAttribute("address", address);
        model.addAttribute("users", userRepo.findAll());
        return "admin/address/updateAddress";
    }

    @PostMapping("/update")
    public String updateAddress(@ModelAttribute Address address){
        addressRepo.save(address);
        return "redirect:/admin/address";
    }

    @GetMapping("/delete/{id}")
    public String deleteAddress(@PathVariable Long id){
        addressRepo.deleteById(id);
        return "redirect:/admin/address";
    }
}
