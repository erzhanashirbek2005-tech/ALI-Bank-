package kz.enu.kurbank.controller;

import kz.enu.kurbank.entities.Account;
import kz.enu.kurbank.entities.Customer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class UserDashboardController {

    @Autowired
    private KurBankController apiController;

    @GetMapping("/user/dashboard")
    public String userDashboard(Model model) {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Customer customer = apiController.getCustomerByUsername(username);
        
        if (customer == null) {
            return "redirect:/dashboard"; // перенаправляем админа на админ. панель
        }
        
        List<Account> accounts = apiController.getAccountsByCustomer(customer.getId());
        model.addAttribute("customer", customer);
        model.addAttribute("accounts", accounts);
        return "user_dashboard";
    }

    @PostMapping("/user/account/create")
    public String createAccount() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        Customer customer = apiController.getCustomerByUsername(username);
        if (customer != null) {
            Account newAccount = new Account(0, "KZ00ALIBANK" + (System.currentTimeMillis() % 10000000), 0, customer.getId(), 1);
            apiController.createAccount(newAccount);
        }
        return "redirect:/user/dashboard";
    }

    @PostMapping("/user/transfer")
    public String transfer(@RequestParam int fromAccountId, @RequestParam String toIban, @RequestParam double amount, Model model) {
        try {
            apiController.processTransfer(fromAccountId, toIban, amount);
            // Возвращаем успех через редирект, чтобы Toast-сообщение отобразилось на главной странице клиента.
            return "redirect:/user/dashboard?success=Перевод+на+сумму+" + amount + "+%D0%A2+%D1%83%D1%81%D0%BF%D0%B5%D1%88%D0%BD%D0%BE+%D0%B2%D1%8B%D0%BF%D0%BE%D0%BB%D0%BD%D0%B5%D0%BD!";
        } catch (Exception e) {
            String errorMsg = e.getMessage().replace(" ", "+");
            return "redirect:/user/dashboard?error=" + errorMsg;
        }
    }

    @PostMapping("/user/loan")
    public String requestLoan(@RequestParam int accountId, @RequestParam double amount) {
        try {
            apiController.processLoan(accountId, amount);
            return "redirect:/user/dashboard?success=%D0%9A%D1%80%D0%B5%D0%B4%D0%B8%D1%82+%D0%BD%D0%B0+%D1%81%D1%83%D0%BC%D0%BC%D1%83+" + amount + "+%D0%A2+%D0%BE%D0%B4%D0%BE%D0%B1%D1%80%D0%B5%D0%BD+%D0%B8+%D0%B7%D0%B0%D1%87%D0%B8%D1%81%D0%BB%D0%B5%D0%BD+%D0%BD%D0%B0+%D1%81%D1%87%D0%B5%D1%82!";
        } catch (Exception e) {
            String errorMsg = e.getMessage().replace(" ", "+");
            return "redirect:/user/dashboard?error=" + errorMsg;
        }
    }
}
