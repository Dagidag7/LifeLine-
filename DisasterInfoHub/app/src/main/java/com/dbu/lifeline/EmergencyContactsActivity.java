package com.dbu.lifeline;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import android.widget.ArrayAdapter;

import java.util.ArrayList;

public class EmergencyContactsActivity extends AppCompatActivity {

    EditText etName, etPhone;
    Button btnSave;

    ListView listContacts;
    ArrayList<String> contactsList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_emergency_contacts);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);
        listContacts = findViewById(R.id.listContacts);

        contactsList = new ArrayList<>();

        adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                contactsList
        );
        listContacts.setAdapter(adapter);

        loadContacts();

        btnSave.setOnClickListener(v -> saveContact());

        // TAP → CALL
        listContacts.setOnItemClickListener((parent, view, position, id) -> {
            String item = contactsList.get(position);
            String phone = item.split(":")[1].trim();

            Intent intent = new Intent(Intent.ACTION_DIAL);
            intent.setData(Uri.parse("tel:" + phone));
            startActivity(intent);
        });

        // LONG PRESS → EDIT / DELETE
        listContacts.setOnItemLongClickListener((parent, view, position, id) -> {

            String selectedItem = contactsList.get(position);

            new AlertDialog.Builder(this)
                    .setTitle("Manage Contact")
                    .setItems(new String[]{"Edit", "Delete"}, (dialog, which) -> {

                        if (which == 0) { // EDIT
                            String[] parts = selectedItem.split(":");
                            etName.setText(parts[0].trim());
                            etPhone.setText(parts[1].trim());

                            contactsList.remove(position);
                            saveAllContacts();
                        }

                        if (which == 1) { // DELETE
                            contactsList.remove(position);
                            saveAllContacts();
                            Toast.makeText(this, "Contact deleted", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .show();

            return true;
        });
    }

    private void saveContact() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();

        if (name.isEmpty() || phone.isEmpty()) {
            Toast.makeText(this, "Please enter name and phone", Toast.LENGTH_SHORT).show();
            return;
        }

        contactsList.add(name + " : " + phone);
        saveAllContacts();

        etName.setText("");
        etPhone.setText("");

        Toast.makeText(this, "Contact saved", Toast.LENGTH_SHORT).show();
    }

    private void loadContacts() {
        contactsList.clear();

        String contacts = getSharedPreferences("contacts", MODE_PRIVATE)
                .getString("list", "");

        if (!contacts.isEmpty()) {
            String[] lines = contacts.split("\n");
            for (String line : lines) {
                if (!line.trim().isEmpty()) {
                    contactsList.add(line);
                }
            }
        }

        adapter.notifyDataSetChanged();
    }

    private void saveAllContacts() {
        StringBuilder builder = new StringBuilder();

        for (String contact : contactsList) {
            builder.append(contact).append("\n");
        }

        getSharedPreferences("contacts", MODE_PRIVATE)
                .edit()
                .putString("list", builder.toString())
                .apply();

        adapter.notifyDataSetChanged();
    }
}
