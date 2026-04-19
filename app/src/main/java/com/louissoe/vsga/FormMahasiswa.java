package com.louissoe.vsga;

import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import com.louissoe.vsga.Helper.DatabaseHelper;
import com.louissoe.vsga.Model.Mahasiswa;

import java.util.ArrayList;
import java.util.Calendar;

public class FormMahasiswa extends AppCompatActivity implements View.OnClickListener{

    EditText edt_namaMhs, edt_nomorMhs, edt_tgllahirMhs, edt_alamatMhs;
    Spinner sp_jkelMhs;
    ImageView
    Button btn_submit;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form_mahasiswa);
        edt_namaMhs = findViewById(R.id.edt_nama_mhs);
        edt_tgllahirMhs = findViewById(R.id.edt_tgllahirMhs);
        edt_nomorMhs = findViewById(R.id.edt_nomorMhs);
        edt_alamatMhs = findViewById(R.id.edt_alamatMhs);
        sp_jkelMhs = findViewById(R.id.sp_jkelMhs);
        btn_submit = findViewById(R.id.btn_submit);
        btn_
        btn_submit.setOnClickListener(this);
        edt_tgllahirMhs.setOnClickListener(this);
        Intent intent = getIntent();
        ArrayAdapter<String> jkel = (ArrayAdapter<String>) sp_jkelMhs.getAdapter();
        if(intent.hasExtra("id")){
            DatabaseHelper db = new DatabaseHelper(this);
            Mahasiswa mhs = db.getData(intent.getStringExtra("id"));
            if(mhs != null){
                edt_namaMhs.setText(mhs.getNama());
                edt_nomorMhs.setText(String.valueOf(mhs.getNomor()));
                edt_alamatMhs.setText(mhs.getAlamat());
                edt_tgllahirMhs.setText(mhs.getTglLahir());
                sp_jkelMhs.setSelection(jkel.getPosition(mhs.getjKel()));
            }
        }
    }

    @Override
    public void onClick(View view) {
        switch (view.getId())
        {
            case R.id.edt_tgllahirMhs:
                Calendar cal = Calendar.getInstance();
                int year = cal.get(Calendar.YEAR);
                int month = cal.get(Calendar.MONTH);
                int day = cal.get(Calendar.DAY_OF_MONTH);
                DatePickerDialog dpd =  new DatePickerDialog(this, new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                        edt_tgllahirMhs.setText(dayOfMonth + "-" + month + "-" + year);
                    }
                }, year, month,day);
                dpd.show();
                break;
            case R.id.btn_submit:
                Mahasiswa mhs = new Mahasiswa();
                int nomor = Integer.parseInt(edt_nomorMhs.getText().toString());
                String nama = edt_namaMhs.getText().toString().trim();
                String tglLahir  = edt_tgllahirMhs.getText().toString().trim();
                String alamat = edt_alamatMhs.getText().toString().trim();
                String jkel = sp_jkelMhs.getSelectedItem().toString().trim();
                if(nama.isEmpty() || tglLahir.isEmpty() || alamat.isEmpty() || jkel.isEmpty())
                {
                    Toast.makeText(this, "Isi Semua Data!", Toast.LENGTH_SHORT).show();
                }else{
                    mhs.setNomor(nomor);
                    mhs.setNama(nama);
                    mhs.setTglLahir(tglLahir);
                    mhs.setAlamat(alamat);
                    mhs.setjKel(jkel);
                    DatabaseHelper db = new DatabaseHelper(this);
                    Intent intent = getIntent();
                    boolean result;
                    if(intent.hasExtra("id")){
                        result = db.updateMhs(mhs, intent.getStringExtra("id"));
                    }else {
                         result = db.insertMhs(mhs);

                    }
                    if(result)
                    {
                        Intent i = new Intent(this, ListDataActivity.class);
                        startActivity(i);
                        Toast.makeText(this, "Berhasil Memasukan Data", Toast.LENGTH_SHORT).show();
                    }else
                        Toast.makeText(this, "Gagal Memasukan Data", Toast.LENGTH_SHORT).show();
                }
                break;

        }
    }
}