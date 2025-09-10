package com.company.gummy2;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.company.gummy2.models.userModels;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;

public class Sign_up_page extends AppCompatActivity {

    FirebaseAuth auth;
    FirebaseDatabase database;
    EditText mail, passw;
    Button signin;
    TextView prompt2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_up_page);

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();
        mail = findViewById(R.id.mail);
        passw = findViewById(R.id.passw);
        signin = findViewById(R.id.signin);
        prompt2 = findViewById(R.id.prompt2);



        signin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(getApplicationContext(), login_page.class);
                startActivity(intent);

                createUser();

            }
        });
        prompt2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(Sign_up_page.this, login_page.class));
            }
        });
    }


    private void createUser() {

        String userEmail = mail.getText().toString();
        String userPassword = passw.getText().toString();

        if (TextUtils.isEmpty(userEmail)) {
            Toast.makeText(Sign_up_page.this, "Email is empty", Toast.LENGTH_SHORT).show();
        }
        if (TextUtils.isEmpty(userPassword)) {
            Toast.makeText(Sign_up_page.this, "Password is empty", Toast.LENGTH_SHORT).show();
        }
        if (userPassword.length() < 6) {
            Toast.makeText(Sign_up_page.this, "This password needs to be greater than 6 letters", Toast.LENGTH_SHORT).show();
        } else {

            auth.createUserWithEmailAndPassword(userEmail, userPassword).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                @Override
                public void onComplete(@NonNull Task<AuthResult> task) {
                    if (task.isSuccessful()) {

                        userModels userModels = new userModels(userEmail, userPassword);
                        String id = task.getResult().getUser().getUid();
                        database.getReference().child("Users").child(id).setValue(userModels);

                        Toast.makeText(Sign_up_page.this, "Sign Up Successful"+ auth.getCurrentUser().getUid(), Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(Sign_up_page.this, "Error", Toast.LENGTH_SHORT).show();
                    }
                }
            });
        }

    }
}