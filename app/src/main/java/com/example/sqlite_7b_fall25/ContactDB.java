package com.example.sqlite_7b_fall25;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.Toast;

import androidx.annotation.Nullable;

import java.util.ArrayList;

public class ContactDB{

    private final String DATABASE_NAME = "contactsdb";
    private final String DATABASE_TABLE = "contacts_table";
    private final String KEY_ID = "id";
    private final String KEY_NAME = "name";
    private final String KEY_PHONE = "phone";
    private final int VERSION = 2;
    Context context;
    MyContactDBHelper helper;
    SQLiteDatabase sqLiteDatabase_write;
    SQLiteDatabase sqLiteDatabase_read;


    public ContactDB(Context context)
    {
        this.context = context;
    }

    public void open()
    {
        helper = new MyContactDBHelper(context);
        sqLiteDatabase_write = helper.getWritableDatabase();
        sqLiteDatabase_read = helper.getReadableDatabase();
    }

    public void close()
    {
        sqLiteDatabase_read.close();
        sqLiteDatabase_write.close();
        helper.close();
    }

    public long insert(String name, String phone)
    {
        ContentValues cv = new ContentValues();
        cv.put(KEY_NAME, name);
        cv.put(KEY_PHONE, phone);
        return sqLiteDatabase_write.insert(DATABASE_TABLE, null, cv);
    }

    public ArrayList<Contact> readAllContacts()
    {
        ArrayList<Contact> contacts = new ArrayList<>();
        String query = "SELECT * FROM "+DATABASE_TABLE;
        Cursor cursor = sqLiteDatabase_read.rawQuery(query, null);

        int id_index = cursor.getColumnIndex(KEY_ID);
        int name_index = cursor.getColumnIndex(KEY_NAME);
        int phone_index = cursor.getColumnIndex(KEY_PHONE);
        for (cursor.moveToFirst(); !cursor.isAfterLast(); cursor.moveToNext())
        {
            Contact c = new Contact(cursor.getInt(id_index), cursor.getString(name_index), cursor.getString(phone_index));
            //Toast.makeText(context, c.toString(), Toast.LENGTH_SHORT).show();
            contacts.add(c);
        }
        cursor.close();
        return contacts;
    }

    public int removeContact(int id)
    {
        return sqLiteDatabase_write.delete(DATABASE_TABLE, KEY_ID+"=?", new String[]{String.valueOf(id)});
    }

    public int update(int id, String newName, String newPhone)
    {
        ContentValues cv = new ContentValues();
        cv.put(KEY_NAME, newName);
        cv.put(KEY_PHONE, newPhone);
        return sqLiteDatabase_write.update(DATABASE_TABLE, cv, KEY_ID+"=?", new String[]{String.valueOf(id)});
    }


    public class MyContactDBHelper extends SQLiteOpenHelper {

        public MyContactDBHelper(@Nullable Context context) {
            super(context, DATABASE_NAME, null, VERSION);
        }

        @Override
        public void onCreate(SQLiteDatabase db) {
            String query = "CREATE TABLE "+DATABASE_TABLE+"("+KEY_ID+" INTEGER PRIMARY KEY AUTOINCREMENT,"+KEY_NAME+" TEXT, "+KEY_PHONE+" TEXT);";
            db.execSQL(query);
        }

        @Override
        public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
            // backup

            db.execSQL("DROP TABLE IF EXISTS "+DATABASE_TABLE);
        }
    }
}
