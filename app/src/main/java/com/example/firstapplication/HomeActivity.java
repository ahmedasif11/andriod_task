package com.example.firstapplication;

import android.app.Activity;
import android.os.Bundle;
import android.widget.TextView;

public class HomeActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        String name = getIntent().getStringExtra("name");
        TextView greeting = findViewById(R.id.homeGreeting);
        if (name == null || name.isEmpty()) {
            greeting.setText(R.string.home_hello_plain);
        } else {
            greeting.setText(getString(R.string.home_hello, name));
        }
    }
}
