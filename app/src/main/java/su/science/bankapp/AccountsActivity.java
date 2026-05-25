package su.science.bankapp;

import su.science.bankapp.CreateAccountActivity;
import su.science.bankapp.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import su.science.bankapp.adapters.AccountsAdapter;
import su.science.bankapp.TransactionsActivity;
import su.science.bankapp.models.Account;
import java.util.ArrayList;
import java.util.List;

public class AccountsActivity extends AppCompatActivity {
    
    private RecyclerView rvAccounts;
    private Button btnNewAccount, btnTransactions;
    private TextView tvWelcome;
    private AccountsAdapter adapter;
    private List<Account> accountList = new ArrayList<>();
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_accounts);
        
        rvAccounts = findViewById(R.id.rvAccounts);
        btnNewAccount = findViewById(R.id.btnNewAccount);
        btnTransactions = findViewById(R.id.btnTransactions);
        tvWelcome = findViewById(R.id.tvWelcome);
        
        // Получаем номер телефона из LoginActivity
        String phone = getIntent().getStringExtra("phone");
        tvWelcome.setText("Добро пожаловать, " + phone);
        
        // Инициализация списка счетов (в реальном приложении данные с сервера)
        initAccounts();
        
        // Настройка RecyclerView
        adapter = new AccountsAdapter(accountList, new AccountsAdapter.OnAccountClickListener() {
            @Override
            public void onAccountClick(Account account) {
                // Здесь можно перейти к деталям счета
                Toast.makeText(AccountsActivity.this,
                        "Выбран счет: " + account.getAccountNumber(), 
                        Toast.LENGTH_SHORT).show();
            }
        });
        
        rvAccounts.setLayoutManager(new LinearLayoutManager(this));
        rvAccounts.setAdapter(adapter);
        
        btnNewAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AccountsActivity.this, CreateAccountActivity.class);
                startActivityForResult(intent, 1);
            }
        });
        
        btnTransactions.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(AccountsActivity.this, TransactionsActivity.class);
                startActivity(intent);
            }
        });
    }
    
    private void initAccounts() {
        accountList.add(new Account("40817810099910004312", "Основной рублевый", 
                150000.50, "RUB", "15.01.2023"));
        accountList.add(new Account("40817810099910004313", "Долларовый", 
                5000.00, "USD", "20.03.2023"));
        accountList.add(new Account("40817810099910004314", "Накопительный", 
                75000.00, "RUB", "10.05.2023"));
    }
    
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK && data != null) {
            String accountName = data.getStringExtra("accountName");
            String currency = data.getStringExtra("currency");
            
            // Генерация номера счета (в реальном приложении на сервере)
            String newAccountNumber = "40817810" + System.currentTimeMillis() % 10000000;
            
            Account newAccount = new Account(newAccountNumber, accountName, 
                    0.0, currency, "Сегодня");
            accountList.add(newAccount);
            adapter.notifyDataSetChanged();
            
            Toast.makeText(this, "Новый счет открыт успешно!", Toast.LENGTH_SHORT).show();
        }
    }
}