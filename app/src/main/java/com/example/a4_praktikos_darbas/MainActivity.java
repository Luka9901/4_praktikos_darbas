package com.example.a4_praktikos_darbas;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import java.util.ArrayList;
import com.google.android.material.appbar.MaterialToolbar;

public class MainActivity extends AppCompatActivity {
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

        MaterialToolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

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
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.main_menu, menu);
        return true;
    }
    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_add_note) {
            startActivity(new Intent(this, AddNoteActivity.class));
            return true;
        } else if (id == R.id.menu_delete_note) {
            startActivity(new Intent(this, DeleteNoteActivity.class));
            return true;
        } else {
            return super.onOptionsItemSelected(item);
        }
    }
}