package com.example.first_project.controller;

import java.io.IOException;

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

import com.example.first_project.model.Cakes;
import com.example.first_project.model.enums.Category;
import com.example.first_project.repository.CakeRepository;


@Controller
@RequestMapping("/admin/cake") //getMapping and postmapping ke liye fixed url
public class CakeController {
    
    private final CakeRepository cakeRepo;

    public CakeController(CakeRepository cakeRepo){
        this.cakeRepo = cakeRepo;
    }

    @GetMapping
    public String viewCake(Model model){
        model.addAttribute("cake", cakeRepo.findAll());
        return "admin/cake/viewCake";
    }

    @GetMapping("/addCake")
    public String addCakeForm(Model model){
        model.addAttribute("cakes",new Cakes());
        model.addAttribute("categories", Category.values());
        return "admin/cake/addCake";
    }

    @PostMapping("/addCake")
    public String addCakeForm(@ModelAttribute Cakes cakes, @RequestParam("imageFile") MultipartFile imageFile) throws IOException{
        
        if(!imageFile.isEmpty()){
            cakes.setCakeImage(imageFile.getBytes());
        }

        cakeRepo.save(cakes);
        return "redirect:/admin/cake";
    }

    @GetMapping("/image/{id}")
    @ResponseBody
    public byte[] getImage(@PathVariable Long id){
        Cakes cakes = cakeRepo.findById(id).orElseThrow();
        return cakes.getCakeImage();
    }

    @GetMapping("/updateCake/{id}")
    public String updateCakeForm(@PathVariable Long id, Model model){

        Cakes cakes = cakeRepo.findById(id).orElse(new Cakes());
        model.addAttribute("cakes",cakes);
        model.addAttribute("categories", Category.values());
        return "admin/cake/updateCake";
    }

    @PostMapping("/updateCake")
    public String updateCake(@ModelAttribute Cakes cakes, @RequestParam("imageFile") MultipartFile imageFile) throws IOException{

        if(!imageFile.isEmpty()){
            cakes.setCakeImage(imageFile.getBytes());
        }
        cakeRepo.save(cakes);
        return "redirect:/admin/cake";
    }

    @GetMapping("deleteCake/{id}")
    public String deleteCake(@PathVariable Long id){
        cakeRepo.deleteById(id);
        return "redirect:/admin/cake";
    }


}
