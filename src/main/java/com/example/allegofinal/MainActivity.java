package com.example.allegofinal;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText editTextNote;
    Button buttonAdd;
    ListView listView;

    ArrayList<String> notes;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editTextNote = findViewById(R.id.editTextNote);
        buttonAdd = findViewById(R.id.buttonAdd);
        listView = findViewById(R.id.listViewNotes);

        notes = new ArrayList<>();
        adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, notes);

        listView.setAdapter(adapter);

        // ➕ Add note
        buttonAdd.setOnClickListener(v -> {
            String note = editTextNote.getText().toString();

            if (!note.isEmpty()) {
                notes.add(note);
                adapter.notifyDataSetChanged();
                editTextNote.setText("");
            } else {
                Toast.makeText(this, "Enter a note", Toast.LENGTH_SHORT).show();
            }
        });

        // 📌 Click item (Edit or Delete)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            String selectedNote = notes.get(position);

            AlertDialog.Builder builder = new AlertDialog.Builder(this);
            builder.setTitle("Choose Action");

            String[] options = {"Edit", "Delete"};

            builder.setItems(options, (dialog, which) -> {

                if (which == 0) {
                    // ✏️ EDIT
                    showEditDialog(position);

                } else if (which == 1) {
                    // ❌ DELETE
                    notes.remove(position);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show();
                }
            });

            builder.show();
        });
    }

    // ✏️ Edit dialog function
    private void showEditDialog(int position) {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Edit Note");

        final EditText input = new EditText(this);
        input.setText(notes.get(position));
        builder.setView(input);

        builder.setPositiveButton("Save", (dialog, which) -> {
            notes.set(position, input.getText().toString());
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Updated", Toast.LENGTH_SHORT).show();
        });

        builder.setNegativeButton("Cancel", null);

        builder.show();
    }
}