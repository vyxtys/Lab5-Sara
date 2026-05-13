package com.example.lab5_sara;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5_sara.R;
import com.google.firebase.auth.FirebaseAuth;

public class LoginActivity extends AppCompatActivity {

    EditText e1,e2;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        e1=findViewById(R.id.editText);
        e2=findViewById(R.id.editText2);

        mAuth=FirebaseAuth.getInstance();
    }

    public void loginUser(View v){

        String email=e1.getText().toString();
        String pass=e2.getText().toString();

        if(email.isEmpty() || pass.isEmpty()){
            Toast.makeText(this,"Blank not allowed",Toast.LENGTH_SHORT).show();
        }else{

            mAuth.signInWithEmailAndPassword(email,pass)
                    .addOnCompleteListener(task -> {

                        if(task.isSuccessful()){
                            Toast.makeText(this,"Login Successful",Toast.LENGTH_SHORT).show();
                            finish();
                            startActivity(new Intent(this, com.example.lab5_sara.ProfileActivity.class));
                        }else{
                            Toast.makeText(this,"Login Failed",Toast.LENGTH_SHORT).show();
                        }

                    });

        }
    }
}