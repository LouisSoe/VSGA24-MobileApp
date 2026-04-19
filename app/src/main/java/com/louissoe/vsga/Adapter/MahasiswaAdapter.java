package com.louissoe.vsga.Adapter;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.louissoe.vsga.DetailMahasiswa;
import com.louissoe.vsga.FormMahasiswa;
import com.louissoe.vsga.Helper.DatabaseHelper;
import com.louissoe.vsga.Model.Mahasiswa;
import com.louissoe.vsga.R;

import java.util.ArrayList;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaViewHolder> {
    Context context;
    ArrayList<Mahasiswa> mhs;

    public MahasiswaAdapter(Context context, ArrayList<Mahasiswa> mhs) {
        this.context = context;
        this.mhs = mhs;
    }

    @NonNull
    @Override
    public MahasiswaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View inflater = LayoutInflater.from(context).inflate(R.layout.mahasiswa_item, parent,false);
        MahasiswaViewHolder view = new MahasiswaViewHolder(inflater);
        return view;
    }

    @Override
    public void onBindViewHolder(@NonNull MahasiswaViewHolder holder, int position) {
        holder.itemNamaMhs.setText(mhs.get(position).getNama());
        holder.itemMhs.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                PopupMenu menu = new PopupMenu(context, view);
                menu.getMenuInflater().inflate(R.menu.popup_menu, menu.getMenu());
                menu.show();
                DatabaseHelper db = new DatabaseHelper(context);
                menu.setOnMenuItemClickListener(new PopupMenu.OnMenuItemClickListener() {
                    @Override
                    public boolean onMenuItemClick(MenuItem menuItem) {
                        switch (menuItem.getItemId())
                        {
                            case R.id.menuEdit:
                                Intent edit = new Intent(context, FormMahasiswa.class);
                                edit.putExtra("id", String.valueOf(mhs.get(position).getId()));
                                context.startActivity(edit);
                                break;
                            case R.id.menuDelete:
                                boolean res = db.deleteMahasiswa(mhs.get(holder.getAdapterPosition()).getId());
                                if(res) Toast.makeText(context, "Berhasil Menghapus Data", Toast.LENGTH_SHORT).show();
                                else Toast.makeText(context, "Gagal", Toast.LENGTH_SHORT).show();
                                break;
                            case R.id.menuLihat:
                                Intent detail = new Intent(context, DetailMahasiswa.class);
                                detail.putExtra("id", String.valueOf(mhs.get(position).getId()));
                                context.startActivity(detail);
                                break;
                        }
                        return false;
                    }
                });
            }
        });
    }

    @Override
    public int getItemCount() {
        return mhs.size();
    }
}
class MahasiswaViewHolder extends RecyclerView.ViewHolder{

    CardView itemMhs;
    TextView itemNamaMhs;
    public MahasiswaViewHolder(@NonNull View v) {
        super(v);
        itemNamaMhs = v.findViewById(R.id.itemNamaMhs);
        itemMhs = v.findViewById(R.id.itemMhs);
        
    }
}
