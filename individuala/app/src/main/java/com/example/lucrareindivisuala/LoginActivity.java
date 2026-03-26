package com.example.lucrareindivisuala;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RadioButton;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);


        ImageView imgLogo = findViewById(R.id.imgLogo);
        Button btnLogin = findViewById(R.id.btnLogin);
        RadioButton rbAdmin = findViewById(R.id.rbAdmin);


        try {
            Animation pulseAnim = AnimationUtils.loadAnimation(this, R.anim.pulse);
            if (imgLogo != null) {
                imgLogo.startAnimation(pulseAnim);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        if (btnLogin != null) {
            btnLogin.setOnClickListener(v -> {
                boolean isAdmin = (rbAdmin != null && rbAdmin.isChecked());
                Intent intent = new Intent(this, MainActivity.class);
                intent.putExtra("IS_ADMIN", isAdmin);
                startActivity(intent);
            });
        }
    }
}