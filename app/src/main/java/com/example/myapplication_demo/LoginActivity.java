package com.example.myapplication_demo;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import android.content.Intent;
public class LoginActivity extends AppCompatActivity {

    private EditText editTextEmail, editTextPassword;
    private Button buttonLogin;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        editTextEmail = findViewById(R.id.editTextEmail);
        editTextPassword = findViewById(R.id.editTextPassword);
        buttonLogin = findViewById(R.id.buttonLogin);

        buttonLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loginUser ();
            }
        });

    }

    private void loginUser () {
        String email = editTextEmail.getText().toString();
        String password = editTextPassword.getText().toString();

        // Here you would typically check the email and password against stored values
        // For simplicity, we will assume the login is successful if the email is not empty
        if (!email.isEmpty() && !password.isEmpty()) {
            Toast.makeText(this, "Login Successful", Toast.LENGTH_SHORT).show();
            // Navigate to ProductPageActivity
            Intent intent = new Intent(LoginActivity.this, ProductPageActivity.class);
            startActivity(intent);
            finish();
        } else {
            Toast.makeText(this, "Login Failed. Please check your credentials.", Toast.LENGTH_SHORT).show();
        }
    }

}