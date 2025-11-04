package com.example.a4_praktikos_darbas;
import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import java.util.ArrayList;
public class DeleteNoteActivity extends AppCompatActivity{
    private Spinner spinnerNotes;
    private Button btnDelete;
    private ArrayList<Note> notes;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_delete_note);
        Log.d("DeleteNoteActivity", "onCreate called");

        spinnerNotes = findViewById(R.id.spinnerNotes);
        btnDelete = findViewById(R.id.btnDelete);

        notes = StorageManager.loadNotes(this);
        ArrayList<String> names = new ArrayList<>();
        for (Note n : notes) names.add(n.getName());

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, names);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerNotes.setAdapter(adapter);

        btnDelete.setOnClickListener(v -> {
            Log.d("DeleteNoteActivity", "Delete clicked");
            int pos = spinnerNotes.getSelectedItemPosition();
            if (pos >= 0 && pos < notes.size()) {
                notes.remove(pos);
                StorageManager.saveNotes(this, notes);
                Toast.makeText(this, "Užrašas ištrintas", Toast.LENGTH_SHORT).show();
                finish();
            } else {
                Toast.makeText(this, "Nepasirinktas joks užrašas!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
