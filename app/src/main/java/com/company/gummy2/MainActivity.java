package com.company.gummy2;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    Animation topAnim, bottomAnim;
    ImageView logo;
    TextView slogan;

    private static  final int SPLASH_TIME_OUT=2000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        topAnim= AnimationUtils.loadAnimation(this,R.anim.top_animation);
        bottomAnim= AnimationUtils.loadAnimation(this,R.anim.bottom_animation);


        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {

                initializeApp();
            }
        }, SPLASH_TIME_OUT);
    }

    private void initializeApp() {

        Intent intent = new Intent(MainActivity.this, login_page.class);
        startActivity(intent);

        finish();

        logo=findViewById(R.id.logo);
        slogan=findViewById(R.id.slogan);

        logo.setAnimation(topAnim);
        slogan.setAnimation(bottomAnim);
    }
}
