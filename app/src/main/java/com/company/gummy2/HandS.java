package com.company.gummy2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.company.gummy2.adapters.hairAdapter;
import com.company.gummy2.models.hairModels;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;
import com.google.firebase.firestore.QuerySnapshot;

import java.util.ArrayList;
import java.util.List;

public class HandS extends AppCompatActivity {

    RecyclerView hair;
    FirebaseFirestore db;
    DrawerLayout drawerLayout;
    ImageView menu, profile;
    LinearLayout multi, sleep, body, bundle, logout;

    List<hairModels> hairModelsList;
    com.company.gummy2.adapters.hairAdapter hairAdapter;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hand_s);

        db = FirebaseFirestore.getInstance();

        hair = findViewById(R.id.hair);
        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        hair.setLayoutManager(layoutManager);
        hairModelsList = new ArrayList<>();
        hairAdapter = new hairAdapter(this, hairModelsList);
        hair.setAdapter(hairAdapter);

        db.collection("Hair and Skin")
                .get()
                .addOnCompleteListener(new OnCompleteListener<QuerySnapshot>() {
                    @Override
                    public void onComplete(@NonNull Task<QuerySnapshot> task) {
                        if (task.isSuccessful()){
                            for (QueryDocumentSnapshot document : task.getResult()){
                                hairModels hairModels= document.toObject(com.company.gummy2.models.hairModels.class);
                                hairModelsList.add(hairModels);
                                hairAdapter.notifyDataSetChanged();
                            }
                        }   else {
                            Toast.makeText(HandS.this, "Error" + task.getException(), Toast.LENGTH_SHORT).show();

                        }
                    }
                });

        drawerLayout=findViewById(R.id.drawer_layout);
        menu=findViewById(R.id.menu);
        profile=findViewById(R.id.profile);
        multi=findViewById(R.id.multi);
        sleep=findViewById(R.id.sleep);
        body=findViewById(R.id.body);
        bundle=findViewById(R.id.bundle);
        logout=findViewById(R.id.logout);


        BottomNavigationView bottomNavigationView=findViewById(R.id.bottom_nav);
        bottomNavigationView.setSelectedItemId(R.id.home);

        bottomNavigationView.setOnItemSelectedListener(item -> {
            if (item.getItemId() == R.id.home) {startActivity(new Intent(getApplicationContext(), home_page.class));
                finish();
                return true;
            } else if (item.getItemId() == R.id.cart) {
                startActivity(new Intent(getApplicationContext(), cart.class));
                finish();
                return true;
            } else if (item.getItemId() == R.id.account) {
                startActivity(new Intent(getApplicationContext(), profile_page.class));
                finish();
                return true;
            }
            return false;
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
                Intent intent=new Intent(getApplicationContext(), profile_page.class);
                startActivity(intent);
            }
        });

        multi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(HandS.this, multi_vitamin.class);
            }
        });

        sleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(HandS.this, melatonin.class);
            }
        });
        body.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(HandS.this, HandS.class);
            }
        });

        bundle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(HandS.this, bundle.class);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(HandS.this, login_page.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });


    }

    public static void openDrawer  (DrawerLayout drawerLayout){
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