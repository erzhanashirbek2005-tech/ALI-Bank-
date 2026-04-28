package kz.enu.kurbank.controller;

import kz.enu.kurbank.entities.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {

    @Autowired
    private InMemoryUserDetailsManager userDetailsManager;

    @Autowired
    private KurBankController apiController;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/login")
    public String showLoginForm() {
        return "login";
    }

    @GetMapping("/register")
    public String showRegistrationForm() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(@RequestParam String username,
                                      @RequestParam String password,
                                      @RequestParam String fullName,
                                      @RequestParam String phone,
                                      Model model) {
        if (userDetailsManager.userExists(username)) {
            model.addAttribute("error", "Пользователь с таким логином уже существует");
            return "register";
        }

        userDetailsManager.createUser(User.withUsername(username)
                .password(passwordEncoder.encode(password))
                .roles("USER")
                .build());

        // Создаем клиента в системе
        apiController.createCustomerWithUsername(fullName, phone, username);

        return "redirect:/login";
    }
}
