package kz.enu.kurbank.controller;

import kz.enu.kurbank.entities.Account;
import kz.enu.kurbank.entities.Bank;
import kz.enu.kurbank.entities.Customer;
import kz.enu.kurbank.entities.Loan;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@RestController
@RequestMapping("/api")
public class KurBankController {

    private final Map<Integer, Bank> banks = new HashMap<>();
    private final Map<Integer, Customer> customers = new HashMap<>();
    private final Map<Integer, Account> accounts = new HashMap<>();
    private final Map<Integer, Loan> loans = new HashMap<>();
    private final AtomicInteger customerIdGenerator = new AtomicInteger(1);
    private final AtomicInteger loanIdGenerator = new AtomicInteger(1);

    public KurBankController() {
        // ✅ DEMO DATA (KurBank)
        banks.put(1, new Bank(1, "KurBank", "Astana"));

        customers.put(1, new Customer(1, "Demo Customer", "+7-700-000-00-00"));

        accounts.put(1, new Account(1, "KZ00KURBANK000000000001", 150000, 1, 1));
    }

    // 1) Test
    @GetMapping("/test")
    public String test() {
        return "KurBank API is working!";
    }

    // 2) GET all banks
    @GetMapping("/banks")
    public List<Bank> getBanks() {
        return new ArrayList<>(banks.values());
    }

    // 3) GET bank by id
    @GetMapping("/banks/{id}")
    public ResponseEntity<Bank> getBankById(@PathVariable int id) {
        Bank bank = banks.get(id);
        if (bank == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(bank);
    }

    // 4) POST create bank (RequestParam)
    @PostMapping("/banks")
    public ResponseEntity<Bank> createBank(@RequestParam String name,
                                           @RequestParam String city) {
        int newId = nextId(banks.keySet());
        Bank bank = new Bank(newId, name, city);
        banks.put(newId, bank);
        return ResponseEntity.status(HttpStatus.CREATED).body(bank);
    }

    // 5) GET all customers
    @GetMapping("/customers")
    public List<Customer> getCustomers() {
        return new ArrayList<>(customers.values());
    }

    // 6) POST create customer (RequestParam)
    @PostMapping("/customers")
    public ResponseEntity<Customer> createCustomer(@RequestParam String fullName,
                                                   @RequestParam String phone) {
        return createCustomerWithUsername(fullName, phone, null);
    }

    public ResponseEntity<Customer> createCustomerWithUsername(String fullName, String phone, String username) {
        if (fullName == null || fullName.trim().isEmpty() || phone == null || phone.trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }
        int newId = customerIdGenerator.getAndIncrement();
        Customer customer = new Customer(newId, fullName.trim(), phone.trim(), username);
        customers.put(newId, customer);
        return ResponseEntity.status(HttpStatus.CREATED).body(customer);
    }

    public Customer getCustomerByUsername(String username) {
        return customers.values().stream()
                .filter(c -> username.equals(c.getUsername()))
                .findFirst().orElse(null);
    }

    public void processTransfer(int fromAccountId, String toIban, double amount) throws Exception {
        Account fromAccount = accounts.get(fromAccountId);
        if (fromAccount == null) throw new Exception("Счет не найден");
        if (fromAccount.getBalance() < amount) throw new Exception("Недостаточно средств");

        Account toAccount = accounts.values().stream()
                .filter(a -> a.getIban().equals(toIban))
                .findFirst().orElseThrow(() -> new Exception("Получатель не найден"));

        fromAccount.setBalance(fromAccount.getBalance() - amount);
        toAccount.setBalance(toAccount.getBalance() + amount);
    }

    public void processLoan(int accountId, double amount) throws Exception {
        if (amount <= 0 || amount > 5000000) throw new Exception("Недопустимая сумма кредита");
        Account account = accounts.get(accountId);
        if (account == null) throw new Exception("Счет не найден");

        // В рамках примера кредит зачисляется сразу на баланс (как одобренный займ).
        account.setBalance(account.getBalance() + amount);
        
        int loanId = loanIdGenerator.getAndIncrement();
        Loan loan = new Loan(loanId, account.getCustomerId(), accountId, amount, new java.util.Date().toString());
        loans.put(loanId, loan);
    }

    public List<Loan> getLoans() {
        return new ArrayList<>(loans.values());
    }

    // 7) POST create account (RequestBody JSON)
    @PostMapping("/accounts")
    public ResponseEntity<?> createAccount(@RequestBody Account account) {

        if (!customers.containsKey(account.getCustomerId())) {
            return ResponseEntity.badRequest().body("Customer not found: " + account.getCustomerId());
        }
        if (!banks.containsKey(account.getBankId())) {
            return ResponseEntity.badRequest().body("Bank not found: " + account.getBankId());
        }

        int newId = nextId(accounts.keySet());
        account.setId(newId);
        accounts.put(newId, account);

        return ResponseEntity.status(HttpStatus.CREATED).body(account);
    }

    // 8) GET accounts by customerId
    @GetMapping("/accounts/by-customer")
    public List<Account> getAccountsByCustomer(@RequestParam int customerId) {
        List<Account> result = new ArrayList<>();
        for (Account a : accounts.values()) {
            if (a.getCustomerId() == customerId) result.add(a);
        }
        return result;
    }

    private int nextId(Set<Integer> ids) {
        return ids.stream().max(Integer::compareTo).orElse(0) + 1;
    }
}