package com.example.androidpersistence;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.content.ContentValues;

import java.util.ArrayList;

public class ContactDbHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "contacts.db";
    private static final int DB_VERSION = 1;

    public static final String TABLE_CONTACTS = "contacts";
    public static final String COL_ID = "_id";
    public static final String COL_NAME = "name";
    public static final String COL_DOB = "dob";
    public static final String COL_EMAIL = "email";
    public static final String COL_AVATAR = "avatar";

    public ContactDbHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE " + TABLE_CONTACTS + " ("
                + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                + COL_NAME + " TEXT, "
                + COL_DOB + " TEXT, "
                + COL_EMAIL + " TEXT, "
                + COL_AVATAR + " INTEGER)";
        db.execSQL(sql);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_CONTACTS);
        onCreate(db);
    }

    public long addContact(String name, String dob, String email, int avatarIndex) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_DOB, dob);
        values.put(COL_EMAIL, email);
        values.put(COL_AVATAR, avatarIndex);
        return db.insert(TABLE_CONTACTS, null, values);
    }

    public int updateContact(long id, String name, String dob, String email, int avatarIndex) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_NAME, name);
        values.put(COL_DOB, dob);
        values.put(COL_EMAIL, email);
        values.put(COL_AVATAR, avatarIndex);

        return db.update(
                TABLE_CONTACTS,
                values,
                COL_ID + " = ?",
                new String[]{String.valueOf(id)}
        );
    }

    public ArrayList<Contact> getAllContacts() {
        ArrayList<Contact> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor c = db.query(TABLE_CONTACTS, null, null, null,
                null, null, COL_NAME + " ASC");
        if (c != null) {
            while (c.moveToNext()) {
                long id = c.getLong(c.getColumnIndexOrThrow(COL_ID));
                String name = c.getString(c.getColumnIndexOrThrow(COL_NAME));
                String dob = c.getString(c.getColumnIndexOrThrow(COL_DOB));
                String email = c.getString(c.getColumnIndexOrThrow(COL_EMAIL));
                int avatarIndex = c.getInt(c.getColumnIndexOrThrow(COL_AVATAR));

                list.add(new Contact(id, name, dob, email, avatarIndex));
            }
            c.close();
        }
        return list;
    }
}
