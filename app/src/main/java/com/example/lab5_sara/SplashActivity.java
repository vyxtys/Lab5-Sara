package com.example.lab5_sara;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import com.example.lab5_sara.R;

public class SplashActivity extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler().postDelayed(() -> {

            startActivity(
                    new Intent(
                            SplashActivity.this,
                            com.example.lab5_sara.MainActivity.class));

            finish();

        }, 2000);
    }
}