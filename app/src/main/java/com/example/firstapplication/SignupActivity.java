package com.example.firstapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class SignupActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        EditText nameInput = findViewById(R.id.nameInput);
        EditText emailInput = findViewById(R.id.emailInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        EditText confirmPasswordInput = findViewById(R.id.confirmPasswordInput);
        Button signUpButton = findViewById(R.id.signUpButton);
        TextView formMessage = findViewById(R.id.formMessage);
        TextView googleButton = findViewById(R.id.googleButton);
        TextView logInLink = findViewById(R.id.logInLink);

        signUpButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = nameInput.getText().toString();
                String email = emailInput.getText().toString();
                String password = passwordInput.getText().toString();
                String confirmPassword = confirmPasswordInput.getText().toString();

                if (!password.equals(confirmPassword)) {
                    formMessage.setText(R.string.passwords_do_not_match);
                    formMessage.setVisibility(View.VISIBLE);
                    return;
                }

                formMessage.setVisibility(View.GONE);
                Log.d("NorthSignup", "name=" + name + " email=" + email + " password=" + password);
                Intent home = new Intent(SignupActivity.this, HomeActivity.class);
                home.putExtra("name", name.trim());
                startActivity(home);
            }
        });

        googleButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Log.d("NorthSignup", "Google button clicked");
                Intent home = new Intent(SignupActivity.this, HomeActivity.class);
                home.putExtra("name", nameInput.getText().toString().trim());
                startActivity(home);
            }
        });

        logInLink.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
