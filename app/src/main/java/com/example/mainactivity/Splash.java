//package com.example.mainactivity;
package com.example.noshnow;
import android.content.Intent;

import android.animation.ObjectAnimator;
import android.os.Handler;
import android.content.SharedPreferences;
import android.widget.ImageView;
import android.os.Bundle;
import android.view.animation.LinearInterpolator;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);
        ImageView foodimg = findViewById(R.id.movingfoodpic);

        //animator moving object
        ObjectAnimator animator = ObjectAnimator.ofFloat(
                foodimg,
                "translationX",
                0f,
                900f);
        animator.setDuration(2500); // animation lasts 2 seconds
        animator.setInterpolator(new LinearInterpolator()); // constant speed
        animator.start();
        new Handler().postDelayed(() -> {
            SharedPreferences prefs = getSharedPreferences("NoshNow", MODE_PRIVATE);
            String saveusername = prefs.getString("user_name", null);
            if (saveusername == null)
            {
                startActivity(new Intent(SplashActivity.this, Login.class));

            }
            else
            {
                //go to main menu, already login
                startActivity(new Intent(SplashActivity.this, MainActivity.class));
            }
            finish(); // destroy splash so user cannot go back to it
        }, 2500);
    }
}