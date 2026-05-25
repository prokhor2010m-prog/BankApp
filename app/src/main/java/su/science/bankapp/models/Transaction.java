package su.science.bankapp.models;

import java.util.Date;

public class Transaction {
    private String id;
    private String accountNumber;
    private String type; // "ПОКУПКА", "ПОПОЛНЕНИЕ", "ПЕРЕВОД"
    private double amount;
    private String description;
    private Date date;
    private String merchant;
    
    public Transaction(String id, String accountNumber, String type, 
                      double amount, String description, Date date, String merchant) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.date = date;
        this.merchant = merchant;
    }
    
    // Геттеры
    public String getId() { return id; }
    public String getAccountNumber() { return accountNumber; }
    public String getType() { return type; }
    public double getAmount() { return amount; }
    public String getDescription() { return description; }
    public Date getDate() { return date; }
    public String getMerchant() { return merchant; }
}