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

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.company.gummy2.models.cardModels;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

public class card_details extends AppCompatActivity {

    DrawerLayout drawerLayout;
    ImageView menu, profile;
    LinearLayout multi, sleep, body, bundle, logout;
    EditText card_name, month, year, card_no, cvv;
    com.company.gummy2.models.cardModels cardModels;
    FirebaseAuth auth;
    DatabaseReference databaseReference;
    Button order;
    FirebaseFirestore firestore;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_card_details);

        drawerLayout = findViewById(R.id.drawer_layout);
        menu = findViewById(R.id.menu);
        profile = findViewById(R.id.profile);
        multi = findViewById(R.id.multi);
        sleep = findViewById(R.id.sleep);
        body = findViewById(R.id.body);
        bundle = findViewById(R.id.bundle);
        card_name = findViewById(R.id.card_name);
        card_no = findViewById(R.id.card_no);
        month = findViewById(R.id.month);
        year = findViewById(R.id.year);
        cvv = findViewById(R.id.cvv);
        logout = findViewById(R.id.logout);
        order = findViewById(R.id.order);


        order.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addCardDetails();
            }
        });
        auth = FirebaseAuth.getInstance();
        firestore = FirebaseFirestore.getInstance();
        databaseReference = FirebaseDatabase.getInstance().getReference();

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
                redirectActivity(card_details.this, multi_vitamin.class);
            }
        });

        sleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(card_details.this, melatonin.class);
            }
        });
        body.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(card_details.this, HandS.class);
            }
        });

        bundle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(card_details.this, bundle.class);
            }
        });

        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                Intent intent = new Intent(card_details.this, login_page.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                startActivity(intent);
                finish();
            }
        });
    }


    public static void openDrawer(DrawerLayout drawerLayout) {
        drawerLayout.openDrawer(GravityCompat.START);
    }

    public static void closeDrawer(DrawerLayout drawerLayout) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
    }

    public static void redirectActivity(Activity activity, Class secondActivity) {
        Intent intent = new Intent(activity, secondActivity);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        activity.startActivity(intent);
        activity.finish();
    }


    private void addCardDetails() {
        String Card_name = card_name.getText().toString();
        String Card_no = card_no.getText().toString();
        String Month = month.getText().toString();
        String Year = year.getText().toString();
        String Cvv = cvv.getText().toString();

        if (TextUtils.isEmpty(Card_name) || TextUtils.isEmpty(Card_no) || TextUtils.isEmpty(Month) || TextUtils.isEmpty(Year) || TextUtils.isEmpty(Cvv)) {
            Toast.makeText(this, "Please Proceed after filling in all the details", Toast.LENGTH_SHORT).show();
            return;
        }

        int yearValue = Integer.parseInt(Year);
        if (Year.length() != 2 || yearValue < 24 || yearValue > 30 || !TextUtils.isDigitsOnly(Year)) {
            Toast.makeText(this, "Please enter the last 2 digits of the year between 20 and 30", Toast.LENGTH_SHORT).show();
            return;
        }

        int monthValue = Integer.parseInt(Month);
        if (monthValue < 1 || monthValue > 12) {
            Toast.makeText(this, "Month should be between 1 and 12", Toast.LENGTH_SHORT).show();
            return;
        }

        if (Cvv.length() != 3 || !TextUtils.isDigitsOnly(Cvv)) {
            Toast.makeText(this, "CVV should be 3 digits", Toast.LENGTH_SHORT).show();
            return;
        }

        cardModels cardModel = new cardModels();
        cardModel.setCard_name(Card_name);
        cardModel.setCard_no(Card_no);
        cardModel.setMonth(Month);
        cardModel.setYear(Year);
        cardModel.setCvv(Cvv);

        String userId = auth.getCurrentUser().getUid();
        DatabaseReference userRef = FirebaseDatabase.getInstance().getReference("Users").child(userId).child("card_info");
        userRef.setValue(cardModel);

        clearCart();

        Toast.makeText(this, "Card details added Successfully", Toast.LENGTH_SHORT).show();
        Intent intent = new Intent(getApplicationContext(), home_page.class);
        startActivity(intent);

    }

    private void clearCart() {
        if (auth.getCurrentUser() != null) {
            String userId = auth.getCurrentUser().getUid();
            FirebaseFirestore firestore = FirebaseFirestore.getInstance();
            CollectionReference userCartReference = firestore.collection("AddToCart").document(userId).collection("CurrentUser");

            userCartReference.get().addOnCompleteListener(task -> {
                if (task.isSuccessful()) {
                    for (QueryDocumentSnapshot document : task.getResult()) {
                        document.getReference().delete();
                    }
                } else {
                    Toast.makeText(this, "Error clearing cart: " + task.getException(), Toast.LENGTH_SHORT).show();
                }
            });
        }
    }
}




