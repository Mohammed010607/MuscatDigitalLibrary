package com.example.miniproject;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class Register extends AppCompatActivity {
    EditText emailEdit, passwordEdit;
    Button registerBtn;
    TextView backToLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.register);

        emailEdit = findViewById(R.id.regEmailEditText);
        passwordEdit = findViewById(R.id.regPasswordEditText);
        registerBtn = findViewById(R.id.registerButton);
        backToLogin = findViewById(R.id.backToLoginText);

        registerBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailEdit.getText().toString();
                String pass = passwordEdit.getText().toString();

                if (email.contains("@") && pass.length() >= 6) {
                    Toast.makeText(Register.this, "Registration Successful", Toast.LENGTH_SHORT).show();
                    finish(); // Go back to login
                } else {
                    Toast.makeText(Register.this, "Invalid Email or Password (min 6 chars)", Toast.LENGTH_SHORT).show();
                }}
        });
        backToLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}