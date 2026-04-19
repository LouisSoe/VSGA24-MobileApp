package com.louissoe.vsga;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import android.widget.Toast;

import com.louissoe.vsga.Helper.DatabaseHelper;
import com.louissoe.vsga.Model.Mahasiswa;

public class DetailMahasiswa extends AppCompatActivity {

    TextView txt_namaMhs, txt_noMhs, txt_tglLahirMhs, txt_jkelMhs, txt_alamatMhs;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail_mahasiswa);
        txt_namaMhs = findViewById(R.id.dtl_namaMhs);
        txt_noMhs = findViewById(R.id.detailNo);
        txt_tglLahirMhs = findViewById(R.id.dtl_tglLahirMhs);
        txt_jkelMhs = findViewById(R.id.dtl_jkelMhs);
        txt_alamatMhs = findViewById(R.id.dtl_alamatMhs);
        Intent intent = getIntent();
        if(intent.hasExtra("id")) {
            DatabaseHelper db = new DatabaseHelper(this);
            Mahasiswa mhs = db.getData(intent.getStringExtra("id"));
            if(mhs != null)
            {
                txt_noMhs.setText(String.valueOf(mhs.getNomor()));
                txt_namaMhs.setText(mhs.getNama());
                txt_jkelMhs.setText(mhs.getjKel());
                txt_alamatMhs.setText(mhs.getAlamat());
                txt_tglLahirMhs.setText(mhs.getTglLahir());
            }else{
                Toast.makeText(this, "no data", Toast.LENGTH_SHORT).show();
            }
        }
    }
}