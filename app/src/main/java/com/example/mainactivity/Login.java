package com.example.noshnow;
import android.content.SharedPreferences;
import android.content.Intent;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;

import com.example.mainactivity.Signup;


//handling user login by saving the login credentials to shared preferences
public class LoginActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        
        EditText etphone = findViewById(R.id.loginphone);
        Button btnlogin = findViewById(R.id.loginpress);
        Button btngoto_signup = findViewById(R.id.newuserclickhere);
        EditText etpassword= findViewById(R.id.loginpassword);

        btngoto_signup.setOnClickListener(view ->{

            //navigate to signup
            startActivity(new Intent(LoginActivity.this, Signup.class));
            finish();
        });

        btnlogin.setOnClickListener(view -> {
            String password = etpassword.getText().toString().trim();
            String phone = etphone.getText().toString().trim();

            if (password.isEmpty() || phone.isEmpty()) {
                Toast.makeText(this, "Please fill all input fields", Toast.LENGTH_SHORT).show();
                return;
            }
            SharedPreferences prefs = getSharedPreferences("NoshNow", MODE_PRIVATE);
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("UserPhone", phone); //saving both
            editor.putString("UserPassword", password);
            editor.commit();

            //navigate to main
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        });
    }
}