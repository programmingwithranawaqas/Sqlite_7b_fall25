package com.example.sqlite_7b_fall25;

import android.content.Context;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ContactDB database;
    ArrayList<Contact> contacts;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        database = new ContactDB(this);

        database.open();
//        if(database.insert("Ali", "12121")>0)
//        {
//            Toast.makeText(this, "Record added", Toast.LENGTH_SHORT).show();
//        }
//        else
//        {
//            Toast.makeText(this, "Record not added", Toast.LENGTH_SHORT).show();
//        }

        //database.removeContact(2);
        if(database.update(4, "Sikandar", "1122")>0)
        {
            Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show();
        }
        else
        {
            Toast.makeText(this, "Not found", Toast.LENGTH_SHORT).show();
        }


        contacts = database.readAllContacts();

        StringBuilder text = new StringBuilder();
        for (Contact c:contacts)
        {
            text.append(c.toString());
        }

        TextView tvResult = findViewById(R.id.tvResult);
        tvResult.setText(text.toString());



        database.close();

    }
}