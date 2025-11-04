package com.example.a4_praktikos_darbas;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class AddNoteActivity extends AppCompatActivity{
    private EditText txtName, txtContent;
    private Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note);
        Log.d("AddNoteActivity", "onCreate called");

        txtName = findViewById(R.id.txtName);
        txtContent = findViewById(R.id.txtContent);
        btnSave = findViewById(R.id.btnSave);

        btnSave.setOnClickListener(v -> {
            Log.d("AddNoteActivity", "Save clicked");
            String name = txtName.getText().toString().trim();
            String content = txtContent.getText().toString().trim();

            if (name.isEmpty() || content.isEmpty()) {
                Toast.makeText(this, "Užpildykite visus laukus!", Toast.LENGTH_SHORT).show();
                return;
            }

            ArrayList<Note> notes = StorageManager.loadNotes(this);
            notes.add(new Note(name, content));
            StorageManager.saveNotes(this, notes);
            Toast.makeText(this, "Užrašas išsaugotas", Toast.LENGTH_SHORT).show();
            finish();
        });
    }
}
