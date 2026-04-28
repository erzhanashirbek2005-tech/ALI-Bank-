package kz.enu.kurbank.entities;

public class Loan {
    private int id;
    private int customerId;
    private int accountId;
    private double amount;
    private String issueDate;

    public Loan() {}

    public Loan(int id, int customerId, int accountId, double amount, String issueDate) {
        this.id = id;
        this.customerId = customerId;
        this.accountId = accountId;
        this.amount = amount;
        this.issueDate = issueDate;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCustomerId() { return customerId; }
    public void setCustomerId(int customerId) { this.customerId = customerId; }

    public int getAccountId() { return accountId; }
    public void setAccountId(int accountId) { this.accountId = accountId; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getIssueDate() { return issueDate; }
    public void setIssueDate(String issueDate) { this.issueDate = issueDate; }
}
