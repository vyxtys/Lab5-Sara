package com.example.lab5_sara;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.lab5_sara.R;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;

public class RegisterActivity extends AppCompatActivity {

    EditText e1, e2;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        e1 = findViewById(R.id.editText);
        e2 = findViewById(R.id.editText2);

        mAuth = FirebaseAuth.getInstance();
    }

    public void createUser(View v){

        String email = e1.getText().toString();
        String password = e2.getText().toString();

        if(email.equals("") || password.equals("")){
            Toast.makeText(this,"Blank not allowed",Toast.LENGTH_SHORT).show();
        }
        else{

            mAuth.createUserWithEmailAndPassword(email,password)
                    .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                        @Override
                        public void onComplete(@NonNull Task<AuthResult> task) {

                            if(task.isSuccessful()){

                                Toast.makeText(getApplicationContext(),
                                        "User registered successfully",
                                        Toast.LENGTH_SHORT).show();

                                Intent i = new Intent(getApplicationContext(),
                                        com.example.lab5_sara.ProfileActivity.class);

                                startActivity(i);

                            }else{

                                Toast.makeText(getApplicationContext(),
                                        "Registration failed",
                                        Toast.LENGTH_SHORT).show();
                            }
                        }
                    });
        }
    }
}