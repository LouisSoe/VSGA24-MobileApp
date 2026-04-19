package com.louissoe.vsga.Helper;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;

import com.louissoe.vsga.Model.Mahasiswa;
import com.louissoe.vsga.Model.User;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper {

    public static final String USER_TABLE = "user";
    public static final String ID_USER = "id_user";
    public static final String NAMA_LENGKAP = "nama_lengkap";
    public static final String EMAIL = "email";
    public static final String USERNAME = "username";
    public static final String PASSWORD = "password";
    public static final String TGL_LAHIR_MHS = "tgl_lahir";
    public static final String TGL_LAHIR = TGL_LAHIR_MHS;
    public static final String J_KEL_MHS = "j_kel";
    public static final String J_KEL = J_KEL_MHS;
    public static final String MAHASISWA_TABLE = "mahasiswa";
    public static final String NOMOR_MHS = "nomor";
    public static final String ID_MHS = "id_mhs";
    public static final String NAMA_MHS = "nama_mhs";
    Context context;
    public static final String ALAMAT_MHS = "alamat";
    public static final String ALAMAT = ALAMAT_MHS;
    SQLiteDatabase db;
    ContentValues cv;

    public DatabaseHelper(@Nullable Context context) {
        super(context, "vsga.db", null, 2); this.context = context;
         db = this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createUserTable = "CREATE TABLE " + USER_TABLE + " (" + ID_USER + " integer primary key autoincrement, " + NAMA_LENGKAP + " varchar(50), " + EMAIL + " varchar(50), " + USERNAME + " varchar(20), " + PASSWORD + " text, " + TGL_LAHIR + " varchar(20), " + J_KEL + " varchar(20), " + ALAMAT + " text)";
        String createMhsTable = "CREATE TABLE " + MAHASISWA_TABLE + " (" + ID_MHS + " integer primary key autoincrement, " + NOMOR_MHS + " varchar(10), " + NAMA_MHS + " varchar(50), " + TGL_LAHIR_MHS + " varchar(30), " + J_KEL_MHS + " varchar(30), " + ALAMAT_MHS + " text)";
        db.execSQL(createMhsTable);
        db.execSQL(createUserTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+ USER_TABLE);
        db.execSQL("DROP TABLE IF EXISTS "+ MAHASISWA_TABLE);
        onCreate(db);
    }
    public boolean registerUser(User user){
        cv = new ContentValues();

        cv.put(NAMA_LENGKAP, user.getNama_lengkap());
        cv.put(EMAIL, user.getEmail());
        cv.put(USERNAME, user.getUsername());
        cv.put(PASSWORD, user.getPassword());
        cv.put(TGL_LAHIR, user.getTgl_lahir());
        cv.put(J_KEL, user.getJ_kel());
        cv.put(ALAMAT, user.getAlamat());
        long res = db.insertOrThrow(USER_TABLE, null,cv);
        if(res == -1)
        {
            return false;
        }else{
            return true;
        }

    }

    public boolean loginUser(String username, String password)
    {
        Cursor cursor = db.rawQuery("SELECT * FROM " + USER_TABLE + " WHERE username = ? AND password = ?", new String[] {username, password});
        if(cursor.getCount() >0)
            return true;
        else return false;
    }

    public ArrayList<Mahasiswa> getAllMhs()
    {
        ArrayList<Mahasiswa> mahasiswa = new ArrayList<>();
        Cursor cursor = db.rawQuery("SELECT * FROM " + MAHASISWA_TABLE, null);
        if(cursor.moveToFirst())
        {
           while (cursor.moveToNext())
           {
               Mahasiswa mhs = new Mahasiswa();
               mhs.setId(Integer.parseInt(cursor.getString(0)));
               mhs.setNomor(Integer.parseInt(cursor.getString(1)));
               mhs.setNama(cursor.getString(2));
               mhs.setTglLahir(cursor.getString(3));
               mhs.setjKel(cursor.getString(4));
               mhs.setAlamat(cursor.getString(5));
               mahasiswa.add(mhs);

           }
        }else {
            Toast.makeText(context, "No Data", Toast.LENGTH_SHORT).show();
        }
        return mahasiswa;
    }
    public boolean insertMhs(Mahasiswa mhs)
    {
        cv = new ContentValues();
        cv.put(NOMOR_MHS, mhs.getNomor());
        cv.put(NAMA_MHS, mhs.getNama());
        cv.put(TGL_LAHIR_MHS, mhs.getTglLahir());
        cv.put(J_KEL_MHS, mhs.getjKel());
        cv.put(ALAMAT_MHS, mhs.getAlamat());
        long res = db.insertOrThrow(MAHASISWA_TABLE,null, cv);
        if(res == -1)  return false;
        else return true;
    }

    public Mahasiswa getData(String id)
    {
        Cursor cursor = db.rawQuery("SELECT * FROM " + MAHASISWA_TABLE + " WHERE " + ID_MHS  + " = ?", new String[] {id});
        if(cursor.moveToFirst()){
            Mahasiswa mhs = new Mahasiswa();
            mhs.setId(Integer.parseInt(cursor.getString(0)));
            mhs.setNomor(Integer.parseInt(cursor.getString(1)));
            mhs.setNama(cursor.getString(2));
            mhs.setTglLahir(cursor.getString(3));
            mhs.setjKel(cursor.getString(4));
            mhs.setAlamat(cursor.getString(5));
            return mhs;
        }else{
            Toast.makeText(context, "No Data Selected", Toast.LENGTH_SHORT).show();
            return null;
        }
    }
    public boolean updateMhs(Mahasiswa mhs, String id)
    {
        cv = new ContentValues();
        cv.put(NOMOR_MHS, mhs.getNomor());
        cv.put(NAMA_MHS, mhs.getNama());
        cv.put(TGL_LAHIR_MHS, mhs.getTglLahir());
        cv.put(J_KEL_MHS, mhs.getjKel());
        cv.put(ALAMAT_MHS, mhs.getAlamat());
        long res = db.update(MAHASISWA_TABLE, cv, ID_MHS + " = ?", new String[]{id});
        if(res == -1)
        {
            return false;
        }else{
            return true;
        }
    }
    public boolean deleteMahasiswa(int id)
    {
        long res = db.delete(MAHASISWA_TABLE, ID_MHS + " = ?", new String[] {String.valueOf(id)});
        if(res == -1) return false;
        else return true;
    }

}
