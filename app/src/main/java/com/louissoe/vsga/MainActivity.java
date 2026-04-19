package com.louissoe.vsga;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    LinearLayout btnLihat, btnInput, btnInfo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        btnLihat = findViewById(R.id.btnLihat);
        btnInput = findViewById(R.id.btnInput);
        btnInfo = findViewById(R.id.btnInfo);
        btnLihat.setOnClickListener(this);
        btnInput.setOnClickListener(this);
        btnInfo.setOnClickListener(this);


    }

    @Override
    public void onClick(View view) {
        switch (view.getId())
        {
            case R.id.btnLihat:
                Intent list = new Intent(this, ListDataActivity.class);
                startActivity(list);
                break;
            case R.id.btnInput:
                Intent form = new Intent(this, FormMahasiswa.class);
                startActivity(form);
                break;
            case R.id.btnInfo:
                Intent info = new Intent(this, InformasiActivity.class);
                startActivity(info);
                break;
            default:
                Toast.makeText(this, "Nothing to Click", Toast.LENGTH_SHORT).show();
        }
    }
}