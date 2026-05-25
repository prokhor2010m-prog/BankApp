package su.science.bankapp.models;

import java.io.Serializable;

public class Account implements Serializable {
    private String accountNumber;
    private String accountName;
    private double balance;
    private String currency;
    private String openDate;
    
    public Account(String accountNumber, String accountName, 
                   double balance, String currency, String openDate) {
        this.accountNumber = accountNumber;
        this.accountName = accountName;
        this.balance = balance;
        this.currency = currency;
        this.openDate = openDate;
    }
    
    // Геттеры и сеттеры
    public String getAccountNumber() { return accountNumber; }
    public String getAccountName() { return accountName; }
    public double getBalance() { return balance; }
    public String getCurrency() { return currency; }
    public String getOpenDate() { return openDate; }
    
    public void setBalance(double balance) { this.balance = balance; }
}