package com.example.first_project.controller;

import java.util.List;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.first_project.model.Address;
import com.example.first_project.model.Users;
import com.example.first_project.repository.AddressRepository;
import com.example.first_project.repository.UserRepository;

@Controller
@RequestMapping("/address")
public class UserAddressController {

    private final AddressRepository addressRepository;
    private final UserRepository userRepository;


    public UserAddressController(AddressRepository addressRepository, UserRepository userRepository){
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    // show all the addresses for the logged-in user

    @GetMapping
    public String viewAddresses(Model model){

        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();

        List<Address> addresses = addressRepository.findAllByUser(user);
        model.addAttribute("address",addresses);
        return "address";

    }

    // show Add address form

    @GetMapping("/add")
    public String addAddressForm(Model model){
        model.addAttribute("address", new Address());
        
        return "addAddress";
    }

    //save new address
    @PostMapping("/add")
    public String saveAddress(@ModelAttribute Address address){
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();
        Users user = userRepository.findByUsername(username).orElseThrow();
        
        address.setUser(user);
        addressRepository.save(address);

        return "redirect:/address";
    }


    // Delete Address
    @PostMapping("/delete/{id}")
    public String deleteAddress(@PathVariable Long id){
        addressRepository.deleteById(id);
        return "redirect:/address";
    }

    
}
