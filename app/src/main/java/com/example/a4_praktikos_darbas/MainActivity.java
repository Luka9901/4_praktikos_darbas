package com.example.a4_praktikos_darbas;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.appcompat.app.AlertDialog;
import android.content.Intent;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private Button btnAdd, btnDelete;
    private ListView listViewNotes;
    private ArrayAdapter<Note> adapter;
    private ArrayList<Note> notesList;

    private RadioGroup radioGroupStorage;
    private RadioButton radioSharedPrefs, radioFile;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d("MainActivity", "onCreate called");

        btnAdd = findViewById(R.id.btnAdd);
        btnDelete = findViewById(R.id.btnDelete);
        listViewNotes = findViewById(R.id.listViewNotes);

        radioGroupStorage = findViewById(R.id.radioGroupStorage);
        radioSharedPrefs = findViewById(R.id.radioSharedPrefs);
        radioFile = findViewById(R.id.radioFile);

        if (StorageManager.isUsingSharedPrefs()) {
            radioSharedPrefs.setChecked(true);
        } else {
            radioFile.setChecked(true);
        }

        radioGroupStorage.setOnCheckedChangeListener((group, checkedId) -> {
            if (checkedId == R.id.radioSharedPrefs) {
                StorageManager.setUseSharedPrefs(true);
            } else if (checkedId == R.id.radioFile) {
                StorageManager.setUseSharedPrefs(false);
            }
            notesList = StorageManager.loadNotes(this);
            updateListView();
        });

        btnAdd.setOnClickListener(v -> {
            Log.d("MainActivity", "Add clicked");
            startActivity(new Intent(this, AddNoteActivity.class));
        });

        btnDelete.setOnClickListener(v -> {
            Log.d("MainActivity", "Delete clicked");
            startActivity(new Intent(this, DeleteNoteActivity.class));
        });

        notesList = StorageManager.loadNotes(this);
        updateListView();

        listViewNotes.setOnItemClickListener((parent, view, position, id) -> {
            Note selectedNote = notesList.get(position);
            AlertDialog.Builder builder = new AlertDialog.Builder(MainActivity.this);
            builder.setTitle(selectedNote.getName());
            builder.setMessage(selectedNote.getContent());
            builder.setPositiveButton("OK", (dialog, which) -> dialog.dismiss());
            builder.show();
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        notesList = StorageManager.loadNotes(this);
        updateListView();
    }
    private void updateListView() {
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notesList);
        listViewNotes.setAdapter(adapter);
    }
}