package kz.enu.kurbank.entities;

public class Customer {
    private int id;
    private String fullName;
    private String phone;
    private String username;

    public Customer() {}

    public Customer(int id, String fullName, String phone) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
    }

    public Customer(int id, String fullName, String phone, String username) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.username = username;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public String getPhone() { return phone; }
    public String getUsername() { return username; }

    public void setId(int id) { this.id = id; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setUsername(String username) { this.username = username; }
}