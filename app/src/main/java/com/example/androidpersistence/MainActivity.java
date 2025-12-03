package com.example.androidpersistence;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etDob, etEmail;
    private Spinner spAvatar;
    private ImageView imgPreview;
    private Button btnSave, btnView;

    private ContactDbHelper dbHelper;

    private int[] avatarResIds = {
            R.drawable.avatar1,
            R.drawable.avatar2
    };

    private long editingId = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etDob = findViewById(R.id.etDob);
        etEmail = findViewById(R.id.etEmail);
        spAvatar = findViewById(R.id.spAvatar);
        imgPreview = findViewById(R.id.imgAvatarPreview);
        btnSave = findViewById(R.id.btnSave);
        btnView = findViewById(R.id.btnView);

        dbHelper = new ContactDbHelper(this);

        // Spinner avatar
        String[] avatarNames = {"Avatar 1", "Avatar 2"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                avatarNames
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spAvatar.setAdapter(adapter);

        int initialAvatarIndex = 0;

        Intent intent = getIntent();
        if (intent != null && "edit".equals(intent.getStringExtra("mode"))) {
            editingId = intent.getLongExtra("id", -1);
            etName.setText(intent.getStringExtra("name"));
            etDob.setText(intent.getStringExtra("dob"));
            etEmail.setText(intent.getStringExtra("email"));
            initialAvatarIndex = intent.getIntExtra("avatarIndex", 0);
            btnSave.setText("UPDATE DETAILS");
        }

        spAvatar.setSelection(initialAvatarIndex);
        imgPreview.setImageResource(avatarResIds[initialAvatarIndex]);

        spAvatar.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent,
                                       View view, int position, long id) {
                imgPreview.setImageResource(avatarResIds[position]);
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) { }
        });

        btnSave.setOnClickListener(v -> saveContact());
        btnView.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ContactListActivity.class))
        );
    }

    private void saveContact() {
        String name = etName.getText().toString().trim();
        String dob = etDob.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        int avatarIndex = spAvatar.getSelectedItemPosition();

        if (name.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Please enter name and email", Toast.LENGTH_SHORT).show();
            return;
        }

        if (editingId == -1) {
            // Thêm mới
            long id = dbHelper.addContact(name, dob, email, avatarIndex);
            if (id > 0) {
                Toast.makeText(this, "Saved", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error saving", Toast.LENGTH_SHORT).show();
                return;
            }
        } else {
            // Cập nhật
            int rows = dbHelper.updateContact(editingId, name, dob, email, avatarIndex);
            if (rows > 0) {
                Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Error updating", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        Intent intent = new Intent(MainActivity.this, ContactListActivity.class);
        startActivity(intent);
        finish();
    }
}
