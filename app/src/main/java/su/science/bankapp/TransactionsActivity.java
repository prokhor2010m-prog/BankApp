package su.science.bankapp;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import su.science.bankapp.adapters.TransactionsAdapter;
import su.science.bankapp.models.Transaction;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class TransactionsActivity extends AppCompatActivity {
    
    private RecyclerView rvTransactions;
    private TransactionsAdapter adapter;
    private List<Transaction> transactionList = new ArrayList<>();
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transactions);
        
        rvTransactions = findViewById(R.id.rvTransactions);
        
        // Инициализация списка транзакций
        initTransactions();
        
        // Настройка RecyclerView
        adapter = new TransactionsAdapter(transactionList);
        rvTransactions.setLayoutManager(new LinearLayoutManager(this));
        rvTransactions.setAdapter(adapter);
    }
    
    private void initTransactions() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd.MM.yyyy HH:mm", Locale.getDefault());
        
        transactionList.add(new Transaction("1", "40817810099910004312", 
                "ПОКУПКА", -2500.00, "Оплата в супермаркете", 
                new Date(System.currentTimeMillis() - 86400000), "Магнит"));
        
        transactionList.add(new Transaction("2", "40817810099910004312", 
                "ПОПОЛНЕНИЕ", 50000.00, "Зачисление зарплаты", 
                new Date(System.currentTimeMillis() - 172800000), "ООО Ромашка"));
        
        transactionList.add(new Transaction("3", "40817810099910004312", 
                "ПОКУПКА", -1500.50, "Оплата бензина", 
                new Date(System.currentTimeMillis() - 259200000), "Лукойл"));
        
        transactionList.add(new Transaction("4", "40817810099910004313", 
                "ПОПОЛНЕНИЕ", 1000.00, "Обмен валюты", 
                new Date(System.currentTimeMillis() - 345600000), "Банк"));
    }
}