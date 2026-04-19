package com.louissoe.vsga;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.louissoe.vsga.Helper.DatabaseHelper;
import com.louissoe.vsga.Model.User;

import java.util.Calendar;

public class RegisterActivity extends AppCompatActivity implements View.OnClickListener {

    EditText edt_username, edt_namalengkap, edt_password, edt_tgllahir, edt_alamat, edt_email;
    Spinner sp_jkel;
    Button btn_register;
    TextView txt_redirectlogin;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        edt_password = findViewById(R.id.edt_password);
        edt_alamat = findViewById(R.id.edt_alamat);
        edt_password = findViewById(R.id.edt_password);
        edt_namalengkap = findViewById(R.id.edt_namalengkap);
        edt_username = findViewById(R.id.edt_username);
        edt_email = findViewById(R.id.edt_email);
        sp_jkel = findViewById(R.id.sp_jkel);
        edt_tgllahir = findViewById(R.id.edt_tgllahir);
        txt_redirectlogin = findViewById(R.id.txt_redirectlogin);
        btn_register = findViewById(R.id.btn_register);
        txt_redirectlogin.setOnClickListener(this);
        btn_register.setOnClickListener(this);
        edt_tgllahir.setOnClickListener(this);

    }

    @Override
    public void onClick(View v) {
        switch (v.getId())
        {
            case R.id.edt_tgllahir:
            Calendar cal = Calendar.getInstance();
            int year = cal.get(Calendar.YEAR);
            int month = cal.get(Calendar.MONTH);
            int day = cal.get(Calendar.DAY_OF_MONTH);
            DatePickerDialog dpd =  new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                @Override
                public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                    edt_tgllahir.setText(dayOfMonth + "-" + month + "-" + year);
                }
            }, year, month,day);
            dpd.show();
            break;
            case R.id.btn_register:
                User users = new User();
                String nama_lengkap = edt_namalengkap.getText().toString().trim();
                String username = edt_username.getText().toString().trim();
                String email = edt_email.getText().toString().trim();
                String password = edt_password.getText().toString().trim();
                String jkel = sp_jkel.getSelectedItem().toString().trim();
                String tglLahir = edt_tgllahir.getText().toString().trim();
                String alamat = edt_alamat.getText().toString().trim();
                try {
                    users.setNama_lengkap(nama_lengkap);
                    users.setEmail(email);
                    users.setUsername(username);
                    users.setPassword(password);
                    users.setJ_kel(jkel);
                    users.setTgl_lahir(tglLahir);
                    users.setAlamat(alamat);
                    DatabaseHelper db = new DatabaseHelper(this);
                    boolean isInserted = db.registerUser(users);
                    if(isInserted)
                    {
                        Toast.makeText(this, "Berhasil", Toast.LENGTH_SHORT).show();
                        Intent i = new Intent(this, LoginActivity.class);
                        startActivity(i);
                    }
                    else
                        Toast.makeText(this, "Gagal", Toast.LENGTH_SHORT).show();
                }catch (Exception e){
                    Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
                }
                break;
            case R.id.txt_redirectlogin:
                Intent Login = new Intent(this, LoginActivity.class);
                startActivity(Login);
                break;
        }
    }
}