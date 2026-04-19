package com.erp.erp.controller;

import org.springframework.web.bind.annotation.*;
import com.erp.erp.model.Login;
import java.util.List;
import java.util.ArrayList;

@RestController
public class LoginController {

    List<Login> users = new ArrayList<>();

    // 🔐 LOGIN API
    @PostMapping("/login")
    public String login(@RequestBody Login login) {

        if(login.getUsername().equals("admin") && login.getPassword().equals("1234")) {
            return "Login Successful";
        } else {
            return "Invalid Credentials";
        }
    }

    // ➕ ADD USER
    @PostMapping("/users")
    public String addUser(@RequestBody Login login) {
        users.add(login);
        return "User Added";
    }

    // 📄 GET USERS
    @GetMapping("/users")
    public List<Login> getUsers() {
        return users;
    }

    // ✏️ UPDATE USER
    @PutMapping("/users/{index}")
    public String updateUser(@PathVariable int index, @RequestBody Login login) {

        if(index >= 0 && index < users.size()) {
            users.set(index, login);
            return "User Updated";
        } else {
            return "User Not Found";
        }
    }

    // ❌ DELETE USER
    @DeleteMapping("/users/{index}")
    public String deleteUser(@PathVariable int index) {

        if(index >= 0 && index < users.size()) {
            users.remove(index);
            return "User Deleted";
        } else {
            return "User Not Found";
        }
    }
}