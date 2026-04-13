package com.example.praktikum6.controller;

import com.example.praktikum6.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@Controller
public class UserController {

    // List temporary untuk menyimpan data mahasiswa [cite: 74]
    private static List<User> listMahasiswa = new ArrayList<>();

    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Mengacu ke login.html [cite: 56, 70]
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username, @RequestParam String password) {
        // Logika login: username admin & password nim
        if ("admin".equals(username) && "20230140079".equals(password)) {
            return "redirect:/home";
        }
        return "login";
    }

    @GetMapping("/home")
    public String homePage(Model model) {
        model.addAttribute("mahasiswa", listMahasiswa);
        model.addAttribute("nimSaya", "20230140079"); // Untuk identitas di footer/header [cite: 75, 106]
        return "home"; // Mengacu ke home.html [cite: 55]
    }

    @GetMapping("/form")
    public String formPage(Model model) {
        model.addAttribute("user", new User());
        return "form"; // Mengacu ke form.html [cite: 54, 85]
    }

    @PostMapping("/save")
    public String saveData(@ModelAttribute User user) {
        listMahasiswa.add(user);
        return "redirect:/home";
    }

    @GetMapping("/logout")
    public String logout() {
        return "redirect:/login";
    }
}