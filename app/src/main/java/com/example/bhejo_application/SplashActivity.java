package com.example.bhejo_application;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.io.File;

public class SplashActivity extends AppCompatActivity {

    //Variable
    private File storage;
    private String[] allPath;

    ImageView appLogo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_splash);


        //Animation
        appLogo = findViewById(R.id.appLogo);
        appLogo.animate().alpha(1f).setDuration(1000);

        //Load data here
        allPath = StorageUtil.getStorageDirectories(this);

        for (String path: allPath) {
            storage = new File(path);
            System.out.println(storage);
            Method.load_Directory_Files(storage);
        }

        //Route
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(SplashActivity.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        },1200);
    }
}
