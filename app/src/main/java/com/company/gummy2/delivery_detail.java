package com.company.gummy2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.company.gummy2.models.userModels;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class delivery_detail extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView menu, profile;
    LinearLayout multi, sleep, body, bundle, logout;
    EditText fname, lname, phno, addr;
    com.company.gummy2.models.userModels userModels;
    FirebaseAuth auth;
    DatabaseReference databaseReference;
    Button done;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delivery_detail);

        drawerLayout = findViewById(R.id.drawer_layout);
        auth = FirebaseAuth.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference();
        menu = findViewById(R.id.menu);
        profile = findViewById(R.id.profile);
        multi = findViewById(R.id.multi);
        sleep = findViewById(R.id.sleep);
        body = findViewById(R.id.body);
        bundle = findViewById(R.id.bundle);
        fname = findViewById(R.id.fname);
        lname = findViewById(R.id.lname);
        phno = findViewById(R.id.phno);
        addr = findViewById(R.id.addr);
        logout= findViewById(R.id.logout);
        done = findViewById(R.id.done);

        done.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), card_details.class);
                startActivity(intent);
                createUser();

            }
        });


        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDrawer(drawerLayout);
            }
        });

        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), profile_page.class);
                startActivity(intent);
            }
        });

        multi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(delivery_detail.this, multi_vitamin.class);
            }
        });

        sleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(delivery_detail.this, melatonin.class);
            }
        });
        body.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(delivery_detail.this, HandS.class);
            }
        });

        bundle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(delivery_detail.this, bundle.class);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(delivery_detail.this, login_page.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });

    }

    private void createUser() {
        String userFname = fname.getText().toString().trim();
        String userLname = lname.getText().toString().trim();
        String userPhno = phno.getText().toString().trim();
        String userAddr = addr.getText().toString().trim();

        if (TextUtils.isEmpty(userFname) || TextUtils.isEmpty(userLname) || TextUtils.isEmpty(userPhno) || TextUtils.isEmpty(userAddr)) {
            Toast.makeText(delivery_detail.this, "Please fill in all the details", Toast.LENGTH_SHORT).show();
        } else {
            userModels = new userModels(auth.getCurrentUser().getEmail(), auth.getCurrentUser().getUid(), userFname, userLname, userAddr, userPhno);

            databaseReference.child("Users").child(auth.getCurrentUser().getUid()).setValue(userModels)
                    .addOnCompleteListener(new OnCompleteListener<Void>() {
                        @Override
                        public void onComplete(@NonNull Task<Void> task) {
                            if (task.isSuccessful()) {
                                Toast.makeText(delivery_detail.this, "User details saved successfully", Toast.LENGTH_SHORT).show();
                            } else {
                                Toast.makeText(delivery_detail.this, "Failed to save user details", Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
        }
    }

        public static void openDrawer (DrawerLayout drawerLayout){
            drawerLayout.openDrawer(GravityCompat.START);
        }

        public static void closeDrawer (DrawerLayout drawerLayout){
            if(drawerLayout.isDrawerOpen(GravityCompat.START)){
                drawerLayout.closeDrawer(GravityCompat.START);
            }
        }

        public static void redirectActivity (Activity activity, Class secondActivity){
            Intent intent=new Intent(activity,secondActivity);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            activity.startActivity(intent);
            activity.finish();
        }

        @Override
        protected void onPause() {
            super.onPause();
            closeDrawer(drawerLayout);

        }
    }
