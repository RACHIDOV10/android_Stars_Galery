package com.example.starsgallery.ui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.example.starsgallery.R;

public class SplashActivity extends AppCompatActivity {

    private ImageView logo;
    private static final int SPLASH_DURATION = 5000; // 5 secondes

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        logo = findViewById(R.id.logo);

        // Animation séquentielle améliorée
        logo.animate()
                .rotation(360f).setDuration(2000)
                .withEndAction(() -> {
                    logo.animate()
                            .scaleX(0.5f).scaleY(0.5f).setDuration(1000)
                            .withEndAction(() -> {
                                logo.animate()
                                        .translationYBy(500f).alpha(0f).setDuration(2000);
                            });
                });

        // Redirection après délai
        new Handler().postDelayed(() -> {
            startActivity(new Intent(SplashActivity.this, ListActivity.class));
            finish();
        }, SPLASH_DURATION);
    }
}