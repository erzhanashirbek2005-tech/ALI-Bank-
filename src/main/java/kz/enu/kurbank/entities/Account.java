package kz.enu.kurbank.entities;

public class Account {
    private int id;
    private String iban;
    private double balance;
    private int customerId;
    private int bankId;

    public Account() {}

    public Account(int id, String iban, double balance, int customerId, int bankId) {
        this.id = id;
        this.iban = iban;
        this.balance = balance;
        this.customerId = customerId;
        this.bankId = bankId;
    }

    public int getId() { return id; }
    public String getIban() { return iban; }
    public double getBalance() { return balance; }
    public int getCustomerId() { return customerId; }
    public int getBankId() { return bankId; }

    public void setId(int id) { this.id = id; }
    public void setIban(String iban) { this.iban = iban; }
    public void setBalance(double balance) { this.balance = balance; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }
    public void setBankId(int bankId) { this.bankId = bankId; }
}