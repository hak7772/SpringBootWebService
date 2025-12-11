package org.WoodSite.Controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;


@Controller
public class LogoutController {
    @GetMapping("/logout")
    public String logout() {
        new HomeController();
        return "login";
    }
}
