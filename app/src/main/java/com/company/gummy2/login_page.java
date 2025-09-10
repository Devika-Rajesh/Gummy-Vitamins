package com.company.gummy2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class login_page extends AppCompatActivity {

    EditText loginmail, loginpass;
    Button login;
    private FirebaseAuth auth;
    private TextView prompt,forgot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_page);

        loginmail=findViewById(R.id.loginmail);
        loginpass=findViewById(R.id.loginpass);
        login=findViewById(R.id.login);
        auth = FirebaseAuth.getInstance();
        prompt = findViewById(R.id.prompt);
        forgot=findViewById(R.id.forgot);

        login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String user = loginmail.getText().toString().trim();
                String pass = loginpass.getText().toString().trim();

                if (!user.isEmpty() && Patterns.EMAIL_ADDRESS.matcher(user).matches()) {
                    if (!pass.isEmpty()) {
                        auth.signInWithEmailAndPassword(user, pass).addOnSuccessListener(new OnSuccessListener<AuthResult>() {
                            @Override
                            public void onSuccess(AuthResult authResult) {
                                Toast.makeText(login_page.this, "Login Successful", Toast.LENGTH_SHORT).show();
                                startActivity(new Intent(login_page.this, home_page.class));
                                finish();
                            }

                        }).addOnFailureListener(new OnFailureListener() {
                            @Override
                            public void onFailure(@NonNull Exception e) {
                                Toast.makeText(login_page.this, "Login Failed", Toast.LENGTH_SHORT).show();
                            }
                        });
                    } else {
                        loginpass.setError("Empty fields are not allowed");
                    }
                } else if (user.isEmpty()) {
                    loginmail.setError("Empty fields are not allowed");
                } else {
                    loginmail.setError("Please enter correct email");
                }
            }
        });

        prompt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(login_page.this, Sign_up_page.class));
            }
        });

        forgot.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(login_page.this, forgot_mail.class));
            }
        });

    }
}