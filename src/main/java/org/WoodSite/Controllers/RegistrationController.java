package org.WoodSite.Controllers;

import org.WoodSite.Entity.User;
import org.WoodSite.Services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegistrationController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("user", new User());
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam(defaultValue = "ROLE_USER") String role,
            Model model
    ) {
        // Проверка на существование пользователя
        if (userService.usernameExists(username)) {
            model.addAttribute("error", "Пользователь с таким логином уже существует!");
            return "register";
        }

        // Создание нового пользователя
        userService.createUser(username, password, role);

        return "redirect:/login?registered=true";
    }
}
