package com.louissoe.vsga;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import com.louissoe.vsga.Helper.DatabaseHelper;

public class LoginActivity extends AppCompatActivity implements View.OnClickListener{

    EditText edt_username, edt_password;
    TextView txt_redirectregister;
    Button btn_login;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);
        edt_username = findViewById(R.id.edt_username);
        edt_password = findViewById(R.id.edt_password);
        txt_redirectregister = findViewById(R.id.txt_redirectregister);
        btn_login = findViewById(R.id.btn_login);
        btn_login.setOnClickListener(this);
        txt_redirectregister.setOnClickListener(this);
    }

    @Override
    public void onClick(View v) {
        switch (v.getId()){
            case R.id.txt_redirectregister:
                Intent Register = new Intent(this, RegisterActivity.class);
                startActivity(Register);
                break;
            case R.id.btn_login:
                DatabaseHelper db = new DatabaseHelper(this);
                boolean isLogin = db.loginUser(edt_username.getText().toString().trim(), edt_password.getText().toString().trim());
                if(isLogin)
                {
                    Intent i = new Intent(this, MainActivity.class);
                    startActivity(i);
                }else
                {
                    Toast.makeText(this, "Username / Password tidak ditemukan", Toast.LENGTH_SHORT).show();
                }
                break;
        }
    }
}