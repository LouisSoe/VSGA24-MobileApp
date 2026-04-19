package com.louissoe.vsga;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.database.Cursor;
import android.os.Bundle;
import android.util.Log;

import com.louissoe.vsga.Adapter.MahasiswaAdapter;
import com.louissoe.vsga.Helper.DatabaseHelper;
import com.louissoe.vsga.Model.Mahasiswa;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class ListDataActivity extends AppCompatActivity {

    RecyclerView listData;
    DatabaseHelper dbHelper;
    MahasiswaAdapter adapter;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_list_data);
        listData = findViewById(R.id.listData);
        dbHelper = new DatabaseHelper(this);
        ArrayList<Mahasiswa> allMhs = dbHelper.getAllMhs();
        Log.e("data", allMhs.toString());

        adapter = new MahasiswaAdapter(this, allMhs);
        listData.setAdapter(adapter);
        listData.setLayoutManager(new LinearLayoutManager(this));


    }
}