package com.example.first_project.controller;


import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


import com.example.first_project.model.Users;
import com.example.first_project.repository.UserRepository;

@Controller
@RequestMapping("/admin/users")
public class UserController {

    private final UserRepository userRepo;

    public UserController(UserRepository userRepo){
        this.userRepo = userRepo;
    }

    // Display all users
    @GetMapping
    public String viewUsers(Model model){

        model.addAttribute("users",userRepo.findAll());
        return "admin/user/viewUser";
    }

    // Show form to add a new user
    @GetMapping("/addUser")
    public String addUserForm(Model model){

        model.addAttribute("user",new Users());
        return "admin/user/addUser";
    }

    // Handle form submission for adding a new user
    @PostMapping("/addUser")
    public String addUser(@ModelAttribute Users users){

        // if(!imageFile.isEmpty()){
        //     users.setUserImage(imageFile.getBytes());
        // }
        userRepo.save(users);
        return "redirect:/admin/users";
    }

    // @GetMapping("/image/{id}")
    // @ResponseBody
    // public byte[] getImage(@PathVariable Long id){
    //     Users users = userRepo.findById(id).orElseThrow();
    //     return users.getUserImage();
    // }


    // show form to update existing user
    @GetMapping("/updateUser/{id}")
    public String updateUserForm(@PathVariable Long id, Model model){

        Users users = userRepo.findById(id).orElseThrow();
        model.addAttribute("user", users);

        return "admin/user/updateUser"; //as per folder structure

    }

    @PostMapping("/updateUser")
    public String updateUser(@ModelAttribute  Users users){

        // if(!imageFile.isEmpty()){
        //     users.setUserImage(imageFile.getBytes());
        // }
        userRepo.save(users);

        return "redirect:/admin/users";
    }

    @GetMapping("/deleteUser/{id}")
    public String deleteUser(@PathVariable Long id){
        userRepo.deleteById(id);
        return "redirect:/admin/users";
    }
    
}
