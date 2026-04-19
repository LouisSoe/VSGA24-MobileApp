package com.louissoe.vsga;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

public class InformasiActivity extends AppCompatActivity {

    ImageView ic_infoBack;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_informasi);
        ic_infoBack = findViewById(R.id.ic_infoBack);
        ic_infoBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent i = new Intent(InformasiActivity.this, MainActivity.class);
                startActivity(i);
            }
        });
    }

}