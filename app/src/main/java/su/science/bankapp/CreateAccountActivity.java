package su.science.bankapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CreateAccountActivity extends AppCompatActivity {
    
    private EditText etAccountName;
    private Spinner spinnerCurrency;
    private Button btnCreateAccount;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_create_account);
        
        etAccountName = findViewById(R.id.etAccountName);
        spinnerCurrency = findViewById(R.id.spinnerCurrency);
        btnCreateAccount = findViewById(R.id.btnCreateAccount);
        
        // Настройка спиннера валют
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.currencies_array, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerCurrency.setAdapter(adapter);
        
        btnCreateAccount.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String accountName = etAccountName.getText().toString().trim();
                String currency = spinnerCurrency.getSelectedItem().toString();
                
                if (accountName.isEmpty()) {
                    Toast.makeText(CreateAccountActivity.this, 
                            "Введите название счета", Toast.LENGTH_SHORT).show();
                    return;
                }
                
                Intent resultIntent = new Intent();
                resultIntent.putExtra("accountName", accountName);
                resultIntent.putExtra("currency", currency);
                setResult(RESULT_OK, resultIntent);
                finish();
            }
        });
    }
}