package su.science.bankapp.models;

public class User {
    private String phoneNumber;
    private String password;
    private String fullName;
    
    public User(String phoneNumber, String password, String fullName) {
        this.phoneNumber = phoneNumber;
        this.password = password;
        this.fullName = fullName;
    }
    
    public String getPhoneNumber() { return phoneNumber; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
}