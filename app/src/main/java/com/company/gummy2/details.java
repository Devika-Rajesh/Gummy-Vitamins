package com.company.gummy2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatButton;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.bumptech.glide.Glide;
import com.company.gummy2.models.bunModels;
import com.company.gummy2.models.hairModels;
import com.company.gummy2.models.meloModels;
import com.company.gummy2.models.multiModels;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.HashMap;

public class details extends AppCompatActivity {

    ImageView btl1, add_item, minus_item;
    TextView pro_name, pro_desc, pro_price, cost, quantity;
    AppCompatButton add_cart;
    DrawerLayout drawerLayout;
    ImageView menu, profile;
    LinearLayout multi, sleep, body, bundle;

    FirebaseFirestore firestore;
    FirebaseAuth auth;
    int totalQuantity = 1;
    int totalPrice = 0;
    multiModels multiModels = null;
    meloModels meloModels = null;
    hairModels hairModels = null;
    bunModels bunModels = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        final Object object = getIntent().getSerializableExtra("detail");
        if (object instanceof multiModels){
            multiModels = (multiModels)object;
        }

        if (object instanceof meloModels){
            meloModels = (meloModels)object;
        }

        if (object instanceof hairModels){
            hairModels = (hairModels) object;
        }

        if (object instanceof bunModels){
          bunModels = (bunModels) object;
        }

        quantity=findViewById(R.id.quantity);
        drawerLayout=findViewById(R.id.drawer_layout);
        menu=findViewById(R.id.menu);
        profile=findViewById(R.id.profile);
        multi=findViewById(R.id.multi);
        sleep=findViewById(R.id.sleep);
        body=findViewById(R.id.body);
        bundle=findViewById(R.id.bundle);
        btl1=findViewById(R.id.btl1);
        add_item=findViewById(R.id.add_item);
        minus_item=findViewById(R.id.minus_item);
        pro_name=findViewById(R.id.pro_name);
        pro_price=findViewById(R.id.pro_price);
        pro_desc=findViewById(R.id.pro_desc);
        cost=findViewById(R.id.cost);
        add_cart=findViewById(R.id.add_cart);

        firestore = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        add_cart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addedToCart();
            }
        });

        add_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (multiModels != null || meloModels != null || hairModels != null || bunModels != null)
                if (totalQuantity < 10){
                    totalQuantity++;
                    quantity.setText(String.valueOf(totalQuantity));
                    if (multiModels != null) totalPrice = multiModels.getPro_price() * totalQuantity;
                    else if (meloModels != null) totalPrice = meloModels.getPro_price() * totalQuantity;
                    else if (hairModels != null) totalPrice = hairModels.getPro_price() * totalQuantity;
                    else if (bunModels != null) totalPrice = bunModels.getPro_price() * totalQuantity;
                }

            }
        });

        minus_item.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (multiModels != null || meloModels != null || hairModels != null || bunModels != null)
                if (totalQuantity > 1){
                    totalQuantity--;
                    quantity.setText(String.valueOf(totalQuantity));
                    if (multiModels != null) totalPrice = multiModels.getPro_price() * totalQuantity;
                    else if (meloModels != null) totalPrice = meloModels.getPro_price() * totalQuantity;
                    else if (hairModels != null) totalPrice = hairModels.getPro_price() * totalQuantity;
                    else if (bunModels != null) totalPrice = bunModels.getPro_price() * totalQuantity;
                }
            }
        });

        if (multiModels != null){
            Glide.with(getApplicationContext()).load(multiModels.getImg_url()).into(btl1);
            pro_name.setText(multiModels.getPro_name());
            pro_desc.setText(multiModels.getPro_desc());
            pro_price.setText(String.valueOf(multiModels.getPro_price()));
            totalPrice = multiModels.getPro_price()*totalQuantity;
        }

        if (meloModels != null){
            Glide.with(getApplicationContext()).load(meloModels.getImg_url()).into(btl1);
            pro_name.setText(meloModels.getPro_name());
            pro_desc.setText(meloModels.getPro_desc());
            pro_price.setText(String.valueOf(meloModels.getPro_price()));
            totalPrice = meloModels.getPro_price()*totalQuantity;
        }

        if (hairModels != null){
            Glide.with(getApplicationContext()).load(hairModels.getImg_url()).into(btl1);
            pro_name.setText(hairModels.getPro_name());
            pro_desc.setText(hairModels.getPro_desc());
            pro_price.setText(String.valueOf(hairModels.getPro_price()));
            totalPrice = hairModels.getPro_price()*totalQuantity;
        }

        if (bunModels != null){
            Glide.with(getApplicationContext()).load(bunModels.getImg_url()).into(btl1);
            pro_name.setText(bunModels.getPro_name());
            pro_desc.setText(bunModels.getPro_desc());
            pro_price.setText(String.valueOf(bunModels.getPro_price()));
            totalPrice = bunModels.getPro_price()*totalQuantity;
        }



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
                redirectActivity(details.this, multi_vitamin.class);
            }
        });

        sleep.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(details.this, melatonin.class);
            }
        });
        body.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(details.this, HandS.class);
            }
        });

        bundle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(details.this, bundle.class);
            }
        });


    }

    private void addedToCart() {
        String saveCurrentDate, saveCurrentTime;
        Calendar calForDate = Calendar.getInstance();

        SimpleDateFormat currentDate = new SimpleDateFormat("MM dd,yyyy");
        saveCurrentDate = currentDate.format(calForDate.getTime());

        SimpleDateFormat currentTime = new SimpleDateFormat("HH:mm:ss a");
        saveCurrentTime = currentTime.format(calForDate.getTime());

        final HashMap<String, Object> cartMap = new HashMap<>();

        if (multiModels != null) {
            cartMap.put("productName", multiModels.getPro_name());
            cartMap.put("productPrice", String.valueOf(multiModels.getPro_price()));
            cartMap.put("imageUrl", multiModels.getImg_url());
        } else if (meloModels != null) {
            cartMap.put("productName", meloModels.getPro_name());
            cartMap.put("productPrice", String.valueOf(meloModels.getPro_price()));
            cartMap.put("imageUrl", meloModels.getImg_url());
        } else if (hairModels != null) {
            cartMap.put("productName", hairModels.getPro_name());
            cartMap.put("productPrice", String.valueOf(hairModels.getPro_price()));
            cartMap.put("imageUrl", hairModels.getImg_url());
        } else if (bunModels != null) {
            cartMap.put("productName", bunModels.getPro_name());
            cartMap.put("productPrice", String.valueOf(bunModels.getPro_price()));
            cartMap.put("imageUrl", bunModels.getImg_url());
        } else {
            Toast.makeText(this, "No product selected", Toast.LENGTH_SHORT).show();
            return;
        }

        cartMap.put("currentDate", saveCurrentDate);
        cartMap.put("currentTime", saveCurrentTime);
        cartMap.put("totalQuantity", quantity.getText().toString());
        cartMap.put("totalPrice", totalPrice);

        firestore.collection("AddToCart")
                .document(auth.getCurrentUser().getUid())
                .collection("CurrentUser")
                .add(cartMap)
                .addOnCompleteListener(new OnCompleteListener<DocumentReference>() {
                    @Override
                    public void onComplete(@NonNull Task<DocumentReference> task) {
                        Toast.makeText(details.this, "Item Added To Cart", Toast.LENGTH_SHORT).show();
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
