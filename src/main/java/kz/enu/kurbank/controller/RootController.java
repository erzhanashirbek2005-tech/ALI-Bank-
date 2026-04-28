package kz.enu.kurbank.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.view.RedirectView;
import org.springframework.beans.factory.annotation.Autowired;

@Controller
public class RootController {

    @Autowired
    private KurBankController apiController;

    @GetMapping("/")
    public RedirectView redirectToApi() {
        return new RedirectView("/user/dashboard");
    }

    @GetMapping("/dashboard")
    public String dashboard(Model model) {
        model.addAttribute("customers", apiController.getCustomers());
        model.addAttribute("loans", apiController.getLoans());
        return "dashboard"; // points to templates/dashboard.html
    }
}
