package com.example.firstapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class LoginActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button loginButton = findViewById(R.id.loginButton);
        TextView googleButton = findViewById(R.id.googleButton);
        TextView signUpLink = findViewById(R.id.signUpLink);

        loginButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = emailInput.getText().toString();
                String password = passwordInput.getText().toString();
                Log.d("NorthLogin", "email=" + email + " password=" + password);
                openHome(nameFromEmail(email));
            }
        });

        googleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("NorthLogin", "Google button clicked");
                openHome(nameFromEmail(emailInput.getText().toString()));
            }
        });

        signUpLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, SignupActivity.class));
            }
        });
    }

    private void openHome(String name) {
        Intent home = new Intent(this, HomeActivity.class);
        home.putExtra("name", name);
        startActivity(home);
    }

    private String nameFromEmail(String email) {
        String name = email.trim();
        int at = name.indexOf("@");
        if (at > 0) {
            name = name.substring(0, at);
        }
        return name;
    }
}
