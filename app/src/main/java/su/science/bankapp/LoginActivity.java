package su.science.bankapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    
    private EditText etPhoneNumber, etPassword;
    private Button btnLogin;
    
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        
        etPhoneNumber = findViewById(R.id.etPhoneNumber);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        
        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String phone = etPhoneNumber.getText().toString().trim();
                String password = etPassword.getText().toString().trim();
                
                if (phone.isEmpty() || password.isEmpty()) {
                    Toast.makeText(LoginActivity.this, 
                            "Заполните все поля", Toast.LENGTH_SHORT).show();
                } else if (phone.length() != 11) {
                    Toast.makeText(LoginActivity.this, 
                            "Номер телефона должен содержать 11 цифр", Toast.LENGTH_SHORT).show();
                } else {
                    // В реальном приложении здесь должна быть проверка с сервером
                    Intent intent = new Intent(LoginActivity.this, AccountsActivity.class);
                    intent.putExtra("phone", phone);
                    startActivity(intent);
                    finish();
                }
            }
        });
    }
}