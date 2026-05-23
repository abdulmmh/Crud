package com.example.crud;

import android.content.ContentValues;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;

import com.example.crud.model.User;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        Button btnReg = findViewById(R.id.btnRegister);

        EditText fullName = findViewById(R.id.name);
        EditText username = findViewById(R.id.username);
        EditText password = findViewById(R.id.password);




        btnReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                User u = new User();
                u.setFullName(fullName.getText().toString());
                u.setUsername(username.getText().toString());
                u.setPassword(password.getText().toString());
                Intent intent = new Intent(RegisterActivity.this, RegisterActivity.class);
                startActivity(intent);
            }
        });
    }
}
