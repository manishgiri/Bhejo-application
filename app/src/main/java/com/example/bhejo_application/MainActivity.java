package com.example.bhejo_application;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;

import android.Manifest;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Toast;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.tabs.TabLayout;

public class MainActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    //Variable
    static final float END_SCALE = 0.7f;

    TabLayout tabLayout;
    ViewPager viewPager;
    ImageView hamburger;
    RelativeLayout homeScreen;
    Button btRequest, btCheck;

    //Drawer Menu
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    static final int REQUEST_CODE = 123;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btRequest = findViewById(R.id.bt_request);
        btCheck = findViewById(R.id.bt_check);
        btRequest.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (ContextCompat.checkSelfPermission(MainActivity.this,
                        Manifest.permission.BLUETOOTH) +
                        ContextCompat.checkSelfPermission(MainActivity.this,
                                Manifest.permission.READ_EXTERNAL_STORAGE)+
                        ContextCompat.checkSelfPermission(MainActivity.this,
                                Manifest.permission.ACCESS_MEDIA_LOCATION)!=
                        PackageManager.PERMISSION_GRANTED) {
                    if (ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                            Manifest.permission.BLUETOOTH) ||
                            ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                                    Manifest.permission.READ_EXTERNAL_STORAGE)||
                            ActivityCompat.shouldShowRequestPermissionRationale(MainActivity.this,
                                    Manifest.permission.ACCESS_MEDIA_LOCATION)) {
                        AlertDialog.Builder builder = new AlertDialog.Builder(
                                MainActivity.this

                        );
                        builder.setTitle("Grant Permissions");
                        builder.setMessage("Bluetooth,Storage and files");
                        builder.setPositiveButton("ok", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                ActivityCompat.requestPermissions(
                                        MainActivity.this,
                                        new String[]{
                                                Manifest.permission.BLUETOOTH,
                                                Manifest.permission.READ_EXTERNAL_STORAGE,
                                                Manifest.permission.ACCESS_MEDIA_LOCATION

                                        },
                                        REQUEST_CODE
                                );
                            }
                        });
                        builder.setNegativeButton("Cancel", null);
                        AlertDialog alertDialog = builder.create();
                        alertDialog.show();

                    } else {
                        ActivityCompat.requestPermissions(
                                MainActivity.this,
                                new String[]{
                                        Manifest.permission.BLUETOOTH,
                                        Manifest.permission.READ_EXTERNAL_STORAGE,
                                        Manifest.permission.ACCESS_MEDIA_LOCATION
                                },
                                REQUEST_CODE
                        );

                    }


                } else {
                    Toast.makeText(getApplicationContext(),
                            "Permission granted",
                            Toast.LENGTH_SHORT).show();
                }
            }
        });
        btCheck.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setAction(Settings.ACTION_APPLICATION_DETAILS_SETTINGS);
                Uri uri = Uri.fromParts("package",
                        getPackageName(), null);
                intent.setData(uri);
                startActivity(intent);
            }

        });







        //Hooks
        homeScreen = findViewById(R.id.home_screen);

        //Tab Layout Hooks
        tabLayout = (TabLayout) findViewById(R.id.tabLayout);
        viewPager = (ViewPager) findViewById(R.id.viewPager);

        //Menu Hooks
        drawerLayout = findViewById(R.id.drawer_layout);
        navigationView = findViewById(R.id.navigation_view);
        hamburger = findViewById(R.id.hamburger);



        navigationDrawer();

        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);

        final TabAdapter adapter = new TabAdapter(this, getSupportFragmentManager(), tabLayout.getTabCount());
        viewPager.setAdapter(adapter);

        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
                tab.getIcon().setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);

                switch (tab.getPosition()) {
                    case 1:
                        tabLayout.getTabAt(1).setIcon(R.drawable.folder);
                        tab.getIcon().setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
                        break;
                    case 2:
                        tabLayout.getTabAt(2).setIcon(R.drawable.video);
                        tab.getIcon().setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
                        break;
                    case 3:
                        tabLayout.getTabAt(3).setIcon(R.drawable.image);
                        tab.getIcon().setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
                        break;
                    case 5:
                        tabLayout.getTabAt(5).setIcon(R.drawable.music);
                        tab.getIcon().setColorFilter(Color.WHITE, PorterDuff.Mode.SRC_IN);
                        break;
                    default:
                        break;
                }

            }

            @Override
            public void onTabUnselected(TabLayout.Tab tab) {
                tab.getIcon().setColorFilter(Color.parseColor("#DCDCDC"), PorterDuff.Mode.SRC_IN);
                switch (tab.getPosition()) {
                    case 1:
                        tabLayout.getTabAt(1).setIcon(R.drawable.folder_unselected);
                        break;
                    case 2:
                        tabLayout.getTabAt(2).setIcon(R.drawable.video_unselected);
                        break;
                    case 3:
                        tabLayout.getTabAt(3).setIcon(R.drawable.image_unselected);
                        break;
                    case 5:
                        tabLayout.getTabAt(5).setIcon(R.drawable.music_unselected);
                        break;
                    default:
                        break;
                }

            }

            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });
        View headerView = navigationView.getHeaderView(0);
        headerView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
                startActivity(intent);
            }
        });


    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        if (requestCode==REQUEST_CODE){
            if ((grantResults.length>0)
            &&(grantResults[0]
            +grantResults[1]
                    +grantResults[2]
            == PackageManager.PERMISSION_GRANTED)){
                Toast.makeText(getApplicationContext(),
                        "Permission Granted", Toast.LENGTH_SHORT).show();
            }else{
                Toast.makeText(getApplicationContext(),
                        "permission denied",Toast.LENGTH_SHORT).show();
            }
        }
    }

    //Navigation drawer Functions
    private void navigationDrawer() {
        //Navigtion Drawer
        navigationView.bringToFront();
        navigationView.setNavigationItemSelectedListener(this);
//        navigationView.setCheckedItem(R.id.nav_destination);//By default selecting
        hamburger.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if(drawerLayout.isDrawerVisible(GravityCompat.START)) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                } else {
                    drawerLayout.openDrawer(GravityCompat.START);
                }
            }
        });

        animateNavigationDrawer();
    }

    private void animateNavigationDrawer() {
//        getWindow().getDecorView().setBackgroundColor(getResources().getColor(R.color.colorPrimaryDark));
//              Change the change window background colour

        drawerLayout.setScrimColor( getResources().getColor(R.color.colorPrimaryDark) ); // home screen shrink color
        //Add any color or remove it to use the default one!
        //To make it transparent use Color.Transparent in side setScrimColor();
        //drawerLayout.setScrimColor(Color.TRANSPARENT);
        drawerLayout.addDrawerListener(new DrawerLayout.SimpleDrawerListener() {
            @Override
            public void onDrawerSlide(View drawerView, float slideOffset) {

                // Scale the View based on current slide offset
                final float diffScaledOffset = slideOffset * (1 - END_SCALE);
                final float offsetScale = 1 - diffScaledOffset;
                homeScreen.setScaleX(offsetScale);
                homeScreen.setScaleY(offsetScale);

                // Translate the View, accounting for the scaled width
                final float xOffset = drawerView.getWidth() * slideOffset;
                final float xOffsetDiff = homeScreen.getWidth() * diffScaledOffset / 2;
                final float xTranslation = xOffset - xOffsetDiff;
                homeScreen.setTranslationX(xTranslation);
            }
        });

    }

    @Override
    public void onBackPressed() {
        if(drawerLayout.isDrawerVisible(GravityCompat.START)) {

            drawerLayout.closeDrawer(GravityCompat.START);
        } else {
            super.onBackPressed();
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        switch(item.getItemId()){
            case(R.id.nav_destination):{
                Toast.makeText(MainActivity.this, "Destination", Toast.LENGTH_SHORT).show();
                break;
            }
            case (R.id.nav_invite):
            {
                Toast.makeText(MainActivity.this, "invite", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent();
                intent.setAction(Intent.ACTION_SEND);
                intent.putExtra(Intent.EXTRA_TEXT, "https://play.google.com/store/apps/details?id=com.facebook.lite"); //TODO: change the url of apk
                intent.setType("text/plane");
                startActivity(Intent.createChooser(intent,"Invite Via"));
                break;
            }
            case (R.id.nav_language_change):
            {
                Toast.makeText(MainActivity.this, "Language", Toast.LENGTH_SHORT).show();
                break;
            }
            case (R.id.nav_rating):
            {
                Toast.makeText(MainActivity.this, "Rating", Toast.LENGTH_SHORT).show();
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("http://play.google.com/store/apps/details?id=com.facebook.lite")));
                break;
            }
            case (R.id.nav_help):
            {
                Toast.makeText(MainActivity.this, "Help", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(MainActivity.this, HelpActivity.class);
                startActivity(intent);
                break;
            }
            case (R.id.nav_about):
            {
                Intent intent = new Intent(MainActivity.this, AboutActivity.class);
                startActivity(intent);
                break;
            }
            default:
            {
                break;
            }
        }
        if(item.getItemId() != R.id.nav_invite
                && item.getItemId() != R.id.nav_destination
                && item.getItemId() != R.id.nav_language_change) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
        return true;
        //All the intent for the navigation drawer
    }

}

