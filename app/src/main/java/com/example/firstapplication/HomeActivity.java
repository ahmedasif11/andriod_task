package com.example.firstapplication;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.core.content.ContextCompat;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.CredentialManager;
import androidx.credentials.CredentialManagerCallback;
import androidx.credentials.exceptions.ClearCredentialException;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class HomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        String name = signedInName();
        if (name == null || name.isEmpty()) {
            name = getIntent().getStringExtra("name");
        }
        TextView greeting = findViewById(R.id.homeGreeting);
        if (name == null || name.isEmpty()) {
            greeting.setText(R.string.home_hello_plain);
        } else {
            greeting.setText(getString(R.string.home_hello, name));
        }

        Button logoutButton = findViewById(R.id.logoutButton);
        logoutButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                logOut();
            }
        });
    }

    private String signedInName() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            return null;
        }
        String name = user.getDisplayName();
        if (name != null && !name.trim().isEmpty()) {
            return name.trim();
        }
        String email = user.getEmail();
        if (email != null && !email.trim().isEmpty()) {
            return email.trim();
        }
        return null;
    }

    private void logOut() {
        FirebaseAuth.getInstance().signOut();
        CredentialManager.create(this).clearCredentialStateAsync(
                new ClearCredentialStateRequest(),
                null,
                ContextCompat.getMainExecutor(this),
                new CredentialManagerCallback<Void, ClearCredentialException>() {
                    @Override
                    public void onResult(Void result) {
                        openLogin();
                    }

                    @Override
                    public void onError(ClearCredentialException error) {
                        openLogin();
                    }
                }
        );
    }

    private void openLogin() {
        if (isFinishing() || isDestroyed()) {
            return;
        }
        Intent login = new Intent(HomeActivity.this, LoginActivity.class);
        login.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(login);
    }
}
