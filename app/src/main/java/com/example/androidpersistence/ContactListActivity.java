package com.example.androidpersistence;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ContactListActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ContactAdapter adapter;
    private ContactDbHelper dbHelper;
    private Button btnAddContact;

    public static final int[] AVATAR_RES_IDS = {
            R.drawable.avatar1,
            R.drawable.avatar2
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_list);

        recyclerView = findViewById(R.id.recyclerViewContacts);
        btnAddContact = findViewById(R.id.btnAddContact);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new ContactDbHelper(this);
        ArrayList<Contact> contacts = dbHelper.getAllContacts();

        adapter = new ContactAdapter(contacts, AVATAR_RES_IDS);
        recyclerView.setAdapter(adapter);

        // Nút + góc dưới bên phải: mở MainActivity để thêm mới
        btnAddContact.setOnClickListener(v -> {
            Intent intent = new Intent(ContactListActivity.this, MainActivity.class);
            startActivity(intent);
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (dbHelper != null && recyclerView != null) {
            ArrayList<Contact> contacts = dbHelper.getAllContacts();
            adapter = new ContactAdapter(contacts, AVATAR_RES_IDS);
            recyclerView.setAdapter(adapter);
        }
    }
}
